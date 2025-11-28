package eapli.shodrone.showProposal.application;

import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showProposal.domain.PreviewVideo;
import eapli.shodrone.showProposal.domain.ProposalStatus;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class AddVideoToProposalController {

    private final ShowProposalRepository proposalRepository;

    // Construtor padrão para uso normal
    public AddVideoToProposalController() {
        this.proposalRepository = PersistenceContext.repositories().showProposalRepository();
    }

    // Construtor para injeção de dependências (testes)
    public AddVideoToProposalController(ShowProposalRepository proposalRepository) {
        this.proposalRepository = proposalRepository;
    }

    public List<ShowProposal> listProposalsWithoutVideo() {
        Iterable<ShowProposal> iterable = proposalRepository.findAcceptedProposalsWithoutVideo();
        return StreamSupport.stream(iterable.spliterator(), false)
                .collect(Collectors.toList());
    }

    public void addVideoToProposal(ShowProposal proposal, String videoPath) {
        Objects.requireNonNull(proposal, "Proposal cannot be null");
        if (videoPath == null || videoPath.isBlank() || !videoPath.startsWith("http://") && !videoPath.startsWith("https://")) {
            throw new IllegalArgumentException("Invalid video file. It must be a non-empty URL starting with http:// or https://");
        }

        ShowProposal managedProposal = proposalRepository.ofIdentity(proposal.getShowProposalId())
                .orElseThrow(() -> new IllegalArgumentException("Proposal not found."));

        if (managedProposal.getPreviewVideo() != null)
            throw new IllegalStateException("Proposal already has a video.");

        if (managedProposal.getProposalStatus() != ProposalStatus.SIMULATED)
            throw new IllegalArgumentException("Proposal not eligible for video upload.");

        managedProposal.setPreviewVideo(new PreviewVideo(videoPath));
        proposalRepository.save(managedProposal);
    }
}