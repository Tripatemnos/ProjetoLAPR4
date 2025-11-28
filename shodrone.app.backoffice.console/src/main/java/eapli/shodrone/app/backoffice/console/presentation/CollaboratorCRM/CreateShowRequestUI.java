package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.showRequest.aplication.CreateShowRequestController;
import eapli.shodrone.showRequest.domain.*;
import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Name;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class CreateShowRequestUI extends AbstractUI {

    private final CreateShowRequestController controller = new CreateShowRequestController();

    @Override
    protected boolean doShow() {
        Scanner sc = new Scanner(System.in);

        Customer customer = searchCustomer();

        System.out.print("Show name: ");
        String nameStr = sc.nextLine();

        System.out.print("Duration - minutes (0-59): ");
        int minutes = Integer.parseInt(sc.nextLine());

        System.out.print("Duration - seconds (0-59): ");
        int seconds = Integer.parseInt(sc.nextLine());

        System.out.print("Number of drones: ");
        int drones = Integer.parseInt(sc.nextLine());

        System.out.print("Date and time (yyyy-MM-dd HH:mm): ");
        String dateStr = sc.nextLine();

        System.out.print("Description: ");
        String descStr = sc.nextLine();

        // Pedir cada campo do endereço separadamente
        System.out.print("Street: ");
        String street = sc.nextLine();

        System.out.print("City: ");
        String city = sc.nextLine();

        System.out.print("Zip code: ");
        String zipCode = sc.nextLine();


        try {
            Name name = new Name(nameStr);
            Duration duration = new Duration(minutes, seconds);
            NumberOfDrones numberOfDrones = new NumberOfDrones(drones);

            LocalDateTime dateTime = LocalDateTime.parse(dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            Date dataTime = new Date(dateTime);

            Description description = new Description(descStr);
            Address address = new Address(street, city, zipCode);

            controller.createShowRequest(name, duration, numberOfDrones, dataTime, description, address, customer);
            System.out.println("Show request created successfully!");
        } catch (Exception e) {
            System.out.println("Error creating show request: " + e.getMessage());
        }

        return false;
    }

    private Customer searchCustomer() {
        List<Customer> customers = controller.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return null;
        }
        System.out.println("Select a customer:");
        for (int i = 0; i < customers.size(); i++) {
            System.out.println((i + 1) + ". " + customers.get(i).getCompanyName());
        }
        Scanner sc = new Scanner(System.in);
        int choice = Integer.parseInt(sc.nextLine());
        if (choice < 1 || choice > customers.size()) {
            System.out.println("Invalid choice.");
            return null;
        }
        return customers.get(choice - 1);
    }

    @Override
    public String headline() {
        return "Create Show Request";
    }
}