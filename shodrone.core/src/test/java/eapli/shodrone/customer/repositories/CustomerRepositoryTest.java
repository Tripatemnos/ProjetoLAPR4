//package eapli.shodrone.customer.repositories;
//
//
//import eapli.shodrone.customer.domain.Address;
//import eapli.shodrone.customer.domain.CustomerStatus;
//import eapli.shodrone.customer.domain.Entities.Customer;
//import eapli.shodrone.customer.domain.VatNumber;
//import jakarta.transaction.Transactional;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.testng.annotations.Test;
//
//import static org.junit.jupiter.api.Assertions.assertTrue;
//
//@SpringBootTest
//@Transactional
//public class CustomerRepositoryTest {
//
//
//    private CustomerRepository customerRepository;
//
//    @Test
//    public void testSaveCustomer() {
//        Customer customer = Customer.builder()
//                .vatNumber(new VatNumber("123456789"))
//                .customerStatus(CustomerStatus.CREATED)
//                .address(new Address("Street", "City", "Country", "12345"))
//                .build();
//
//        customerRepository.save(customer);
//
//        assertTrue(customerRepository.findById(customer.identity()).isPresent());
//    }
//}