package eapli.shodrone.app.backoffice.console.presentation.admin;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;

public class AdminUI extends AbstractUI {

    private final UserManagementUI userManagementUI = new UserManagementUI();

    public AdminUI() {

    }

    @Override
    protected boolean doShow() {
        int option;
        do {
            System.out.println("\nAdmin Dashboard:");
            System.out.println("1. User Management");
            System.out.println("0. Exit");
            option = Console.readInteger("Choose an option:");

            switch (option) {
                case 1 -> userManagementUI.show();
                case 0 -> System.out.println("Exiting Admin Dashboard...");
                default -> System.out.println("Invalid option!");
            }
        } while (option != 0);
        return true;
    }

    @Override
    public String headline() {
        return "Admin Dashboard";
    }
}