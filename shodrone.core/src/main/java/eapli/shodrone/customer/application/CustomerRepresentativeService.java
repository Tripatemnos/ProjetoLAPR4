package eapli.shodrone.customer.application;

import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.repositories.CustomerRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CustomerRepresentativeService {
    private static final Logger logger = LoggerFactory.getLogger(CustomerRepresentativeService.class);
    private final CustomerRepository customerRepository;

    public CustomerRepresentativeService() {
        this.customerRepository = PersistenceContext.repositories().customerRepository();
        logger.info("CustomerRepresentativeService initialized with CustomerRepository");
    }

    public void save(Customer customer) {
        try {
            customerRepository.save(customer);
            logger.info("Customer and representatives saved successfully: {}", customer);
        } catch (Exception e) {
            logger.error("Error saving customer and representatives: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to save customer and representatives: " + e.getMessage(), e);
        }
    }
}

