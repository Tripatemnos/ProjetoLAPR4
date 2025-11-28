package eapli.shodrone.app.backoffice.console.presentation.droneTech;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.maintenanceType.application.AddMaintenanceTypeController;
import eapli.shodrone.maintenanceType.domain.MaintenanceType;

public class AddMaintenanceTypeUI extends AbstractUI {

    private final AddMaintenanceTypeController controller;

    public AddMaintenanceTypeUI() {
        this.controller = new AddMaintenanceTypeController();
    }

    @Override
    protected boolean doShow() {
        try {
            final String name = readInput("New Maintenance Type Name");
            final String description = readInput("New Maintenance Type Description");
            MaintenanceType mt = controller.addMaintenanceType(name, description);
            System.out.println("New Maintenance Type Name : " + mt.getName().getName());
            System.out.println("Description: " + mt.getDescription().getDescription());
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            System.out.println("Already exists with that name.");
        } catch (final Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return false;
    }

    private String readInput(String prompt) {
        String input;
        do {
            input = Console.readLine(prompt);
        } while (input == null || input.isBlank());
        return input;
    }

    @Override
    public String headline() {
        return "Add Maintenance Type";
    }
}