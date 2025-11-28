package eapli.shodrone.infrastructure.bootstrapers.demo;

    import eapli.framework.actions.Action;
    import eapli.framework.domain.repositories.ConcurrencyException;
    import eapli.framework.domain.repositories.IntegrityViolationException;
    import eapli.framework.general.domain.model.EmailAddress;
    import eapli.framework.infrastructure.authz.application.AuthenticationService;
    import eapli.framework.infrastructure.authz.application.AuthorizationService;
    import eapli.framework.infrastructure.authz.application.AuthzRegistry;
    import eapli.framework.infrastructure.authz.application.UserManagementService;
    import eapli.framework.infrastructure.authz.domain.model.Role;
    import eapli.framework.infrastructure.authz.domain.model.SystemUser;
    import eapli.shodrone.customer.domain.*;
    import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
    import eapli.shodrone.customer.repositories.CustomerRepository;
    import eapli.shodrone.infrastructure.persistence.PersistenceContext;
    import eapli.shodrone.usermanagement.domain.Roles;
    import org.apache.logging.log4j.LogManager;
    import org.apache.logging.log4j.Logger;

    import java.util.Calendar;
    import java.util.Set;

    public class CustomerBootstrapper implements Action {

        private static final Logger LOGGER = LogManager.getLogger(CustomerBootstrapper.class);

        private final AuthorizationService authz = AuthzRegistry.authorizationService();
        private final AuthenticationService authenticationService = AuthzRegistry.authenticationService();
        private final UserManagementService userManagementService = AuthzRegistry.userService();
        private final CustomerRepository customerRepository = PersistenceContext.repositories().customerRepository();

//        private final CreateCustomerController controller = new CreateCustomerController(authz, customerRepository);

        @Override
        public boolean execute() {
            authenticateForBootstrapping();

            registerCustomerWithRepresentative("PT123456789", "Shodrone", "Main Street", "Porto", "4000-001");

            return true;
        }

        private boolean registerCustomerWithRepresentative(String vatStr, String company,
                                                          String street, String city, String zipCode) {
            try {
                final VatNumber vat = new VatNumber(vatStr);
                final Address address = new Address(street, city, zipCode);

                // Dados do representante
                final String firstName = "joaquim";
                final String lastName = "gomes";
                final String emailStr = "joaquim@shodrone.pt";
                final EmailAddress email = EmailAddress.valueOf(emailStr);
                final String phone = "911111111";
                final Position position = new Position("CEO");
                final String password = "Password1";

                // Criar SystemUser com role CUSTOMER_REPRESENTATIVE
                final Set<Role> roles = Set.of(Roles.CUSTOMER_REPRESENTATIVE);
                final Calendar createdOn = Calendar.getInstance();

                final SystemUser user = userManagementService.registerNewUser(
                        emailStr, password, firstName, lastName, emailStr, roles, createdOn
                );

                // Criar representante e associar utilizador
                final CustomerRepresentative representative = CustomerRepresentative.builder()
                        .position(position)
                        .firstName(firstName)
                        .lastName(lastName)
                        .phoneNumber(phone)
                        .build();
                representative.assignUser(user);

                // Registar cliente
//                controller.addCustomerWithRepresentative(vat, company, CustomerStatus.CREATED,
//                        CustomerPriority.REGULAR, address, representative, phone,user);

                LOGGER.info("Customer '{}' with representative '{}' created successfully", company, emailStr);
                return true;

            } catch (ConcurrencyException | IntegrityViolationException e) {
                LOGGER.warn("Customer or user may already exist. Details: {}", e.getMessage());
                LOGGER.trace("Exception details", e);
                return false;
            } catch (Exception e) {
                LOGGER.error("Error registering customer '{}': {}", company, e.getMessage());
                LOGGER.debug("Full error", e);
                return false;
            }
        }

        protected void authenticateForBootstrapping() {
            authenticationService.authenticate("admin", "Password1");
        }
    }