package eapli.shodrone.customer.application;

import eapli.shodrone.customer.domain.*;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.customer.repositories.CustomerRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

public class CustomerService {
    private static final Logger logger = LoggerFactory.getLogger(CustomerService.class);
    private final CustomerRepository customerRepository;

    public CustomerService() {
        this.customerRepository = PersistenceContext.repositories().customerRepository();
        logger.info("CustomerService initialized with CustomerRepository");
    }

    public Customer registerCustomer(
            VatNumber vatNumber, String companyName, CustomerStatus status, CustomerPriority priority,
            Address address, Set<CustomerRepresentative> representatives, String phoneNumber,
            eapli.framework.infrastructure.authz.domain.model.SystemUser systemUser) {

        logger.info("Starting to register customer with VAT: {}", vatNumber);
        // Verifica se já existe cliente com o mesmo VAT
        boolean exists = customerRepository.findByVATNumber(vatNumber).isPresent();
        if (exists) {
            logger.warn("Customer already exists with VAT: {}", vatNumber);
            throw new IllegalArgumentException("Customer already exists.");
        }

        Customer customer = Customer.create(
                vatNumber, companyName, status, address, phoneNumber, systemUser
        );
        for (CustomerRepresentative rep : representatives) {
            customer.addRepresentative(rep);
        }

        try {
            customerRepository.save(customer);
            logger.info("Customer saved successfully: {}", customer);
            return customer;
        } catch (Exception e) {
            logger.error("Error saving customer: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to save customer: " + e.getMessage(), e);
        }
    }
}

