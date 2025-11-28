package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.droneModel.domain.DroneModel;
import eapli.shodrone.droneModel.repositories.DroneModelRepository;
import eapli.shodrone.shared.domain.Name;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

@Repository
public class JpaDroneModelRepository extends JpaAutoTxRepository<DroneModel, UUID, UUID>
        implements DroneModelRepository {

    public JpaDroneModelRepository(final TransactionalContext autoTx) {
        super("eapli.shodrone", "modelId");
    }

    @Override
    public Optional<DroneModel> findByName(Name name) {
        final var jpql = "SELECT m FROM DroneModel m WHERE m.name.name = :name";
        EntityManager em = entityManager();
        return em.createQuery(jpql, DroneModel.class)
                .setParameter("name", name.getName())
                .getResultStream()
                .findFirst();
    }

    @Override
    public DroneModel save(DroneModel entity) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            DroneModel merged = em.merge(entity);
            tx.commit();
            return merged;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public Iterable<DroneModel> findAll() {
        final var jpql = "SELECT m FROM DroneModel m";
        EntityManager em = entityManager();
        return em.createQuery(jpql, DroneModel.class).getResultList();
    }

    @Override
    public void delete(DroneModel entity) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            DroneModel managed = em.contains(entity) ? entity : em.merge(entity);
            em.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public Optional<DroneModel> ofIdentity(UUID id) {
        EntityManager em = entityManager();
        return Optional.ofNullable(em.find(DroneModel.class, id));
    }

    @Override
    public void deleteOfIdentity(UUID entityId) {
        ofIdentity(entityId).ifPresent(this::delete);
    }

    @Override
    public long count() {
        final var jpql = "SELECT COUNT(m) FROM DroneModel m";
        EntityManager em = entityManager();
        return em.createQuery(jpql, Long.class).getSingleResult();
    }
}