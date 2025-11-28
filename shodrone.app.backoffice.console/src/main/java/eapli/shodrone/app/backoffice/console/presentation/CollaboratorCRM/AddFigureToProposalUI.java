package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figures.domain.FigureID;
import eapli.shodrone.figures.dto.FigureDto;
import eapli.shodrone.showProposal.application.AddFigureToProposalController;
import eapli.shodrone.showProposal.domain.ShowProposal;

import java.util.List;

public class AddFigureToProposalUI extends AbstractUI {

    private final AddFigureToProposalController controller = new AddFigureToProposalController();

    @Override
    protected boolean doShow() {
        try{

            // show proposals para adicionar a figure
            List<ShowProposal> proposals = controller.getAllProposals();
            if (proposals.isEmpty()) {
                System.out.println("There are no proposals available to add a figure.");
            }

            System.out.println("Available proposals:");
            for (int i = 0; i < proposals.size(); i++) {
                System.out.printf("%d - %s\n", i + 1, proposals.get(i).getName());
            }

            int idx = Console.readInteger("Select the proposal number:");
            if (idx < 1 || idx > proposals.size()) {
                System.out.println("Invalid selection.");
            }

            ShowProposal selectedProposal = proposals.get(idx - 1);

            //figures

            List<FigureDto> figures = controller.getAllFigures();
            if (figures.isEmpty()) {
                System.out.println("There are no figures available to add to the proposal.");
            }

            System.out.println("Available figures:");
            for (int i = 0; i < figures.size(); i++) {
                System.out.printf("%d - %s\n", i + 1, figures.get(i).getName());
            }

            idx = Console.readInteger("Select the figure number:");
            if (idx < 1 || idx > figures.size()) {
                System.out.println("Invalid selection.");
            }

            FigureDto selectedFigure = figures.get(idx-1);

            //adicionar figure ao proposal

            selectedProposal = controller.addFigureToProposal(selectedProposal, selectedFigure);

            if(selectedProposal != null){
                System.out.println("Figure successfully added to the proposal!");
                System.out.println("Proposal Information:");
                System.out.println("Name: " + selectedProposal.getName());
                System.out.println("Figures:");
                for(FigureID figure : selectedProposal.getFigures()){
                    System.out.println(figure.toString());
                }
                return true;

            }else{
                System.out.println("Error adding figure to proposal.");
            }

        } catch (Exception e) {
            System.out.println("Error adding figure to proposal: " + e.getMessage());
            return false;
        }
        return false;
    }

    @Override
    public String headline() {
        return "Add Figure to Proposal";
    }
}
