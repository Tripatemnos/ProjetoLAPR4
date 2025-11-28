//package eapli.shodrone.app.backoffice.console.presentation.crmCollaborator;
//
//import eapli.framework.io.util.Console;
//import eapli.framework.presentation.console.AbstractUI;
//import eapli.shodrone.customer.application.AddCustomerRepresentativeController;
//import eapli.shodrone.customer.domain.Entities.Customer;
//import eapli.shodrone.customer.repositories.CustomerRepository;
//import eapli.shodrone.infrastructure.persistence.PersistenceContext;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class AddCustomerRepresentativeUI extends AbstractUI {
//
//    private final AddCustomerRepresentativeController controller;
//
//    public AddCustomerRepresentativeUI() {
//        CustomerRepository repo = PersistenceContext.repositories().customerRepository();
//        this.controller = new AddCustomerRepresentativeController(repo);
//    }
//
//    @Override
//    protected boolean doShow() {
//        Iterable<Customer> customers = controller.Customers();
//
//        if (!customers.iterator().hasNext()) {
//            System.out.println("Nenhum cliente encontrado. Por favor, crie um cliente primeiro.");
//            return false;
//        }
//
//        final Customer selected = selectCustomer(customers);
//        if (selected == null) return false;
//
//        final String firstName = Console.readLine("Primeiro Nome do Representante:");
//        final String lastName = Console.readLine("Último Nome do Representante:");
//        final String email = Console.readLine("Email do Representante:");
//        final String position = Console.readLine("Cargo do Representante:");
//        final String password = Console.readLine("Password do Representante:");
//
//        try {
//            controller.addRepresentativeToCustomer(selected.identity(), firstName, lastName, email, position, password);
//            System.out.println("Representante adicionado com sucesso ao cliente.");
//        } catch (Exception e) {
//            System.out.println("Erro ao adicionar representante: " + e.getMessage());
//        }
//
//        return true;
//    }
//
//    private Customer selectCustomer(Iterable<Customer> customers) {
//        System.out.println("Selecione um cliente:");
//        List<Customer> list = new ArrayList<>();
//        int i = 1;
//        for (Customer c : customers) {
//            System.out.printf("%d. %s [%s]%n", i, c.getSystemUser().username(), c.identity());
//            list.add(c);
//            i++;
//        }
//        System.out.println("0. Voltar");
//        final int option = Console.readOption(1, list.size(), 0);
//        if (option == 0) return null;
//        return list.get(option - 1);
//    }
//
//    @Override
//    public String headline() {
//        return "Adicionar Representante de Cliente";
//    }
//}