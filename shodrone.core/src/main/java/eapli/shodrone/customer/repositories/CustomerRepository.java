package eapli.shodrone.customer.repositories;

import eapli.framework.general.domain.model.EmailAddress;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.customer.domain.VatNumber;

import java.util.Optional;
import java.util.UUID;

public interface CustomerRepository extends DomainRepository<UUID, Customer> {
    Optional<CustomerRepresentative> findByRepresentativeEmail(EmailAddress email);

    Optional<Customer> findById(UUID customerId);

    Optional<Customer> findByVATNumber(VatNumber vatNumber);

    Iterable<Customer> findCreatedCustomers();

    Iterable<CustomerRepresentative> findEnableRepresentatives(VatNumber vatNumber);

    Iterable<Customer> findAll();

    Customer save(Customer customer);

    Optional<CustomerRepresentative> findRepresentativeById(Long id);

    void disableRepresentative(Long representativeId);

}