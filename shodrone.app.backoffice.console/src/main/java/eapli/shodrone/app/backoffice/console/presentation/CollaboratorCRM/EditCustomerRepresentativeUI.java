package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.customer.application.EditCustomerRepresentativeController;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class EditCustomerRepresentativeUI extends AbstractUI {

    private final EditCustomerRepresentativeController controller = new EditCustomerRepresentativeController();

    @Override
    protected boolean doShow() {
        try {
            // Listar clientes
            System.out.println("Lista de Clientes:");
            List<Customer> customers = StreamSupport.stream(controller.customers().spliterator(), false)
                    .collect(Collectors.toList());
            if (customers.isEmpty()) {
                System.out.println("Nenhum cliente encontrado.");
                return false;
            }
            int idx = 1;
            for (Customer c : customers) {
                System.out.printf("%d. %s (VAT: %s)\n", idx++, c.getCompanyName(), c.getVatNumber() != null ? c.getVatNumber().number() : "N/A");
            }
            int custOpt = Console.readInteger("Escolha o cliente (número):");
            if (custOpt < 1 || custOpt > customers.size()) {
                System.out.println("Opção inválida.");
                return false;
            }
            Customer selectedCustomer = customers.get(custOpt - 1);

            // Listar representantes
            List<CustomerRepresentative> reps = selectedCustomer.getRepresentatives();
            if (reps.isEmpty()) {
                System.out.println("Este cliente não tem representantes.");
                return false;
            }
            System.out.println("Representantes:");
            idx = 1;
            for (CustomerRepresentative r : reps) {
                System.out.printf("%d. %s %s (%s)\n", idx++, r.getFirstName(), r.getLastName(), r.getEmail());
            }
            int repOpt = Console.readInteger("Escolha o representante (número):");
            if (repOpt < 1 || repOpt > reps.size()) {
                System.out.println("Opção inválida.");
                return false;
            }
            CustomerRepresentative selectedRep = reps.get(repOpt - 1);

            // Escolher o que editar
            System.out.println("\nO que pretende editar?");
            System.out.println("1. Número de telefone");
            System.out.println("2. Email");
            int option = Console.readInteger("Opção:");
            boolean changePhone = false, changeEmail = false;
            String newPhone = null, newEmail = null, newPassword = null;

            if (option == 1) {
                changePhone = true;
                newPhone = Console.readLine("Novo número de telefone (atual: " + selectedRep.getPhoneNumber() + "):");
            } else if (option == 2) {
                changeEmail = true;
                newEmail = Console.readLine("Novo email (atual: " + selectedRep.getEmail() + "):");
                newPassword = Console.readLine("Nova password para o representante:");
            } else {
                System.out.println("Opção inválida.");
                return false;
            }

            boolean updated = controller.updateRepresentative(
                    selectedCustomer, selectedRep,
                    changePhone, newPhone,
                    changeEmail, newEmail, newPassword
            );
            if (updated) {
                System.out.println("Representante atualizado com sucesso!");
            } else {
                System.out.println("Nenhuma alteração foi feita.");
            }
        } catch (Exception e) {
            System.out.println("Erro ao editar representante: " + e.getMessage());
        }
        return false;
    }

    @Override
    public String headline() {
        return "Editar Representante de Cliente";
    }
}