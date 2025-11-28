package eapli.shodrone.showProposal.application;

import eapli.shodrone.showProposal.domain.ProposalStatus;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.showProposal.dto.ShowProposalDTO;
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

class MarkShowProposalAcceptedControllerTest {

    private InMemoryShowProposalRepository repo;
    private MarkShowProposalAcceptedController controller;

    @BeforeEach
    void setUp() {
        repo = new InMemoryShowProposalRepository();
        controller = new MarkShowProposalAcceptedController(repo);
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
        ShowProposal proposal = ShowProposal.create(
                name, showRequest, new Duration(1, 0), new NumberOfDrones(2),
                Date.of(LocalDateTime.now().minusDays(1)), new Description("desc"),
                null, null, new Address("Rua", "Cidade", "1234-567"),
                showRequest.getCustomer(), status, new ArrayList<>()
        );
        // Força o ID para facilitar o teste
        try {
            var field = ShowProposal.class.getDeclaredField("showProposalId");
            field.setAccessible(true);
            field.set(proposal, id);
        } catch (Exception ignored) {}
        return proposal;
    }

    @Test
    void deveListarPropostasAceitesPeloCliente() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.CUSTOMERACCEPTED);
        repo.save(proposal);

        List<ShowProposalDTO> dtos = controller.listCustomerAcceptedProposals();
        assertEquals(1, dtos.size());
        assertEquals(id, dtos.get(0).id);
    }

    @Test
    void deveMarcarPropostaComoAceite() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.CUSTOMERACCEPTED);
        repo.save(proposal);

        controller.markAsAccepted(id);

        assertEquals(ProposalStatus.ACCEPTED, repo.proposals.get(id).getProposalStatus());
    }

    @Test
    void deveLancarExcecaoSePropostaNaoForCustomerAccepted() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.DRAFT);
        repo.save(proposal);

        assertThrows(IllegalStateException.class, () -> controller.markAsAccepted(id));
    }

    @Test
    void deveLancarExcecaoSePropostaNaoExistir() {
        UUID id = UUID.randomUUID();
        assertThrows(IllegalArgumentException.class, () -> controller.markAsAccepted(id));
    }

    // Fake in-memory repository para testes
    static class InMemoryShowProposalRepository implements ShowProposalRepository {
        final Map<UUID, ShowProposal> proposals = new HashMap<>();

        @Override
        public Optional<ShowProposal> ofIdentity(UUID id) {
            return Optional.ofNullable(proposals.get(id));
        }

        @Override
        public ShowProposal save(ShowProposal entity) {
            UUID id = entity.identity();
            if (id == null) {
                // Força um UUID se não existir (simula persistência)
                try {
                    var field = ShowProposal.class.getDeclaredField("showProposalId");
                    field.setAccessible(true);
                    field.set(entity, UUID.randomUUID());
                    id = entity.identity();
                } catch (Exception ignored) {}
            }
            proposals.put(id, entity);
            return entity;
        }

        @Override public Optional<ShowProposal> findByNameProposal(Name name) { return Optional.empty(); }
        @Override public Iterable<ShowProposal> findCreatedShowProposal() { return Collections.emptyList(); }
        @Override public Optional<eapli.shodrone.customer.domain.Entities.CustomerRepresentative> findRepresentativeById(Long id) { return Optional.empty(); }
        @Override public Iterable<ShowProposal> findProposalsReadytoSendByCustomerVatNumber(String vatNumber) { return Collections.emptyList(); }
        @Override
        public Iterable<ShowProposal> findCustomerAcceptedProposals() {
            List<ShowProposal> result = new ArrayList<>();
            for (ShowProposal p : proposals.values()) {
                if (p.getProposalStatus() == ProposalStatus.CUSTOMERACCEPTED) result.add(p);
            }
            return result;
        }
        @Override public Iterable<ShowProposal> findAcceptedProposalsWithoutVideo() { return Collections.emptyList(); }
        @Override public void delete(ShowProposal entity) {}
        @Override public void deleteOfIdentity(UUID entityId) {}
        @Override public Iterable<ShowProposal> findAll() { return Collections.emptyList(); }
        @Override public long count() { return proposals.size(); }
    }

}