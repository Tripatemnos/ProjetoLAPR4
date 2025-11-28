package eapli.shodrone.customer.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.customer.repositories.CustomerRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.user.domain.Roles;
import eapli.shodrone.usermanagement.application.AddUserController;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashSet;
import java.util.Set;

@UseCaseController
public class EditCustomerRepresentativeController {

    private static final Logger logger = LoggerFactory.getLogger(EditCustomerRepresentativeController.class);
    private final EntityManagerFactory emf;
    private final CustomerRepository customerRepository = PersistenceContext.repositories().customerRepository();

    public EditCustomerRepresentativeController() {
        this.emf = Persistence.createEntityManagerFactory("eapli.shodrone");
        logger.info("EditCustomerRepresentativeController initialized with EntityManagerFactory");
    }

    public Iterable<Customer> customers() {
        AuthzRegistry.authorizationService().ensureAuthenticatedUserHasAnyOf(Roles.ADMIN, Roles.CRM_COLLABORATOR);
        return customerRepository.findAll();
    }

    public Iterable<CustomerRepresentative> representativesOf(Customer customer) {
        // Aqui pode-se filtrar apenas os ativos, se necessário
        return customer.getRepresentatives();
    }

    public boolean updateRepresentative(Customer customer, CustomerRepresentative representative,
                                        boolean changePhone, String newPhoneNumber,
                                        boolean changeEmail, String newEmail, String newPassword) {
        AuthzRegistry.authorizationService().ensureAuthenticatedUserHasAnyOf(Roles.ADMIN, Roles.CRM_COLLABORATOR);

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = null;
        boolean updated = false;

        try {
            tx = em.getTransaction();
            tx.begin();

            Customer managedCustomer = em.merge(customer);
            CustomerRepresentative managedRep = em.merge(representative);

            if (changePhone && newPhoneNumber != null && !newPhoneNumber.isBlank()
                    && !newPhoneNumber.equals(managedRep.getPhoneNumber())) {
                managedRep.setPhoneNumber(newPhoneNumber);
                updated = true;
            }
            if (changeEmail && newEmail != null && !newEmail.isBlank()
                    && !newEmail.equals(managedRep.getEmail())) {
                // Desativar o SystemUser antigo
                SystemUser oldUser = managedRep.getSystemUser();
                if (oldUser != null && oldUser.isActive()) {
                    oldUser.deactivate(java.util.Calendar.getInstance());
                    em.merge(oldUser);
                }
                // Criar e associar o novo SystemUser
                SystemUser newUser = createNewSystemUser(managedRep, newEmail, newPassword);
                managedRep.assignUser(newUser);
                updated = true;
            }

            if (updated) {
                em.merge(managedRep);
                em.merge(managedCustomer);
            }

            tx.commit();
            logger.info("Representative updated successfully: {}", managedRep);
            return updated;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            logger.error("Error updating representative: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to update representative: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    private SystemUser createNewSystemUser(CustomerRepresentative rep, String newEmail, String password) {
        AddUserController userController = new AddUserController();
        Set<Role> repRoles = new HashSet<>();
        for (Role role : userController.getRoleTypes()) {
            if (role.toString().equalsIgnoreCase("CUSTOMER_REPRESENTATIVE")) {
                repRoles.add(role);
            }
        }
        return userController.addUser(
                newEmail,
                password,
                rep.getFirstName(),
                rep.getLastName(),
                newEmail,
                repRoles
        );
    }
}