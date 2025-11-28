package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;

public class ColaboratorUI extends AbstractUI {

    private final AddCustomerUI addCustomerUI = new AddCustomerUI();
    private final AddCustomerRepresentativeUI addCustomerRepresentativeUI = new AddCustomerRepresentativeUI();
    private final EditCustomerRepresentativeUI editCustomerRepresentativeUI = new EditCustomerRepresentativeUI();
    private final DisableCustomerRepresentativeUI disableCustomerRepresentativeUI = new DisableCustomerRepresentativeUI();
    private final CreateShowRequestUI createShowRequestUI = new CreateShowRequestUI();
    private final AddFigureToProposalUI addFigureToProposalUI = new AddFigureToProposalUI();
    private final CreateShowProposalUI createShowProposalUI = new CreateShowProposalUI();
    private final AddDroneModelToProposalUI addDroneModelToProposalUI = new AddDroneModelToProposalUI();
    public ColaboratorUI() {
    }

    @Override
    protected boolean doShow() {
        int option;
        do {
            System.out.println("\nColaborador CRM Dashboard:");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Customer Representative");
            System.out.println("3. Edit Customer Representative");
            System.out.println("4. Remove Customer Representative");
            System.out.println("5. Create Show request");
            System.out.println("6. Create Show Proposal");
            System.out.println("7. Add Figure to Proposal");
            System.out.println("8. Add Drone Model to Proposal");
            System.out.println("0. Exit");
            option = Console.readInteger("Select an Option:");

            switch (option) {
                case 1 -> addCustomerUI.show();
                case 2 -> addCustomerRepresentativeUI.show();
                case 3 -> editCustomerRepresentativeUI.show();
                case 4 -> disableCustomerRepresentativeUI.show();
                case 5 -> createShowRequestUI.show();
                case 6 -> createShowProposalUI.doShow();
                case 7 -> addFigureToProposalUI.show();
                case 8 -> addDroneModelToProposalUI.show();
                case 0 -> System.out.println("Exiting Colaborador CRM Dashboard.");
                default -> System.out.println("Invalid Option!");
            }
        } while (option != 0);
        return true;
    }

    @Override
    public String headline() {
        return "Colaborador CRM Dashboard";
    }
}