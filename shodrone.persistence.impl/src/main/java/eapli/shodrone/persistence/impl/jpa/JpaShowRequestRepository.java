package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.showRequest.domain.ShowRequest;
import eapli.shodrone.showRequest.repositories.ShowRequestRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

/**
 * JPA implementation of the ShowRequestRepository interface.
 * Provides methods for managing ShowRequest entities and related operations.
 */
@Repository
public class JpaShowRequestRepository extends JpaAutoTxRepository<ShowRequest, UUID, UUID> implements ShowRequestRepository {

    /**
     * Constructor for JpaShowRequestRepository.
     *
     * @param autoTx The transactional context to be used.
     */
    public JpaShowRequestRepository(final TransactionalContext autoTx) {
        super("eapli.shodrone", "showRequestId");
    }

    /**
     * Finds a ShowRequest by its ID.
     *
     * @param showRequestId The ID of the ShowRequest.
     * @return An Optional containing the ShowRequest if found, or empty if not found.
     */
    @Override
    public Optional<ShowRequest> findById(UUID showRequestId) {
        EntityManager em = entityManager();
        return Optional.ofNullable(em.find(ShowRequest.class, showRequestId));
    }

    /**
     * Finds a ShowRequest by its name.
     *
     * @param name The name of the ShowRequest.
     * @return An Optional containing the ShowRequest if found, or empty if not found.
     */
    @Override
    public Optional<ShowRequest> findByName(Name name) {
        final var jpql = "SELECT r FROM ShowRequest r WHERE r.name = :name";
        EntityManager em = entityManager();
        return em.createQuery(jpql, ShowRequest.class)
                .setParameter("name", name)
                .getResultStream()
                .findFirst();
    }

    /**
     * Retrieves all ShowRequests associated with a given customer.
     *
     * @param customer The customer.
     * @return An Iterable of ShowRequests for the customer.
     */
    @Override
    public Iterable<ShowRequest> findByCustomer(Customer customer) {
        final var jpql = "SELECT r FROM ShowRequest r WHERE r.customer = :customer";
        EntityManager em = entityManager();
        return em.createQuery(jpql, ShowRequest.class)
                .setParameter("customer", customer)
                .getResultList();
    }

    /**
     * Saves a ShowRequest entity to the database.
     *
     * @param showRequest The ShowRequest entity to save.
     * @return The saved ShowRequest entity.
     */
    @Override
    public ShowRequest save(ShowRequest showRequest) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            ShowRequest merged = em.merge(showRequest);
            tx.commit();
            return merged;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    /**
     * Retrieves all ShowRequests.
     *
     * @return An Iterable of all ShowRequests.
     */
    @Override
    public Iterable<ShowRequest> findAll() {
        final var jpql = "SELECT r FROM ShowRequest r";
        EntityManager em = entityManager();
        return em.createQuery(jpql, ShowRequest.class).getResultList();
    }

    /**
     * Deletes a ShowRequest entity from the database.
     *
     * @param entity The ShowRequest entity to delete.
     */
    @Override
    public void delete(ShowRequest entity) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            ShowRequest managed = em.contains(entity) ? entity : em.merge(entity);
            em.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    /**
     * Finds a ShowRequest by its identity (ID).
     *
     * @param id The ID of the ShowRequest.
     * @return An Optional containing the ShowRequest if found, or empty if not found.
     */
    @Override
    public Optional<ShowRequest> ofIdentity(UUID id) {
        return findById(id);
    }

    /**
     * Deletes a ShowRequest entity by its identity (ID).
     *
     * @param entityId The ID of the ShowRequest to delete.
     */
    @Override
    public void deleteOfIdentity(UUID entityId) {
        ofIdentity(entityId).ifPresent(this::delete);
    }

    /**
     * Counts the total number of ShowRequests in the database.
     *
     * @return The total count of ShowRequests.
     */
    @Override
    public long count() {
        final var jpql = "SELECT COUNT(r) FROM ShowRequest r";
        EntityManager em = entityManager();
        return em.createQuery(jpql, Long.class).getSingleResult();
    }
}