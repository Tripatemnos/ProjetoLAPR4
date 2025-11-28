package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.shodrone.customer.application.CustomerService;
import eapli.shodrone.customer.domain.*;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.customer.repositories.CustomerRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class CustomerBootstrap {

    private final CustomerRepository customerRepository = PersistenceContext.repositories().customerRepository();
    private final CustomerService customerService = new CustomerService();

    public CustomerBootstrap() {
    }

    public void execute() {
        try {
            // Exemplo de dados
            VatNumber vat = new VatNumber("PT123456789");
            String company = "Empresa Exemplo";
            CustomerStatus status = CustomerStatus.CREATED;
            CustomerPriority priority = CustomerPriority.REGULAR;
            Address address = new Address("Rua Exemplo", "Cidade Exemplo", "1234-567");
            String phone = "912345678";
            // Não há representante nem utilizador do sistema neste exemplo
            customerService.registerCustomer(
                    vat,
                    company,
                    status,
                    priority,
                    address,
                    Collections.emptySet(),
                    phone,
                    null
            );
        } catch (Exception e) {
            System.out.println("Erro ao criar cliente: " + e.getMessage());
        }
    }
}