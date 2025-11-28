package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.io.util.Console;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.customer.application.AddCustomerController;
import eapli.shodrone.customer.domain.*;
import eapli.shodrone.usermanagement.application.AddUserController;

import java.util.HashSet;
import java.util.Set;

public class AddCustomerUI extends AbstractUI {

    private final AddCustomerController controller = new AddCustomerController();
    private final AddUserController userController = new AddUserController();

    @Override
    protected boolean doShow() {
        try {
            // Dados do cliente
            final String vat = Console.readLine("VAT Number:");
            final String company = Console.readLine("Company Name:");
            final String priorityStr = Console.readLine("Priority (REGULAR/VIP):");
            final CustomerPriority priority = CustomerPriority.valueOf(priorityStr.toUpperCase());
            final String street = Console.readLine("Street:");
            final String city = Console.readLine("City:");
            final String zip = Console.readLine("Postal Code:");
            final String phone = Console.readLine("Phone Number:");

            // Dados do representante
            final String repFirst = Console.readLine("Representative First Name:");
            final String repLast = Console.readLine("Representative Last Name:");
            final String repEmail = Console.readLine("Representative Email:");
            final String repPassword = Console.readLine("Representative Password:");

            // Definir roles do representante
            Set<Role> repRoles = new HashSet<>();
            for (Role role : userController.getRoleTypes()) {
                if (role.toString().equalsIgnoreCase("CUSTOMER_REPRESENTATIVE")) {
                    repRoles.add(role);
                }
            }
            if (repRoles.isEmpty()) {
                System.out.println("Representative role not found. Please check your roles configuration.");
                return false;
            }

            // Criar SystemUser para o representante
            SystemUser repUser = userController.addUser(
                    repEmail,
                    repPassword,
                    repFirst,
                    repLast,
                    repEmail,
                    repRoles
            );

            // Chamar o controlador para criar e persistir o cliente e representante
            controller.addCustomerWithRepresentative(
                    new VatNumber(vat),
                    company,
                    CustomerStatus.CREATED,
                    priority,
                    new Address(street, city, zip),
                    repFirst,
                    repLast,
                    repUser,
                    phone
            );

            System.out.println("Customer successfully added!");
        } catch (Exception e) {
            System.out.println("Error adding customer: " + e.getMessage());
        }
        return false;
    }

    @Override
    public String headline() {
        return "Add Customer";
    }
}