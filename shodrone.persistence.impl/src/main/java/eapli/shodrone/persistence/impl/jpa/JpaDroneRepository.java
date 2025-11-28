package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.drone.domain.Drone;
import eapli.shodrone.drone.domain.SerialNumber;
import eapli.shodrone.drone.domain.SyntaxStatus;
import eapli.shodrone.drone.repositories.DroneRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

@Repository
public class JpaDroneRepository extends JpaAutoTxRepository<Drone, UUID, UUID>
        implements DroneRepository {

    public JpaDroneRepository(final TransactionalContext autoTx) {
        super("eapli.shodrone", "droneId");
    }

    @Override
    public Optional<Drone> findBySerialNumber(SerialNumber serialNumber) {
        final var jpql = "SELECT d FROM Drone d WHERE d.serialNumber.serialNumber = :serial";
        EntityManager em = entityManager();
        return em.createQuery(jpql, Drone.class)
                .setParameter("serial", serialNumber.getSerialNumber())
                .getResultStream()
                .findFirst();
    }

    @Override
    public Iterable<Drone> findByStatus(SyntaxStatus status) {
        final var jpql = "SELECT d FROM Drone d WHERE d.status = :status";
        EntityManager em = entityManager();
        return em.createQuery(jpql, Drone.class)
                .setParameter("status", status)
                .getResultList();
    }

    @Override
    public Drone save(Drone entity) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Drone merged = em.merge(entity);
            tx.commit();
            return merged;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public Iterable<Drone> findAll() {
        final var jpql = "SELECT d FROM Drone d";
        EntityManager em = entityManager();
        return em.createQuery(jpql, Drone.class).getResultList();
    }

    @Override
    public void delete(Drone entity) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Drone managed = em.contains(entity) ? entity : em.merge(entity);
            em.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public Optional<Drone> ofIdentity(UUID id) {
        EntityManager em = entityManager();
        return Optional.ofNullable(em.find(Drone.class, id));
    }

    @Override
    public void deleteOfIdentity(UUID entityId) {
        ofIdentity(entityId).ifPresent(this::delete);
    }

    @Override
    public long count() {
        final var jpql = "SELECT COUNT(d) FROM Drone d";
        EntityManager em = entityManager();
        return em.createQuery(jpql, Long.class).getSingleResult();
    }
}