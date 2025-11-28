package eapli.shodrone.showProposal.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.showProposal.domain.ShowProposal;

import java.util.Optional;
import java.util.UUID;

/**
 * Repository interface for managing ShowProposal entities.
 * Provides methods for querying and retrieving proposals and related entities.
 */
public interface ShowProposalRepository extends DomainRepository<UUID, ShowProposal> {


    /**
     * Searches for a ShowProposal entity by the proposal's name.
     *
     * @param name The name of the proposal.
     * @return An Optional containing the ShowProposal if found, or empty if not found.
     */
    Optional<ShowProposal> findByNameProposal(Name name);


    /**
     * Retrieves all ShowProposals that have been created.
     *
     * @return An Iterable collection of created ShowProposals.
     */
    Iterable<ShowProposal> findCreatedShowProposal();

    /**
     * Finds a CustomerRepresentative by their ID.
     *
     * @param id The ID of the CustomerRepresentative.
     * @return An Optional containing the CustomerRepresentative if found, or empty if not found.
     */
    Optional<CustomerRepresentative> findRepresentativeById(Long id);

    /**
     * Finds all ShowProposals ready to be sent for a specific customer by VAT number.
     *
     * @param vatNumber The VAT number of the customer.
     * @return An Iterable collection of ShowProposals ready to be sent.
     */
    Iterable<ShowProposal> findProposalsReadytoSendByCustomerVatNumber(String vatNumber);

    /**
     * Finds all ShowProposals with the status CUSTOMERACCEPTED.
     *
     * @return An Iterable collection of ShowProposals with the status CUSTOMERACCEPTED.
     */
    Iterable<ShowProposal> findCustomerAcceptedProposals();

    /**
     * Finds all ShowProposals with the status ACCEPTED and without a video.
     *
     * @return An Iterable collection of ShowProposals that are accepted and do not have a video.
     */
    Iterable<ShowProposal> findAcceptedProposalsWithoutVideo();
}
