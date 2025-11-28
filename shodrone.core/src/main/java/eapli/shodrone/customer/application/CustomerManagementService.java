package eapli.shodrone.customer.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.customer.domain.*;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.customer.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CustomerManagementService {
    private final CustomerRepository customerRepository;

    @Autowired
    public CustomerManagementService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer createCustomer(
            VatNumber vatNumber,
            CustomerStatus status,
            Address address,
            String phoneNumber,
            SystemUser systemUser,
            String companyName
    ) {
        Customer customer = Customer.create(vatNumber, companyName, status, address, phoneNumber, systemUser);
        return customerRepository.save(customer);
    }



    public Customer createCustomerWithRepresentative(
            VatNumber vatNumber,
            String companyName,
            CustomerStatus status,
            CustomerPriority priority,
            Address address,
            String repFirstName,
            String repLastName,
            SystemUser repUser,
            String phoneNumber
    ) {
        Customer customer = Customer.create(vatNumber, companyName, status, address, phoneNumber, repUser);
        CustomerRepresentative representative = CustomerRepresentative.builder()
                .firstName(repFirstName)
                .lastName(repLastName)
                .systemUser(repUser)
                .customer(customer)
                .build();
        customer.addRepresentative(representative);
        return customerRepository.save(customer);
    }
}