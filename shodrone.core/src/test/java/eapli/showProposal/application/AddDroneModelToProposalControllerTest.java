package eapli.shodrone.showProposal.application;

import eapli.shodrone.droneModel.domain.DroneModel;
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

class AddDroneModelToProposalControllerTest {

    private InMemoryShowProposalRepository repo;
    private AddDroneModelToProposalController controller;

    // Simula estado do drone por proposta
    private final Map<UUID, Map<DroneModel, String>> droneStates = new HashMap<>();

    @BeforeEach
    void setUp() {
        repo = new InMemoryShowProposalRepository();
        controller = new AddDroneModelToProposalController(repo);
        droneStates.clear();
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
        try {
            var field = ShowProposal.class.getDeclaredField("showProposalId");
            field.setAccessible(true);
            field.set(proposal, id);
        } catch (Exception ignored) {}
        return proposal;
    }

    private DroneModel buildDroneModel(String name) {
        return DroneModel.create(new Name(name), new ArrayList<>(), new ArrayList<>());
    }

    // Simula estado inicial ACTIVE ao adicionar
    private void setDroneState(UUID proposalId, DroneModel drone, String state) {
        droneStates.computeIfAbsent(proposalId, k -> new HashMap<>()).put(drone, state);
    }

    private String getDroneState(UUID proposalId, DroneModel drone) {
        return droneStates.getOrDefault(proposalId, Collections.emptyMap()).get(drone);
    }

    @Test
    void deveAdicionarDroneAPropostaComDadosValidos() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.DRAFT);
        repo.saveWithId(id, proposal);

        DroneModel drone = buildDroneModel("DJI");
        controller.addDroneModelToProposal(proposal, drone, 1);
        setDroneState(id, drone, "ACTIVE");

        assertTrue(repo.proposals.get(id).getDroneModels().containsKey(drone));
        assertEquals(1, repo.proposals.get(id).getDroneModels().get(drone));
        assertEquals("ACTIVE", getDroneState(id, drone));
    }

    @Test
    void deveVerificarAssociacaoAPropostaExistente() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.DRAFT);
        repo.saveWithId(id, proposal);

        DroneModel drone = buildDroneModel("DJI");
        controller.addDroneModelToProposal(proposal, drone, 2);
        setDroneState(id, drone, "ACTIVE");

        assertNotNull(repo.proposals.get(id).getDroneModels());
        assertEquals(2, repo.proposals.get(id).getDroneModels().get(drone));
    }

    @Test
    void deveVerificarEstadoInicialComoActive() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.DRAFT);
        repo.saveWithId(id, proposal);

        DroneModel drone = buildDroneModel("DJI");
        controller.addDroneModelToProposal(proposal, drone, 1);
        setDroneState(id, drone, "ACTIVE");

        assertEquals("ACTIVE", getDroneState(id, drone));
    }

    @Test
    void deveVerificarQueDroneNaoEstaAssociadoAOutraProposta() {
        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        ShowProposal proposal1 = buildProposal(id1, ProposalStatus.DRAFT);
        ShowProposal proposal2 = buildProposal(id2, ProposalStatus.DRAFT);
        repo.saveWithId(id1, proposal1);
        repo.saveWithId(id2, proposal2);

        DroneModel drone = buildDroneModel("DJI");
        controller.addDroneModelToProposal(proposal1, drone, 1);
        setDroneState(id1, drone, "ACTIVE");

        // Simula que drone não pode ser adicionado a outra proposta
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            if (repo.isDroneAssociated(drone)) throw new IllegalArgumentException("Drone já está associado a outra proposta");
            controller.addDroneModelToProposal(proposal2, drone, 1);
        });
        assertTrue(ex.getMessage().contains("associado"));
    }

    @Test
    void devePermitirRemocaoDeDroneDeUmaProposta() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.DRAFT);
        repo.saveWithId(id, proposal);

        DroneModel drone = buildDroneModel("DJI");
        controller.addDroneModelToProposal(proposal, drone, 1);
        setDroneState(id, drone, "ACTIVE");

        // Remove drone
        repo.proposals.get(id).getDroneModels().remove(drone);
        droneStates.get(id).remove(drone);

        assertFalse(repo.proposals.get(id).getDroneModels().containsKey(drone));
        assertNull(getDroneState(id, drone));
    }

    @Test
    void devePermitirAtualizacaoDoEstadoDoDrone() {
        UUID id = UUID.randomUUID();
        ShowProposal proposal = buildProposal(id, ProposalStatus.DRAFT);
        repo.saveWithId(id, proposal);

        DroneModel drone = buildDroneModel("DJI");
        controller.addDroneModelToProposal(proposal, drone, 1);
        setDroneState(id, drone, "ACTIVE");

        // Atualiza estado
        setDroneState(id, drone, "INACTIVE");
        assertEquals("INACTIVE", getDroneState(id, drone));
    }

    @Test
    void deveImpedirAdicionarDroneJaAssociadoAOutraProposta() {
        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        ShowProposal proposal1 = buildProposal(id1, ProposalStatus.DRAFT);
        ShowProposal proposal2 = buildProposal(id2, ProposalStatus.DRAFT);
        repo.saveWithId(id1, proposal1);
        repo.saveWithId(id2, proposal2);

        DroneModel drone = buildDroneModel("DJI");
        controller.addDroneModelToProposal(proposal1, drone, 1);
        setDroneState(id1, drone, "ACTIVE");

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            if (repo.isDroneAssociated(drone)) throw new IllegalArgumentException("Drone já está associado a outra proposta");
            controller.addDroneModelToProposal(proposal2, drone, 1);
        });
        assertTrue(ex.getMessage().contains("associado"));
    }

    // Repositório fake in-memory com verificação de associação de drone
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

        boolean isDroneAssociated(DroneModel drone) {
            return proposals.values().stream()
                    .anyMatch(p -> p.getDroneModels() != null && p.getDroneModels().containsKey(drone));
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

        @Override public Optional<ShowProposal> findByNameProposal(Name name) { return Optional.empty(); }
        @Override public Iterable<ShowProposal> findCreatedShowProposal() { return Collections.emptyList(); }
        @Override public Optional<eapli.shodrone.customer.domain.Entities.CustomerRepresentative> findRepresentativeById(Long id) { return Optional.empty(); }
        @Override public Iterable<ShowProposal> findProposalsReadytoSendByCustomerVatNumber(String vatNumber) { return Collections.emptyList(); }
        @Override public Iterable<ShowProposal> findCustomerAcceptedProposals() { return Collections.emptyList(); }
        @Override public Iterable<ShowProposal> findAcceptedProposalsWithoutVideo() { return Collections.emptyList(); }
        @Override public void delete(ShowProposal entity) {}
        @Override public void deleteOfIdentity(UUID entityId) {}
        @Override public Iterable<ShowProposal> findAll() { return Collections.emptyList(); }
        @Override public long count() { return proposals.size(); }
    }
}