package eapli.shodrone.customerbooking.application;

import eapli.shodrone.customer.repositories.CustomerRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.dto.ShowProposalDTO;
import eapli.shodrone.showProposal.domain.ProposalStatus;
import eapli.shodrone.showProposal.dto.ShowDetailsDTO;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class CustomerAppController {

    private final CustomerRepository customerRepository = PersistenceContext.repositories().customerRepository();
    private final ShodroneUserRepository userRepository = PersistenceContext.repositories().shodroneUsers();
    private final ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposalRepository();


    public List<ShowProposalDTO> getShowProposalsForCustomer(String customerVatNumber) {
        Iterable<ShowProposal> proposals = showProposalRepository.findProposalsReadytoSendByCustomerVatNumber(customerVatNumber);
        return toDTOList(proposals);
    }

    public List<ShowProposalDTO> getScheduledShowsForCustomer(String customerVatNumber) {
        Iterable<ShowProposal> shows = showProposalRepository.findScheduledShowsByCustomerVatNumber(customerVatNumber);
        return toDTOList(shows);
    }

    private List<ShowProposalDTO> toDTOList(Iterable<ShowProposal> proposals) {
        if (proposals == null) return List.of();
        return ((Iterable<ShowProposal>) proposals)
                .stream()
                .map(p -> new ShowProposalDTO(
                        p.getShowProposalId(),
                        p.getName().toString(),
                        p.getCustomer() != null ? p.getCustomer().getCompanyName() : "",
                        p.getProposalStatus().toString()
                ))
                .collect(Collectors.toList());
    }

    public void acceptOrRejectProposal(String proposalId, boolean accept, String feedback) {
        UUID id = UUID.fromString(proposalId);
        var proposalOpt = showProposalRepository.ofIdentity(id);
        if (proposalOpt.isEmpty()) {
            throw new IllegalArgumentException("Proposal not found");
        }
        var proposal = proposalOpt.get();
        if (accept) {
            proposal.setProposalStatus(ProposalStatus.CUSTOMERACCEPTED);
        } else {
            proposal.setProposalStatus(ProposalStatus.REJECTED);
        }
        // Se houver campo de feedback, setar aqui. Exemplo:
        // proposal.setCustomerFeedback(feedback);
        showProposalRepository.save(proposal);
    }

    public ShowDetailsDTO getShowDetails(String showId) {
        try {
            var uuid = java.util.UUID.fromString(showId);
            var opt = showProposalRepository.ofIdentity(uuid);
            if (opt.isEmpty()) return null;
            var p = opt.get();
            return new ShowDetailsDTO(
                p.getShowProposalId(),
                p.getName().toString(),
                p.getCustomer() != null ? p.getCustomer().getCompanyName() : "",
                p.getProposalStatus().toString(),
                p.getDescription() != null ? p.getDescription().toString() : "",
                p.getDateTime() != null ? p.getDateTime().toString() : "",
                p.getDuration() != null ? p.getDuration().value() : 0,
                p.getNumberOfDrones() != null ? p.getNumberOfDrones().value() : 0,
                p.getDroneModels() != null ? p.getDroneModels().entrySet().stream().collect(java.util.stream.Collectors.toMap(e -> e.getKey().toString(), e -> e.getValue())) : java.util.Map.of(),
                p.getFigures() != null ? p.getFigures().stream().map(Object::toString).collect(java.util.stream.Collectors.toList()) : java.util.List.of(),
                p.getAddress() != null ? p.getAddress().toString() : ""
            );
        } catch (Exception e) {
            return null;
        }
    }

}
