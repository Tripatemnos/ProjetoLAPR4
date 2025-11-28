package eapli.shodrone.showProposal.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.showProposal.domain.ProposalStatus;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.dto.ShowProposalDTO;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.user.domain.Roles;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@UseCaseController
public class MarkShowProposalAcceptedController {
    private final ShowProposalRepository showProposalRepository;


    public MarkShowProposalAcceptedController() {
        this.showProposalRepository = PersistenceContext.repositories().showProposalRepository();

    }

    public MarkShowProposalAcceptedController(ShowProposalRepository repo) {
        this.showProposalRepository = repo;
    }

    public List<ShowProposalDTO> listCustomerAcceptedProposals() {


        List<ShowProposalDTO> dtos = new ArrayList<>();
        for (ShowProposal proposal : showProposalRepository.findCustomerAcceptedProposals()) {
            dtos.add(new ShowProposalDTO(
                    proposal.identity(),
                    proposal.getName() != null ? proposal.getName().toString() : "",
                    proposal.getCustomer() != null ? proposal.getCustomer().getCompanyName() : "",
                    proposal.getProposalStatus().name()
            ));
        }
        return dtos;
    }

    public void markAsAccepted(UUID proposalId) {


        Optional<ShowProposal> proposalOpt = showProposalRepository.ofIdentity(proposalId);
        if (proposalOpt.isEmpty()) {
            throw new IllegalArgumentException("Proposta não encontrada para o id fornecido.");
        }
        ShowProposal proposal = proposalOpt.get();
        if (!ProposalStatus.CUSTOMERACCEPTED.equals(proposal.getProposalStatus())) {
            throw new IllegalStateException("A proposta só pode ser aceite se estiver com o estado CUSTOMERACCEPTED.");
        }
        proposal.changeStatus(ProposalStatus.ACCEPTED);
        showProposalRepository.save(proposal);
    }
}

