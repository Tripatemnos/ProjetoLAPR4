package eapli.shodrone.showProposal.application;

import eapli.shodrone.figures.application.FigureMapper;
import eapli.shodrone.figures.domain.FigureID;
import eapli.shodrone.figures.dto.FigureDto;
import eapli.shodrone.infrastructure.persistence.RepositoryFactory;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShowProposalService {

    private final ShowProposalRepository showProposalRepository;

    @Autowired
    public ShowProposalService(RepositoryFactory factory) {
        this.showProposalRepository = factory.showProposalRepository();
    }

    public Iterable<ShowProposal> listShowProposals() {
        return showProposalRepository.findAll();
    }

    public ShowProposal addFigureToProposal(ShowProposal proposal, FigureDto figureDto) {
        FigureID figureID = FigureID.of(figureDto.getName(), figureDto.getVersion());
        int latestFigureIndex = proposal.getFigures().size() - 1;
        if (proposal.getFigures().isEmpty()) {
            proposal.getFigures().add(figureID);
        }
        else if (!proposal.getFigures().get((latestFigureIndex)).equals(figureID)) {
            proposal.getFigures().add(figureID);
        }

        else throw new IllegalArgumentException("You can't add the same figure twice in a row!");

        return showProposalRepository.save(proposal);
    }
}
