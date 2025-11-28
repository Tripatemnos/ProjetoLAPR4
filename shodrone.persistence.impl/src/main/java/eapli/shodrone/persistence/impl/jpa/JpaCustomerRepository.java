package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.customer.domain.VatNumber;
import eapli.shodrone.customer.repositories.CustomerRepository;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import org.springframework.stereotype.Repository;
import eapli.shodrone.customer.domain.RepresentativeStatus;

import java.util.Optional;
import java.util.UUID;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

@Repository
public class JpaCustomerRepository extends JpaAutoTxRepository<Customer, UUID, UUID> implements CustomerRepository {

    public JpaCustomerRepository(final TransactionalContext autoTx) {
        super("eapli.shodrone", "customerId");
    }

    @Override
    public Optional<CustomerRepresentative> findByRepresentativeEmail(EmailAddress email) {
        final var jpql = "SELECT r FROM CustomerRepresentative r WHERE r.systemUser.email = :email";
        EntityManager em = entityManager();
        return em.createQuery(jpql, CustomerRepresentative.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst();
    }

    @Override
    public Optional<Customer> findById(UUID customerId) {
        EntityManager em = entityManager();
        return Optional.ofNullable(em.find(Customer.class, customerId));
    }

    @Override
    public Optional<Customer> findByVATNumber(VatNumber vatNumber) {
        final var jpql = "SELECT c FROM Customer c WHERE c.vatNumber.number = :vatNumber";
        EntityManager em = entityManager();
        return em.createQuery(jpql, Customer.class)
                .setParameter("vatNumber", vatNumber.number())
                .getResultStream()
                .findFirst();
    }

    @Override
    public Iterable<Customer> findCreatedCustomers() {
        return null;
    }

    @Override
    public Iterable<CustomerRepresentative> findEnableRepresentatives(VatNumber vatNumber) {
        return null;
    }

    @Override
    public Customer save(Customer customer) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Customer merged = em.merge(customer);
            tx.commit();
            return merged;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public Iterable<Customer> findAll() {
        final var jpql = "SELECT c FROM Customer c";
        EntityManager em = entityManager();
        return em.createQuery(jpql, Customer.class).getResultList();
    }

    @Override
    public void delete(Customer entity) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Customer managed = em.contains(entity) ? entity : em.merge(entity);
            em.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public Optional<Customer> ofIdentity(UUID id) {
        return findById(id);
    }

    @Override
    public void deleteOfIdentity(UUID entityId) {
        findById(entityId).ifPresent(this::delete);
    }

    @Override
    public long count() {
        final var jpql = "SELECT COUNT(c) FROM Customer c";
        EntityManager em = entityManager();
        return em.createQuery(jpql, Long.class).getSingleResult();
    }

    @Override
    public Optional<CustomerRepresentative> findRepresentativeById(Long id) {
        final var jpql = "SELECT r FROM CustomerRepresentative r WHERE r.id = :id";
        EntityManager em = entityManager();
        return em.createQuery(jpql, CustomerRepresentative.class)
                .setParameter("id", id)
                .getResultStream()
                .findFirst();
    }

    @Override
    public void disableRepresentative(Long representativeId) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            final var jpql = "UPDATE CustomerRepresentative r SET r.representativeStatus = :status WHERE r.id = :id";
            em.createQuery(jpql)
                    .setParameter("status", RepresentativeStatus.INACTIVE)
                    .setParameter("id", representativeId)
                    .executeUpdate();
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }
}