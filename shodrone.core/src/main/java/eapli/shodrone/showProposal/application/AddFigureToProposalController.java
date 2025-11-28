package eapli.shodrone.showProposal.application;

import eapli.shodrone.figures.application.FigureMapper;
import eapli.shodrone.figures.application.FigureService;
import eapli.shodrone.figures.dto.FigureDto;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showProposal.domain.ShowProposal;

import java.util.ArrayList;
import java.util.List;

public class AddFigureToProposalController {

    private final FigureService figureService = new FigureService(PersistenceContext.repositories(), new FigureMapper());
    private final ShowProposalService showProposalService = new ShowProposalService(PersistenceContext.repositories());

    public List<ShowProposal> getAllProposals(){
        Iterable<ShowProposal> proposals = showProposalService.listShowProposals();
        List<ShowProposal> proposalList = new ArrayList<>();
        proposals.forEach(proposalList::add);
        return proposalList;
    }

    public List<FigureDto> getAllFigures(){
        Iterable<FigureDto> figures = figureService.obtainCatalog();
        List<FigureDto> figureList = new ArrayList<>();
        figures.forEach(figureList::add);
        return figureList;
    }

    public ShowProposal addFigureToProposal(ShowProposal proposal, FigureDto figureDto){

        return showProposalService.addFigureToProposal(proposal, figureDto);
    }
}
