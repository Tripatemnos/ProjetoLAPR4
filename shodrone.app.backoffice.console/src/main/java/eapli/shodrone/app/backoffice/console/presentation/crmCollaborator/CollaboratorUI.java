package eapli.shodrone.app.backoffice.console.presentation.crmCollaborator;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM.AddCustomerUI;



import eapli.shodrone.customer.application.CustomerService;
import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.CustomerPriority;
import eapli.shodrone.customer.domain.CustomerStatus;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.customer.domain.VatNumber;

//
import eapli.shodrone.showRequest.repositories.ShowRequestRepository;

import java.util.Collections;

public class CollaboratorUI extends AbstractUI {

//    private final CustomerService customerService;
//    private final ShowRequestRepository showRequestRepository;
//    private final CatalogUI catalogUi;

    public CollaboratorUI() {
//        this.customerService = new CustomerService();
//        this.showRequestRepository = showRequestRepository;
//        this.catalogUi = catalogUi;
    }

    @Override
    protected boolean doShow() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Dashboard de Colaborador ---");
            System.out.println("1. Registar Cliente");
            System.out.println("2. Editar Cliente");
            System.out.println("3. Desativar Representante");
            System.out.println("4. Catálogo de Figuras");
            System.out.println("5. Criar ShowRequest");
            System.out.println("6. Editar ShowRequest");
            System.out.println("7. Listar ShowRequests por Cliente");
            System.out.println("0. Sair");

            int option = Console.readInteger("Escolha uma opção:");

            switch (option) {
                case 1:
                    new AddCustomerUI().show();
                    break;
                case 2:
                    System.out.println("Funcionalidade de edição de cliente ainda não implementada.");
                    break;
                case 3:
                    System.out.println("Funcionalidade de desativar representante ainda não implementada.");
                    break;
                case 4:
                    catalog();
                    break;
                case 5:
//                    new CreateShowRequestUI(new CreateShowRequestController(showRequestRepository)).show();
                    break;
                case 6:
//                    new EditShowRequestUI(showRequestRepository).show();
                    break;
                case 7:
//                    new ListShowRequestOfCustomersUI(
//                            new ListShowRequestOfCustomersController(showRequestRepository)).show();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("❌ Opção inválida.");
            }
        }
        return true;
    }

    private void catalog() {
//        catalogUi.show();
    }

    private void registerCustomer() {
        System.out.println("\n--- Registar Cliente ---");
        String vatStr = Console.readLine("NIF (VAT Number):");
        String company = Console.readLine("Nome da Empresa:");
        String street = Console.readLine("Rua:");
        String city = Console.readLine("Cidade:");
        String zipCode = Console.readLine("Código Postal:");
        String phone = Console.readLine("Telefone:");

        try {
            VatNumber vat = new VatNumber(vatStr);
            Address address = new Address(street, city, zipCode);
            CustomerStatus status = CustomerStatus.CREATED;
            CustomerPriority priority = CustomerPriority.REGULAR;
            CustomerRepresentative representative = null;
            SystemUser systemUser = null;

//            customerService.registerCustomer(
//                    vat,
//                    company,
//                    status,
//                    priority,
//                    address,
//                    representative == null ? Collections.emptySet() : Collections.singleton(representative),
//                    phone,
//                    systemUser
//            );
            System.out.println(" Cliente registado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println(" Erro: " + e.getMessage());
        }
    }

    @Override
    public String headline() {
        return "Dashboard de Colaborador";
    }
}
