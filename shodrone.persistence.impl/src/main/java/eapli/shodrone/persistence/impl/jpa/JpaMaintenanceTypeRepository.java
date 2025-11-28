package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.maintenanceType.domain.MaintenanceType;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeRepository;
import eapli.shodrone.shared.domain.Name;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

@Repository
public class JpaMaintenanceTypeRepository extends JpaAutoTxRepository<MaintenanceType, UUID, UUID>
        implements MaintenanceTypeRepository {

    public JpaMaintenanceTypeRepository(final TransactionalContext autoTx) {
        super("eapli.shodrone", "maintenanceTypeId");
    }

    @Override
    public Optional<MaintenanceType> findMaintenanceByName(Name name) {
        final var jpql = "SELECT m FROM MaintenanceType m WHERE m.name.name = :name";
        EntityManager em = entityManager();
        try {
            return em.createQuery(jpql, MaintenanceType.class)
                    .setParameter("name", name.getName())
                    .getResultStream()
                    .findFirst();
        } finally {
            // O EntityManager é gerido pelo contexto, não fechar aqui
        }
    }

    @Override
    public MaintenanceType save(MaintenanceType entity) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            MaintenanceType merged = em.merge(entity);
            tx.commit();
            return merged;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }


    @Override
    public void delete(MaintenanceType entity) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            MaintenanceType managed = em.contains(entity) ? entity : em.merge(entity);
            em.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public Optional<MaintenanceType> ofIdentity(UUID id) {
        EntityManager em = entityManager();
        return Optional.ofNullable(em.find(MaintenanceType.class, id));
    }

    @Override
    public void deleteOfIdentity(UUID entityId) {
        ofIdentity(entityId).ifPresent(this::delete);
    }

    @Override
    public long count() {
        final var jpql = "SELECT COUNT(m) FROM MaintenanceType m";
        EntityManager em = entityManager();
        return em.createQuery(jpql, Long.class).getSingleResult();
    }
}