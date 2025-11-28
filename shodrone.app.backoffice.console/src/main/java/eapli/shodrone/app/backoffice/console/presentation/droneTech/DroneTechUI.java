package eapli.shodrone.app.backoffice.console.presentation.droneTech;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;

public class DroneTechUI extends AbstractUI {

    private final AddMaintenanceTypeUI addMaintenanceTypeUI = new AddMaintenanceTypeUI();
    private final ListMaintenanceTypesUI listMaintenanceTypesUI = new ListMaintenanceTypesUI();
    private final EditMaintenanceTypeUI editMaintenanceTypeUI = new EditMaintenanceTypeUI(); // Nova UI
    private final ValidateSyntaxUI validateSyntaxUI = new ValidateSyntaxUI();
    private final GenerateShowUI generateShowUI = new GenerateShowUI();

    @Override
    protected boolean doShow() {
        int option;
        do {
            System.out.println("\nDrone Tech Dashboard:");
            System.out.println("1. Add Maintenance Type");
            System.out.println("2. List Maintenance Types");
            System.out.println("3. Edit Maintenance Type");
            System.out.println("4. Validate Drone Syntax");
            System.out.println("5. Generate Show");
            System.out.println("0. Exit");
            option = Console.readInteger("Select an Option: ");

            switch (option) {
                case 1 -> addMaintenanceTypeUI.show();
                case 2 -> listMaintenanceTypesUI.show();
                case 3 -> editMaintenanceTypeUI.show(); // Chama a nova UI
                case 4 -> validateSyntaxUI.show();
                case 5 -> generateShowUI.show();
                case 0 -> System.out.println("Exiting Drone Tech Dashboard.");
                default -> System.out.println("Invalid Option!");
            }
        } while (option != 0);
        return true;
    }

    @Override
    public String headline() {
        return "Drone Tech Dashboard";
    }
}