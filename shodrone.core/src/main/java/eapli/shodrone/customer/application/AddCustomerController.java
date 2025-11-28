// shodrone.core/src/main/java/eapli/shodrone/customer/application/AddCustomerController.java
package eapli.shodrone.customer.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.customer.domain.*;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.user.domain.Roles;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@UseCaseController
public class AddCustomerController {

    private static final Logger logger = LoggerFactory.getLogger(AddCustomerController.class);
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final EntityManagerFactory emf;

    public AddCustomerController() {
        this.emf = Persistence.createEntityManagerFactory("eapli.shodrone");
        logger.info("AddCustomerController initialized with EntityManagerFactory");
    }

    public void addCustomerWithRepresentative(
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
        authz.ensureAuthenticatedUserHasAnyOf(Roles.ADMIN, Roles.CRM_COLLABORATOR);

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = null;

        try {
            // Verifica se já existe cliente com o mesmo VAT
            boolean exists = em.createQuery(
                            "SELECT COUNT(c) > 0 FROM Customer c WHERE c.vatNumber.number = :vat", Boolean.class)
                    .setParameter("vat", vatNumber.number())
                    .getSingleResult();

            if (exists) {
                logger.warn("Customer already exists with VAT: {}", vatNumber);
                throw new IllegalArgumentException("Customer already exists.");
            }

            Customer customer = Customer.create(
                    vatNumber,
                    companyName,
                    status,
                    address,
                    phoneNumber,
                    repUser
            );

            CustomerRepresentative representative = CustomerRepresentative.builder()
                    .firstName(repFirstName)
                    .lastName(repLastName)
                    .systemUser(repUser)
                    .representativeStatus(RepresentativeStatus.ACTIVE)
                    .build();
            customer.addRepresentative(representative);

            tx = em.getTransaction();
            tx.begin();
            em.persist(customer);
            tx.commit();

            logger.info("Customer and representative saved successfully: {}", customer);
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            logger.error("Error saving customer: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to save customer: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}
