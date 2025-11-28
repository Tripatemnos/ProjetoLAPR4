package eapli.shodrone.showProposal.application;

import eapli.shodrone.droneModel.domain.DroneModel;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showProposal.domain.ProposalStatus;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class AddDroneModelToProposalController {
    private final ShowProposalRepository proposalRepository;

    public AddDroneModelToProposalController() {
        this.proposalRepository = PersistenceContext.repositories().showProposalRepository();
    }

    public AddDroneModelToProposalController(ShowProposalRepository proposalRepository) {
        this.proposalRepository = proposalRepository;
    }

    public List<ShowProposal> listProposalsEligibleForDroneModel() {
        return StreamSupport.stream(proposalRepository.findAll().spliterator(), false)
                .filter(p -> p.getProposalStatus() == ProposalStatus.DRAFT)
                .collect(Collectors.toList());
    }

    public void addDroneModelToProposal(ShowProposal proposal, DroneModel droneModel, int quantity) {
        Objects.requireNonNull(proposal, "Proposal cannot be null");
        Objects.requireNonNull(droneModel, "DroneModel cannot be null");
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        ShowProposal managedProposal = proposalRepository.ofIdentity(proposal.getShowProposalId())
                .orElseThrow(() -> new IllegalArgumentException("Proposal not found."));

        if (managedProposal.getProposalStatus() != ProposalStatus.DRAFT) {
            throw new IllegalArgumentException("Proposal not eligible for drone model addition.");
        }
        Map<DroneModel, Integer> droneModels = managedProposal.getDroneModels();
        if (droneModels != null && droneModels.containsKey(droneModel)) {
            droneModels.put(droneModel, droneModels.get(droneModel) + quantity);
        } else if (droneModels != null) {
            droneModels.put(droneModel, quantity);
        } else {
            droneModels = new java.util.HashMap<>();
            droneModels.put(droneModel, quantity);
        }
        managedProposal.setDroneModels(droneModels);
        proposalRepository.save(managedProposal);
    }
}

