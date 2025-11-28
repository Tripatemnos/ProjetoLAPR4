package eapli.shodrone.customer.application;

    import eapli.framework.application.UseCaseController;
    import eapli.framework.infrastructure.authz.application.AuthzRegistry;
    import eapli.shodrone.customer.domain.Entities.Customer;
    import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
    import eapli.shodrone.customer.domain.RepresentativeStatus;
    import eapli.shodrone.customer.repositories.CustomerRepository;
    import eapli.shodrone.infrastructure.persistence.PersistenceContext;
    import eapli.shodrone.user.domain.Roles;
    import jakarta.persistence.EntityManager;
    import jakarta.persistence.EntityManagerFactory;
    import jakarta.persistence.EntityTransaction;
    import jakarta.persistence.Persistence;

    import java.util.ArrayList;
    import java.util.Calendar;
    import java.util.List;

    @UseCaseController
    public class DisableCustomerRepresentativeController {

        private final EntityManagerFactory emf;
        private final CustomerRepository customerRepository = PersistenceContext.repositories().customerRepository();

        public DisableCustomerRepresentativeController() {
            this.emf = Persistence.createEntityManagerFactory("eapli.shodrone");
        }

        public Iterable<Customer> allCustomers() {
            AuthzRegistry.authorizationService().ensureAuthenticatedUserHasAnyOf(Roles.ADMIN, Roles.CRM_COLLABORATOR);
            return customerRepository.findAll();
        }

        public Iterable<CustomerRepresentative> representativesOf(Customer customer) {
            List<CustomerRepresentative> ativos = new ArrayList<>();
            for (CustomerRepresentative r : customer.getRepresentatives()) {
                if (r.getRepresentativeStatus() == RepresentativeStatus.ACTIVE) {
                    ativos.add(r);
                }
            }
            return ativos;
        }

        public void disableRepresentative(Customer customer, CustomerRepresentative representative) {
            AuthzRegistry.authorizationService().ensureAuthenticatedUserHasAnyOf(Roles.ADMIN, Roles.CRM_COLLABORATOR);

            EntityManager em = emf.createEntityManager();
            EntityTransaction tx = null;

            try {
                tx = em.getTransaction();
                tx.begin();

                // Desativar o systemUser associado
                var systemUser = em.merge(representative.getSystemUser());
                systemUser.deactivate(Calendar.getInstance());
                em.merge(systemUser);

                // Atualizar status do representante
                var rep = em.find(CustomerRepresentative.class, representative.getId());
                rep.setRepresentativeStatus(RepresentativeStatus.INACTIVE);
                em.merge(rep);

                tx.commit();
            } catch (Exception e) {
                if (tx != null && tx.isActive()) {
                    tx.rollback();
                }
                throw new RuntimeException("Erro ao desativar representante: " + e.getMessage(), e);
            } finally {
                em.close();
            }
        }
    }