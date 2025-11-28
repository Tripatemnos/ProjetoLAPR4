package eapli.shodrone.showProposal.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.showProposal.domain.ProposalStatus;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.user.domain.Roles;

import java.util.Optional;
import java.util.UUID;

/**
 * Controller for sending show proposals to customers.
 * This controller handles the business logic for validating and sending proposals,
 * ensuring proper authorization and updating the proposal's status.
 */
@UseCaseController
public class SendShowProposalController {

    private final ShowProposalRepository showProposalRepository;


    /**
     * Constructor initializes the repository and authorization service.
     */
    public SendShowProposalController() {
        this.showProposalRepository = PersistenceContext.repositories().showProposalRepository();

    }
    SendShowProposalController(ShowProposalRepository repo) {
        this.showProposalRepository = repo;

    }

    /**
     * Sends a show proposal to the customer.
     *
     * @param proposalId The unique identifier of the proposal to be sent.
     * @throws IllegalArgumentException if the proposal is not found.
     * @throws IllegalStateException if the proposal's simulation is not approved.
     */
    public void sendProposal(UUID proposalId) {

        // 1. Buscar a proposal pelo ID
        Optional<ShowProposal> proposalOpt = showProposalRepository.ofIdentity(proposalId);
        if (proposalOpt.isEmpty()) {
            throw new IllegalArgumentException("ShowProposal não encontrada para o id fornecido.");
        }
        ShowProposal proposal = proposalOpt.get();

        // 2. Validar o status da simulação
        if (proposal.getProposalStatus() != ProposalStatus.SIMULATED) {
            throw new IllegalStateException("A proposta só pode ser enviada se a simulação estiver aprovada (SIMULATED). Status atual: " + proposal.getProposalStatus());
        }

        // 3. Atualizar status
        proposal.changeStatus(ProposalStatus.SENT);
        showProposalRepository.save(proposal);
    }

    /**
     * Finds all proposals ready to be sent for a specific customer by VAT number.
     *
     * @param vatNumber The VAT number of the customer.
     * @return An iterable collection of proposals ready to be sent.
     * @throws SecurityException if the user is not authorized.
     */
    public Iterable<ShowProposal> findProposalsReadyToSendForCustomer(String vatNumber) {

        return showProposalRepository.findProposalsReadytoSendByCustomerVatNumber(vatNumber);
    }
}