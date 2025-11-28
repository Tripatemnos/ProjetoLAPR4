package eapli.shodrone.customer.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.customer.domain.Position;
import eapli.shodrone.customer.domain.RepresentativeStatus;
import eapli.shodrone.customer.domain.VatNumber;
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
import java.util.UUID;

@UseCaseController
public class AddCustomerRepresentativeController {
    private static final Logger logger = LoggerFactory.getLogger(AddCustomerRepresentativeController.class);
    private final EntityManagerFactory emf;
    private final CustomerRepository customerRepository = PersistenceContext.repositories().customerRepository();

    public AddCustomerRepresentativeController() {
        this.emf = Persistence.createEntityManagerFactory("eapli.shodrone");
        logger.info("AddCustomerRepresentativeController initialized with EntityManagerFactory");
    }

    public void addRepresentativeToCustomer(
            String vatNumberStr,
            String firstName,
            String lastName,
            String email,
            String phoneNumber,
            String positionTitle,
            String password
    ) {
        AuthzRegistry.authorizationService().ensureAuthenticatedUserHasAnyOf(Roles.ADMIN, Roles.CRM_COLLABORATOR);

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = null;

        try {
            // Buscar o cliente
            VatNumber vatNumber = new VatNumber(vatNumberStr);
            Customer customer = customerRepository.findByVATNumber(vatNumber)
                    .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado com esse VAT"));


            // Criar o SystemUser para o representante
            AddUserController userController = new AddUserController();
            Set<Role> repRoles = new HashSet<>();
            for (Role role : userController.getRoleTypes()) {
                if (role.toString().equalsIgnoreCase("CUSTOMER_REPRESENTATIVE")) {
                    repRoles.add(role);
                }
            }
            if (repRoles.isEmpty()) {
                throw new IllegalArgumentException("Representative role not found.");
            }
            SystemUser repUser = userController.addUser(
                    email,
                    password,
                    firstName,
                    lastName,
                    email,
                    repRoles
            );

            // Criar o representante
            Position position = new Position(positionTitle);
            CustomerRepresentative representative = CustomerRepresentative.builder()
                    .firstName(firstName)
                    .lastName(lastName)
                    .position(position)
                    .phoneNumber(phoneNumber)
                    .systemUser(repUser)
                    .representativeStatus(RepresentativeStatus.ACTIVE)
                    .build();

            // Associar ao cliente
            customer.addRepresentative(representative);

            // Persistir  transação
            tx = em.getTransaction();
            tx.begin();
            em.merge(customer);
            tx.commit();

            logger.info("Customer representative added and saved successfully: {}", representative);
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            logger.error("Error saving customer representative: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to save customer representative: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}