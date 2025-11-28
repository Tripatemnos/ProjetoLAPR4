package eapli.shodrone.showProposal.application;

import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.CustomerStatus;
import eapli.shodrone.customer.domain.Entities.Customer;
import eapli.shodrone.customer.domain.Entities.CustomerRepresentative;
import eapli.shodrone.customer.domain.VatNumber;
import eapli.shodrone.shared.domain.Date;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showRequest.domain.Duration;
import eapli.shodrone.showRequest.domain.NumberOfDrones;
import eapli.shodrone.showRequest.domain.ShowRequest;
import eapli.shodrone.showRequest.repositories.ShowRequestRepository;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class CreateShowProposalControllerTest {

    private CreateShowProposalController controller;
    private InMemoryShowProposalRepository showProposalRepository;
    private InMemoryShowRequestRepository showRequestRepository;

    @BeforeEach
    void setUp() {
        showProposalRepository = new InMemoryShowProposalRepository();
        showRequestRepository = new InMemoryShowRequestRepository();
        controller = new CreateShowProposalController(showProposalRepository, showRequestRepository);
    }

    private Customer createCustomer() {
        return Customer.create(
                new VatNumber("PT123456789"),
                "Empresa X",
                CustomerStatus.CREATED,
                new Address("Rua X", "Cidade", "1234-567"),
                "912345678",
                new SystemUser() {}
        );
    }

    private ShowRequest createShowRequest(Name name) {
        return ShowRequest.create(
                name,
                new Duration(1, 0),
                new NumberOfDrones(2),
                Date.of(LocalDateTime.now().minusDays(1)),
                new Description("desc"),
                new Address("Rua X", "Cidade", "1234-567"),
                createCustomer()
        );
    }

    @Test
    void deveCriarPropostaComNomeDePedidoExistente() {
        Name proposalName = new Name("Proposta 1");
        Name showRequestName = new Name("Pedido 1");
        ShowRequest showRequest = createShowRequest(showRequestName);
        showRequestRepository.save(showRequest);

        ShowProposal result = controller.addShowProposalFromRequestName(proposalName, showRequestName);

        assertNotNull(result);
        assertEquals(proposalName, result.getName());
    }

    @Test
    void deveLancarExcecaoSeNomeDoPedidoNaoExistir() {
        Name proposalName = new Name("Proposta 2");
        Name showRequestName = new Name("Inexistente");

        assertThrows(IllegalArgumentException.class, () ->
                controller.addShowProposalFromRequestName(proposalName, showRequestName));
    }

    @Test
    void deveLancarExcecaoSeNomeDaPropostaJaExistir() {
        Name proposalName = new Name("Proposta 3");
        Name showRequestName = new Name("Pedido 2");
        ShowRequest showRequest = createShowRequest(showRequestName);
        showRequestRepository.save(showRequest);

        controller.addShowProposalFromRequestName(proposalName, showRequestName);

        assertThrows(IllegalArgumentException.class, () ->
                controller.addShowProposalFromRequestName(proposalName, showRequestName));
    }

    // Fake in-memory ShowProposalRepository
    static class InMemoryShowProposalRepository implements ShowProposalRepository {
        final Map<Name, ShowProposal> proposals = new HashMap<>();

        @Override
        public Optional<ShowProposal> findByNameProposal(Name name) {
            return Optional.ofNullable(proposals.get(name));
        }

        @Override
        public ShowProposal save(ShowProposal entity) {
            proposals.put(entity.getName(), entity);
            return entity;
        }

        // Métodos não usados nos testes
        @Override public Optional<ShowProposal> ofIdentity(UUID id) { return Optional.empty(); }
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

    // Fake in-memory ShowRequestRepository
    static class InMemoryShowRequestRepository implements ShowRequestRepository {
        final Map<Name, ShowRequest> requests = new HashMap<>();

        @Override
        public Optional<ShowRequest> findByName(Name name) {
            return Optional.ofNullable(requests.get(name));
        }

        @Override
        public ShowRequest save(ShowRequest entity) {
            requests.put(entity.getName(), entity);
            return entity;
        }

        // Métodos não usados nos testes
        @Override public Optional<ShowRequest> findById(UUID showRequestId) { return Optional.empty(); }
        @Override public Iterable<ShowRequest> findByCustomer(Customer customer) { return Collections.emptyList(); }
        @Override public Optional<ShowRequest> ofIdentity(UUID id) { return Optional.empty(); }
        @Override public void delete(ShowRequest entity) {}
        @Override public void deleteOfIdentity(UUID entityId) {}
        @Override public Iterable<ShowRequest> findAll() { return Collections.emptyList(); }
        @Override public long count() { return requests.size(); }
    }
}