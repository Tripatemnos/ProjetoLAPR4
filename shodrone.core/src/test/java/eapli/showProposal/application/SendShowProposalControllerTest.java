package eapli.shodrone.showProposal.application;

import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.showProposal.domain.ProposalStatus;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.showRequest.domain.ShowRequest;
import eapli.shodrone.showRequest.domain.Duration;
import eapli.shodrone.showRequest.domain.NumberOfDrones;
import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.CustomerStatus;
import eapli.shodrone.customer.domain.VatNumber;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class SendShowProposalControllerTest {

    private InMemoryShowProposalRepository repo;
    private SendShowProposalController controller;

    @BeforeEach
    void setUp() {
        repo = new InMemoryShowProposalRepository();
        controller = new SendShowProposalController(repo);
    }

    private ShowProposal buildProposal(UUID id, ProposalStatus status) {
        Name name = new Name("Show");
        ShowRequest showRequest = ShowRequest.create(
                new Name("Pedido"),
                new Duration(1, 0),
                new NumberOfDrones(2),
                Date.of(LocalDateTime.now().minusDays(1)),
                new Description("desc"),
                new Address("Rua", "Cidade", "1234-567"),
                Customer.create(
                        new VatNumber("PT123456789"),
                        "Empresa",
                        CustomerStatus.CREATED,
                        new Address("Rua", "Cidade", "1234-567"),
                        "912345678",
                        new SystemUser() {}
                )
        );
        return ShowProposal.create(
                name, showRequest, new Duration(1, 0), new NumberOfDrones(2),
                Date.of(LocalDateTime.now().minusDays(1)), new Description("desc"),
                null, null, new Address("Rua", "Cidade", "1234-567"),
                showRequest.getCustomer(), status, new ArrayList<>()
        );
    }

    @Test
    void shouldSendProposalWhenSimulationIsApproved() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.SIMULATED);
        repo.saveWithId(id, proposal);

        controller.sendProposal(id);

        assertEquals(ProposalStatus.SENT, repo.proposals.get(id).getProposalStatus());
    }

    @Test
    void shouldFailIfSimulationIsNotApproved() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.DRAFT);
        repo.saveWithId(id, proposal);

        assertThrows(IllegalStateException.class, () -> controller.sendProposal(id));
    }

    @Test
    void shouldThrowExceptionIfProposalNotFound() {
        UUID id = UUID.randomUUID();
        assertThrows(IllegalArgumentException.class, () -> controller.sendProposal(id));
    }

    // Fake in-memory repository
    static class InMemoryShowProposalRepository implements ShowProposalRepository {
        final Map<UUID, ShowProposal> proposals = new HashMap<>();

        void saveWithId(UUID id, ShowProposal proposal) {
            try {
                var field = ShowProposal.class.getDeclaredField("showProposalId");
                field.setAccessible(true);
                field.set(proposal, id);
            } catch (Exception ignored) {}
            proposals.put(id, proposal);
        }

        @Override
        public Optional<ShowProposal> ofIdentity(UUID id) {
            return Optional.ofNullable(proposals.get(id));
        }

        @Override
        public ShowProposal save(ShowProposal entity) {
            proposals.put(entity.identity(), entity);
            return entity;
        }

        // Métodos não usados nos testes
        @Override public Optional<ShowProposal> findByNameProposal(Name name) { return Optional.empty(); }
        @Override public Iterable<ShowProposal> findCreatedShowProposal() { return Collections.emptyList(); }
        @Override public Optional<CustomerRepresentative> findRepresentativeById(Long id) { return Optional.empty(); }
        @Override public Iterable<ShowProposal> findProposalsReadytoSendByCustomerVatNumber(String vatNumber) { return Collections.emptyList(); }
        @Override public Iterable<ShowProposal> findCustomerAcceptedProposals() { return Collections.emptyList(); }
        @Override public Iterable<ShowProposal> findAcceptedProposalsWithoutVideo() { return Collections.emptyList(); }
        @Override public void delete(ShowProposal entity) {}
        @Override public void deleteOfIdentity(UUID entityId) {}
        @Override public Iterable<ShowProposal> findAll() { return Collections.emptyList(); }
        @Override public long count() { return proposals.size(); }
    }
}