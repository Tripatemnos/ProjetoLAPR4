package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.showProposal.application.AddVideoToProposalController;
import eapli.shodrone.showProposal.domain.ShowProposal;

import java.util.List;

public class AddVideoToProposalUI extends AbstractUI {

    private final AddVideoToProposalController controller = new AddVideoToProposalController();

    @Override
    protected boolean doShow() {
        try {
            // 1. List available proposals
            List<ShowProposal> proposals = controller.listProposalsWithoutVideo();
            if (proposals.isEmpty()) {
                System.out.println("There are no proposals available to add a video.");
                return false;
            }

            System.out.println("Available proposals:");
            for (int i = 0; i < proposals.size(); i++) {
                System.out.printf("%d - %s\n", i + 1, proposals.get(i).getName());
            }

            int idx = Console.readInteger("Select the proposal number:");
            if (idx < 1 || idx > proposals.size()) {
                System.out.println("Invalid selection.");
                return false;
            }

            ShowProposal selected = proposals.get(idx - 1);

            System.out.println("Proposal Information:");
            System.out.println("Name: " + selected.getName());
            System.out.println("Description: " + selected.getDescription());
            System.out.println("Date: " + selected.getDateTime());
            System.out.println("Customer: " + selected.getCustomer());
            System.out.println("Status: " + selected.getProposalStatus());

            final String videoPath = Console.readLine("Video path (.mp4, .webm):");

            String confirm = Console.readLine("Confirm adding the video to the proposal? (1-Yes     2-No):");
            if (!"1".equalsIgnoreCase(confirm)) {
                System.out.println("Operation cancelled.");
                return false;
            }

            controller.addVideoToProposal(selected, videoPath);
            System.out.println("Video successfully added to the proposal!");
            return true;
        } catch (Exception e) {
            System.out.println("Error adding video to proposal: " + e.getMessage());
            return false;
        }
    }

    @Override
    public String headline() {
        return "Add Video to Proposal";
    }
}