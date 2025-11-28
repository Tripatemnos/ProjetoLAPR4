package eapli.shodrone.app.backoffice.console.presentation.admin;

import eapli.framework.io.util.Console;
import eapli.shodrone.app.backoffice.console.presentation.authz.*;
import eapli.shodrone.user.domain.User;

import java.util.List;

public class UserManagementUI {

   private AddUserAction addUserAction = new AddUserAction();
    private DeactivateUserAction deactivateUserAction = new DeactivateUserAction();
    private ActivateUserAction activateUserAction = new ActivateUserAction();
    private ListUsersAction listUsersAction = new ListUsersAction();
    public UserManagementUI() {

    }

    public void show() {
        int option;
        do {
            System.out.println("\nUser Management:");
            System.out.println("1. Register User");
            System.out.println("2. Enable User");
            System.out.println("3. Disable User");
            System.out.println("4. List Users");
            System.out.println("0. Exit");
            option = Console.readInteger("Choose an option:");

            switch (option) {
                case 1 -> addUserAction.execute();
                case 2 -> activateUserAction.execute();
                case 3 -> deactivateUserAction.execute();
                case 4 -> listUsersAction.execute();
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid option!");
            }
        } while (option != 0);
    }

}