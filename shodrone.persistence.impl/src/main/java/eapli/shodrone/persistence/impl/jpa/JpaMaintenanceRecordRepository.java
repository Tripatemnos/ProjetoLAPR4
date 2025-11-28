package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.maintenance.domain.MaintenanceRecord;
import eapli.shodrone.maintenance.repositories.MaintenanceRecordRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

@Repository
public class JpaMaintenanceRecordRepository extends JpaAutoTxRepository<MaintenanceRecord, UUID, UUID>
        implements MaintenanceRecordRepository {

    public JpaMaintenanceRecordRepository(final TransactionalContext autoTx) {
        super("eapli.shodrone", "maintenanceRecordId");
    }

    @Override
    public MaintenanceRecord save(MaintenanceRecord entity) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            MaintenanceRecord merged = em.merge(entity);
            tx.commit();
            return merged;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public Iterable<MaintenanceRecord> findAll() {
        final var jpql = "SELECT m FROM MaintenanceRecord m";
        EntityManager em = entityManager();
        return em.createQuery(jpql, MaintenanceRecord.class).getResultList();
    }

    @Override
    public void delete(MaintenanceRecord entity) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            MaintenanceRecord managed = em.contains(entity) ? entity : em.merge(entity);
            em.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public Optional<MaintenanceRecord> ofIdentity(UUID id) {
        EntityManager em = entityManager();
        return Optional.ofNullable(em.find(MaintenanceRecord.class, id));
    }

    @Override
    public long count() {
        final var jpql = "SELECT COUNT(m) FROM MaintenanceRecord m";
        EntityManager em = entityManager();
        return em.createQuery(jpql, Long.class).getSingleResult();
    }

    @Override
    public boolean existsByMaintenanceType(UUID maintenanceTypeId) {
        final var jpql = "SELECT COUNT(m) FROM MaintenanceRecord m WHERE m.maintenanceType.maintenanceTypeId = :typeId";
        EntityManager em = entityManager();
        Long count = em.createQuery(jpql, Long.class)
                .setParameter("typeId", maintenanceTypeId)
                .getSingleResult();
        return count > 0;
    }
}