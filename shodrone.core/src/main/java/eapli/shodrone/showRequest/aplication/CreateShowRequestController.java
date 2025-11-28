package eapli.shodrone.showRequest.aplication;

import eapli.shodrone.showRequest.domain.*;
import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.repositories.CustomerRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Name;

import java.util.List;

public class CreateShowRequestController {

    private CustomerRepository customerRepository = PersistenceContext.repositories().customerRepository();

    public ShowRequest createShowRequest(Name name, Duration duration, NumberOfDrones numberOfDrones,
                                         Date dataTime, Description description, Address address, Customer customer) {
        return ShowRequest.create(name, duration, numberOfDrones, dataTime, description, address, customer);
    }

    public List<Customer> getAllCustomers() {
        return (List<Customer>) customerRepository.findAll();
    }
}