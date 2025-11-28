package eapli.shodrone.app.backoffice.console.presentation.crmCollaborator;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.customer.application.ListCustomerRepresentativesController;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.customer.repositories.CustomerRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;

public class ListCustomerRepresentativesUI extends AbstractUI {

    private final ListCustomerRepresentativesController controller;

    public ListCustomerRepresentativesUI() {
        CustomerRepository repo = PersistenceContext.repositories().customerRepository();
        this.controller = new ListCustomerRepresentativesController(repo);
    }

    @Override
    protected boolean doShow() {
        Iterable<Customer> customers = controller.allCustomers();

        if (!customers.iterator().hasNext()) {
            System.out.println("Nenhum cliente encontrado.");
            return false;
        }

        final Customer selected = selectCustomer(customers);
        if (selected == null) return false;

        List<CustomerRepresentative> ativos = controller.activeRepresentativesOfCustomer(selected.identity());

        if (ativos.isEmpty()) {
            System.out.println("Sem representantes ativos para este cliente.");
        } else {
            System.out.println("Representantes ativos:");
            for (CustomerRepresentative rep : ativos) {
                String nome = rep.getFirstName() + " " + rep.getLastName();
                String email = rep.getEmail();
                String cargo = rep.getPosition() != null ? rep.getPosition().getTitle() : "-";
                System.out.printf("- %s | Email: %s | Cargo: %s%n", nome, email, cargo);
            }
        }
        return true;
    }

    private Customer selectCustomer(Iterable<Customer> customers) {
        System.out.println("Selecione um cliente:");
        List<Customer> list = new ArrayList<>();
        int i = 1;
        for (Customer c : customers) {
            System.out.printf("%d. %s [%s]%n", i, c.getSystemUser().username(), c.getVatNumber());
            list.add(c);
            i++;
        }
        System.out.println("0. Voltar");
        final int option = Console.readOption(1, list.size(), 0);
        if (option == 0) return null;
        return list.get(option - 1);
    }

    @Override
    public String headline() {
        return "Listar Representantes de Cliente";
    }
}

