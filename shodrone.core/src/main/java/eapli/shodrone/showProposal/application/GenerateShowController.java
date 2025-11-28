package eapli.shodrone.showProposal.application;

import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showProposal.domain.ProposalStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GenerateShowController {

    private final ShowProposalRepository repo = PersistenceContext.repositories().showProposalRepository();;

    public GenerateShowController() {

    }

    public List<ShowProposal> listAcceptedProposals() {
        List<ShowProposal> accepted = new ArrayList<>();
        for (ShowProposal sp : repo.findAll()) {
            if (sp.getProposalStatus() == ProposalStatus.ACCEPTED || sp.getProposalStatus() == ProposalStatus.SIMULATED) {
                accepted.add(sp);
            }
        }
        return accepted;
    }

    public Optional<ShowProposal> findById(java.util.UUID id) {
        return repo.ofIdentity(id);
    }

    public void generateShow(ShowProposal proposal) {
        // Simula a geração do show e altera o estado
        proposal.changeStatus(ProposalStatus.GENERATED);
        repo.save(proposal);
    }
}