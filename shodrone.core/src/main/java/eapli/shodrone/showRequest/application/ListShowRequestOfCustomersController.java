//package eapli.shodrone.showRequest.application;
//
//import eapli.framework.application.UseCaseController;
//import eapli.shodrone.customer.domain.Entities.Customer;
//import eapli.shodrone.customer.repositories.CustomerRepository;
//import eapli.shodrone.showRequest.domain.ShowRequest;
//import eapli.shodrone.showRequest.repositories.ShowRequestRepository;
//
//@UseCaseController
//public class ListShowRequestOfCustomersController {
//
//    private final ShowRequestRepository showRequestRepository;
//    private final CustomerRepository customerRepository;
//
//    public ListShowRequestOfCustomersController(final ShowRequestRepository showRequestRepository,
//                                                final CustomerRepository customerRepository) {
//        this.showRequestRepository = showRequestRepository;
//        this.customerRepository = customerRepository;
//    }
//
//    public Iterable<ShowRequest> showRequestsForCustomer(final Customer customer) {
//        return showRequestRepository.findByCustomer1(customer);
//    }
//
//    public Iterable<ShowRequest> showRequestsForCustomerName(final String nomeCliente) {
//        Customer found = null;
//        for (Customer c : customerRepository.findAll()) {
////            if (c.customerName().equalsIgnoreCase(nomeCliente)) {
////                found = c;
////                break;
////            }
//        }
//        if (found == null) {
//            throw new IllegalArgumentException("Cliente não encontrado com o nome: " + nomeCliente);
//        }
//        return showRequestsForCustomer(found);
//    }
//}