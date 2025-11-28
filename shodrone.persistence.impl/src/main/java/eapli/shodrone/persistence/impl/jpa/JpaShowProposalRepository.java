package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

/**
 * JPA implementation of the ShowProposalRepository interface.
 * Provides methods for managing ShowProposal entities and related operations.
 */
@Repository
public class JpaShowProposalRepository extends JpaAutoTxRepository<ShowProposal, UUID, UUID> implements ShowProposalRepository {

    /**
     * Constructor for JpaShowProposalRepository.
     *
     * @param autoTx The transactional context to be used.
     */
    public JpaShowProposalRepository(final TransactionalContext autoTx) {
        super("eapli.shodrone", "showProposalId");
    }

    /**
     * Finds a ShowProposal by its name.
     *
     * @param name The name of the proposal.
     * @return An Optional containing the ShowProposal if found, or empty if not found.
     */
    @Override
    public Optional<ShowProposal> findByNameProposal(Name name) {
        final var jpql = "SELECT p FROM ShowProposal p WHERE p.name = :name";
        EntityManager em = entityManager();
        return em.createQuery(jpql, ShowProposal.class)
                .setParameter("name", name)
                .getResultStream()
                .findFirst();
    }

    /**
     * Retrieves all ShowProposals with the status 'DRAFT'.
     *
     * @return An Iterable collection of ShowProposals in draft status.
     */
    @Override
    public Iterable<ShowProposal> findCreatedShowProposal() {
        final var jpql = "SELECT p FROM ShowProposal p WHERE p.proposalStatus = 'DRAFT'";
        EntityManager em = entityManager();
        return em.createQuery(jpql, ShowProposal.class).getResultList();
    }

    /**
     * Finds a CustomerRepresentative by their ID.
     *
     * @param id The ID of the CustomerRepresentative.
     * @return An Optional containing the CustomerRepresentative if found, or empty if not found.
     */
    @Override
    public Optional<CustomerRepresentative> findRepresentativeById(Long id) {
        final var jpql = "SELECT r FROM CustomerRepresentative r WHERE r.id = :id";
        EntityManager em = entityManager();
        return em.createQuery(jpql, CustomerRepresentative.class)
                .setParameter("id", id)
                .getResultStream()
                .findFirst();
    }

    /**
     * Saves a ShowProposal entity to the database.
     *
     * @param showProposal The ShowProposal entity to save.
     * @return The saved ShowProposal entity.
     */
    @Override
    public ShowProposal save(ShowProposal showProposal) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            ShowProposal merged = em.merge(showProposal);
            tx.commit();
            return merged;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }


    /**
     * Finds a ShowProposal by its ID.
     *
     * @param showProposalId The ID of the ShowProposal.
     * @return An Optional containing the ShowProposal if found, or empty if not found.
     */
    @Override
    public Optional<ShowProposal> findById(UUID showProposalId) {
        EntityManager em = entityManager();
        return Optional.ofNullable(em.find(ShowProposal.class, showProposalId));
    }

    /**
     * Deletes a ShowProposal entity from the database.
     *
     * @param entity The ShowProposal entity to delete.
     */
    @Override
    public void delete(ShowProposal entity) {
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            ShowProposal managed = em.contains(entity) ? entity : em.merge(entity);
            em.remove(managed);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    /**
     * Counts the total number of ShowProposals in the database.
     *
     * @return The total count of ShowProposals.
     */
    @Override
    public long count() {
        final var jpql = "SELECT COUNT(p) FROM ShowProposal p";
        EntityManager em = entityManager();
        return em.createQuery(jpql, Long.class).getSingleResult();
    }

    /**
     * Finds all ShowProposals ready to be sent for a specific customer by VAT number.
     *
     * @param vatNumber The VAT number of the customer.
     * @return An Iterable collection of ShowProposals ready to be sent.
     */
    @Override
    public Iterable<ShowProposal> findProposalsReadytoSendByCustomerVatNumber(String vatNumber) {
        final var jpql = "SELECT p FROM ShowProposal p WHERE p.proposalStatus = 'SIMULATED' AND p.customer.vatNumber = :vatNumber";
        EntityManager em = entityManager();
        return em.createQuery(jpql, ShowProposal.class)
                .getResultList();
    }

    /**
     * Finds all ShowProposals with the status 'CUSTOMERACCEPTED'.
     *
     * @return An Iterable collection of ShowProposals with the status 'CUSTOMERACCEPTED'.
     */
    @Override
    public Iterable<ShowProposal> findCustomerAcceptedProposals() {
        final var jpql = "SELECT p FROM ShowProposal p WHERE p.proposalStatus = 'CUSTOMERACCEPTED'";
        EntityManager em = entityManager();
        return em.createQuery(jpql, ShowProposal.class).getResultList();
    }

    /**
     * Busca todas as ShowProposals com previewVideo nulo e status ACCEPTED.
     *
     * @return Iterable de ShowProposal sem vídeo e com status ACCEPTED.
     */
    @Override
    public Iterable<ShowProposal> findAcceptedProposalsWithoutVideo() {
        final var jpql = "SELECT p FROM ShowProposal p WHERE p.proposalStatus = 'ACCEPTED' AND p.previewVideo IS NULL";
        EntityManager em = entityManager();
        return em.createQuery(jpql, ShowProposal.class).getResultList();
    }

}

