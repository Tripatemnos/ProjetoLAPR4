//package eapli.shodrone.app.backoffice.console.presentation.crmCollaborator;
//
//import eapli.framework.io.util.Console;
//import eapli.framework.presentation.console.AbstractUI;
//import eapli.shodrone.customer.application.EditCustomerRepresentativeController;
//import eapli.shodrone.customer.domain.Entities.Customer;
//import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
//
//import java.util.List;
//import java.util.stream.Collectors;
//import java.util.stream.StreamSupport;
//
//public class EditCustomerRepresentativeUI extends AbstractUI {
//
//    private final EditCustomerRepresentativeController controller = new EditCustomerRepresentativeController();
//
//    @Override
//    protected boolean doShow() {
//        Customer selectedCustomer = selectCustomer();
//        if (selectedCustomer == null) {
//            System.out.println("No customer selected.");
//            return false;
//        }
//
//        CustomerRepresentative representative = selectRepresentative(selectedCustomer);
//        if (representative == null) {
//            System.out.println("No representative selected.");
//            return false;
//        }
//
//        editRepresentative(selectedCustomer, representative);
//        return true;
//    }
//
//    private Customer selectCustomer() {
//        List<Customer> customers = StreamSupport.stream(controller.customers().spliterator(), false)
//                .collect(Collectors.toList());
//        if (customers.isEmpty()) {
//            System.out.println("No customers found.");
//            return null;
//        }
//
//        System.out.println("\n--- Customers ---");
//        for (int i = 0; i < customers.size(); i++) {
//            System.out.printf("%d. %s%n", i + 1, customers.get(i));
//        }
//
//        int index = Console.readInteger("Select a customer by number: ") - 1;
//        if (index < 0 || index >= customers.size()) {
//            System.out.println("Invalid selection.");
//            return null;
//        }
//
//        return customers.get(index);
//    }
//
//    private CustomerRepresentative selectRepresentative(Customer customer) {
//        List<CustomerRepresentative> representatives = customer.getRepresentatives();
//        if (representatives.isEmpty()) {
//            System.out.println("This customer has no representatives.");
//            return null;
//        }
//
//        System.out.println("\n--- Representatives ---");
//        for (int i = 0; i < representatives.size(); i++) {
//            System.out.printf("%d. %s%n", i + 1, representatives.get(i));
//        }
//
//        int index = Console.readInteger("Select a representative by number: ") - 1;
//        if (index < 0 || index >= representatives.size()) {
//            System.out.println("Invalid selection.");
//            return null;
//        }
//
//        return representatives.get(index);
//    }
//
//    private void editRepresentative(Customer customer, CustomerRepresentative representative) {
//        System.out.println("\n--- Edit Representative ---");
//        String newPhoneNumber = Console.readLine("New phone number (current: " + representative.getPhoneNumber() + "):");
//        String newEmail = Console.readLine("New email (current: " + representative.getEmail() + "):");
//
//        try {
//            boolean updated = controller.updateRepresentative(customer, representative, newEmail, newPhoneNumber);
//            if (updated) {
//                System.out.println("Representative successfully updated!");
//                if (controller.createNewRepresentative(customer, representative)) {
//                    System.out.println("A new representative with the same data was successfully created!");
//                } else {
//                    System.out.println("Failed to create a new representative.");
//                }
//            } else {
//                System.out.println("No changes were made.");
//            }
//        } catch (Exception e) {
//            System.out.println("Error updating representative: " + e.getMessage());
//        }
//    }
//
//    @Override
//    public String headline() {
//        return "Edit Customer Representative";
//    }
//}