//package eapli.shodrone.showRequest.application;
//
//import eapli.framework.application.UseCaseController;
//import eapli.shodrone.customer.domain.Address;
//import eapli.shodrone.customer.domain.Entities.Customer;
//import eapli.shodrone.customer.domain.VatNumber;
//import eapli.shodrone.shared.domain.Date;
//import eapli.shodrone.shared.domain.Description;
//import eapli.shodrone.shared.domain.Name;
//import eapli.shodrone.showRequest.domain.Duration;
//import eapli.shodrone.showRequest.domain.NumberOfDrones;
//import eapli.shodrone.showRequest.domain.ShowRequest;
//import eapli.shodrone.showRequest.repositories.ShowRequestRepository;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.EntityManagerFactory;
//import jakarta.persistence.EntityTransaction;
//import jakarta.persistence.Persistence;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//@UseCaseController
//public class WCreateShowRequestController {
//
//
//    private static final Logger logger = LoggerFactory.getLogger(CreateShowRequestController.class);
//    private final EntityManagerFactory emf;
//    private final CreateShowRequest createShowRequestService;
//
//    public CreateShowRequestController() {
//        this.emf = Persistence.createEntityManagerFactory("eapli.shodrone");
//        this.createShowRequestService = null; // Não usado neste construtor
//        logger.info("CreateShowRequestController initialized with EntityManagerFactory");
//    }
//
//    public CreateShowRequestController(final ShowRequestRepository showRequestRepository) {
//        this.emf = null; // Não usado neste construtor
//        this.createShowRequestService = new CreateShowRequest(showRequestRepository);
//    }
//
//public ShowRequest findByName(Name name) {
//    EntityManagerFactory emf = Persistence.createEntityManagerFactory("eapli.shodrone");
//    EntityManager em = emf.createEntityManager();
//    try {
//        return em.createQuery("SELECT s FROM ShowRequest s WHERE s.name = :name", ShowRequest.class)
//                .setParameter("name", name)
//                .getSingleResult();
//    } catch (Exception e) {
//        logger.error("Erro ao buscar ShowRequest pelo nome: {}", e.getMessage(), e);
//        return null;
//    } finally {
//        em.close();
//        emf.close();
//    }
//}
//    public static Customer getCustomerByVatNumber(VatNumber vatNumberObj) {
//        EntityManagerFactory emf = Persistence.createEntityManagerFactory("eapli.shodrone");
//        EntityManager em = emf.createEntityManager();
//        try {
//            return em.createQuery("SELECT c FROM Customer c WHERE c.vatNumber = :vatNumber", Customer.class)
//                    .setParameter("vatNumber", vatNumberObj)
//                    .getSingleResult();
//        } catch (Exception e) {
//            logger.error("Error retrieving customer by VAT number: {}", e.getMessage(), e);
//            return null;
//        } finally {
//            em.close();
//            emf.close();
//        }
//    }
//
//
//    public void createShowRequest(final Duration duration,
//                                  final NumberOfDrones numberOfDrones,
//                                  final Description description,
//                                  final Address address,
//                                  final Customer customer,
//                                  final Date dataTime) {
//        if (createShowRequestService != null) {
//            createShowRequestService.create(duration, numberOfDrones, description, address, customer, dataTime);
//            return;
//        }
//
//        EntityManager em = emf.createEntityManager();
//        EntityTransaction tx = null;
//
//        try {
//            ShowRequest showRequest = ShowRequest.builder()
//                            .duration(duration)
//                            .numberOfDrones(numberOfDrones)
//                            .description(description)
//                            .address(address)
//                            .customer(customer)
//                            .dataTime(dataTime)
//                            .build();
//
//            tx = em.getTransaction();
//            tx.begin();
//            em.persist(showRequest);
//            tx.commit();
//
//            logger.info("ShowRequest saved successfully: {}", showRequest);
//        } catch (Exception e) {
//            if (tx != null && tx.isActive()) {
//                tx.rollback();
//            }
//            logger.error("Error saving ShowRequest: {}", e.getMessage(), e);
//            throw new RuntimeException("Failed to save ShowRequest: " + e.getMessage(), e);
//        } finally {
//            em.close();
//        }
//    }
//}