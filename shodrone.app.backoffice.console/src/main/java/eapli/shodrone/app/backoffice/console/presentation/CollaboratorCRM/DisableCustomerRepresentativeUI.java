package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.customer.application.DisableCustomerRepresentativeController;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;

public class DisableCustomerRepresentativeUI extends AbstractUI {

    private final DisableCustomerRepresentativeController controller = new DisableCustomerRepresentativeController();

    @Override
    protected boolean doShow() {
        try {
            System.out.println("Lista de Clientes:");
            int idx = 1;
            var customers = controller.allCustomers();
            Customer[] customerArr = ((java.util.List<Customer>) customers).toArray(new Customer[0]);
            for (Customer c : customerArr) {
                System.out.printf("%d. %s (VAT: %s)\n", idx++, c.getCompanyName(), c.getVatNumber().number());
            }
            int custOpt = Console.readInteger("Escolha o cliente (número):");
            if (custOpt < 1 || custOpt > customerArr.length) {
                System.out.println("Opção inválida.");
                return false;
            }
            Customer selectedCustomer = customerArr[custOpt - 1];

            System.out.println("Representantes:");
            idx = 1;
            var reps = controller.representativesOf(selectedCustomer);
            CustomerRepresentative[] repArr = ((java.util.List<CustomerRepresentative>) reps).toArray(new CustomerRepresentative[0]);
            for (CustomerRepresentative r : repArr) {
                System.out.printf("%d. %s %s (%s)\n", idx++, r.getFirstName(), r.getLastName(), r.getEmail());
            }
            int repOpt = Console.readInteger("Escolha o representante (número):");
            if (repOpt < 1 || repOpt > repArr.length) {
                System.out.println("Opção inválida.");
                return false;
            }
            CustomerRepresentative selectedRep = repArr[repOpt - 1];

            controller.disableRepresentative(selectedCustomer, selectedRep);
            System.out.println("Representante desativado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao desativar representante: " + e.getMessage());
        }
        return false;
    }

    @Override
    public String headline() {
        return "Desativar Representante de Cliente";
    }
}