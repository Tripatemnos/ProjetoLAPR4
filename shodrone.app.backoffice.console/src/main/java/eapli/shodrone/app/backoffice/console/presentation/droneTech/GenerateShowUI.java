package eapli.shodrone.app.backoffice.console.presentation.droneTech;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.io.util.Console;
import eapli.shodrone.showProposal.application.GenerateShowController;
import eapli.shodrone.showProposal.domain.ShowProposal;

import java.util.List;

public class GenerateShowUI extends AbstractUI {

    private final GenerateShowController controller = new GenerateShowController();

    public GenerateShowUI() {
    }

    @Override
    protected boolean doShow() {
        List<ShowProposal> proposals = controller.listAcceptedProposals();
        if (proposals.isEmpty()) {
            System.out.println("There are no proposals with status ACCEPTED.");
            return false;
        }

        displayProposals(proposals);

        int option = readOption(proposals.size());
        if (option == 0) {
            System.out.println("Operation cancelled.");
            return false;
        }

        ShowProposal selected = proposals.get(option - 1);
        System.out.println("\nSelected proposal details:");
        System.out.println(selected);

        if (!confirmGeneration()) {
            System.out.println("Show generation cancelled.");
            return false;
        }

        controller.generateShow(selected);
        System.out.println("Show successfully generated for proposal: " + selected.getName().toString());
        return true;
    }

    private void displayProposals(List<ShowProposal> proposals) {
        System.out.println("Proposals with status ACCEPTED:");
        int idx = 1;
        for (ShowProposal sp : proposals) {
            System.out.printf("%d. %s\n", idx++, sp.getName().toString());
        }
        System.out.println("0. Cancel");
    }

    private int readOption(int max) {
        int option;
        do {
            option = Console.readInteger("Select a proposal to generate the show (1-" + max + ", 0 to cancel): ");
            if (option < 0 || option > max) {
                System.out.println("Invalid option. Please try again.");
            }
        } while (option < 0 || option > max);
        return option;
    }

    private boolean confirmGeneration() {
        String answer = Console.readLine("Do you confirm the show generation for this proposal? (y/n): ");
        return answer.trim().equalsIgnoreCase("y");
    }

    @Override
    public String headline() {
        return "Generate Show";
    }
}