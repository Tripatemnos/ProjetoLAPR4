//package eapli.shodrone.persistence.impl.inmemory;
//
//import eapli.shodrone.customer.domain.Entities.Customer;
//import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
//import eapli.shodrone.customer.domain.VatNumber;
//import eapli.shodrone.customer.repositories.CustomerRepository;
//
//import java.util.*;
//import java.util.concurrent.ConcurrentHashMap;
//
//public class InMemoryCustomerRepository implements CustomerRepository {
//
//    private final Map<UUID, Customer> customers = new ConcurrentHashMap<>();
//
//    @Override
//    public Optional<CustomerRepresentative> findByRepresentativeEmail(String email) {
//        return customers.values().stream()
//                .flatMap(c -> c.getRepresentatives().stream())
//                .filter(r -> r.getEmail().equalsIgnoreCase(email))
//                .findFirst();
//    }
//
//    @Override
//    public Optional<Customer> findById(UUID customerId) {
//        return Optional.ofNullable(customers.get(customerId));
//    }
//
//    @Override
//    public Optional<Customer> findByVATNumber(VatNumber vatNumber) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Iterable<Customer> findCreatedCustomers() {
//        return null;
//    }
//
//    @Override
//    public Iterable<CustomerRepresentative> findEnableRepresentatives(VatNumber vatNumber) {
//        return null;
//    }
//
//    @Override
//    public Customer save(Customer customer) {
//        customers.put(customer.identity(), customer);
//        return customer;
//    }
//
//    @Override
//    public Iterable<Customer> findAll() {
//        return customers.values();
//    }
//
//    @Override
//    public void delete(Customer entity) {
//        customers.remove(entity.identity());
//    }
//
//    @Override
//    public Optional<Customer> ofIdentity(final UUID id) {
//        return Optional.ofNullable(customers.get(id));
//    }
//
//    @Override
//    public void deleteOfIdentity(UUID entityId) {
//        customers.remove(entityId);
//    }
//
//    @Override
//    public long count() {
//        return customers.size();
//    }
//}