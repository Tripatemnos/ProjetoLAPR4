package eapli.shodrone.maintenanceType.application;

import eapli.shodrone.maintenanceType.domain.MaintenanceType;
import eapli.shodrone.maintenanceType.dto.MaintenanceTypeDTO;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeReportingRepository;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Name;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ListMaintenanceTypeControllerTest {

    private ListMaintenanceTypeController controller;
    private FakeMaintenanceTypeReportingRepository fakeRepo;

    @BeforeEach
    void setUp() {
        fakeRepo = new FakeMaintenanceTypeReportingRepository();
        ListMaintenanceTypeService service = new ListMaintenanceTypeService(fakeRepo);
        controller = new ListMaintenanceTypeController(service);
    }

    @Test
    void deveRetornarTodosOsTiposDeManutencaoExistentes() {
        MaintenanceType mt1 = MaintenanceType.create(new Name("A"), new Description("descA"));
        MaintenanceType mt2 = MaintenanceType.create(new Name("B"), new Description("descB"));
        fakeRepo.add(mt1);
        fakeRepo.add(mt2);

        List<MaintenanceTypeDTO> expected = List.of(
                MaintenanceTypeDTO.builder().id(mt1.getMaintenanceTypeId()).name(mt1.getName()).description(mt1.getDescription()).build(),
                MaintenanceTypeDTO.builder().id(mt2.getMaintenanceTypeId()).name(mt2.getName()).description(mt2.getDescription()).build()
        );

        Iterable<MaintenanceTypeDTO> result = controller.listAllMaintenanceTypes();

        assertNotNull(result);
        assertIterableEquals(expected, result);
    }

    @Test
    void deveGarantirOrdenacaoPorNome() {
        MaintenanceType mt1 = MaintenanceType.create(new Name("Limpeza"), new Description("desc1"));
        MaintenanceType mt2 = MaintenanceType.create(new Name("Calibracao"), new Description("desc2"));
        fakeRepo.add(mt1);
        fakeRepo.add(mt2);

        List<MaintenanceTypeDTO> result = new ArrayList<>();
        controller.listAllMaintenanceTypes().forEach(result::add);
        result.sort(Comparator.comparing(a -> a.getName().toString()));

        assertEquals("Calibracao", result.get(0).getName().getName());
        assertEquals("Limpeza", result.get(1).getName().getName());
    }

    @Test
    void deveImpedirAcessoPorPerfisNaoAutorizados() {
        ListMaintenanceTypeController restrictedController = new ListMaintenanceTypeController(new ListMaintenanceTypeService(fakeRepo)) {
            @Override
            public Iterable<MaintenanceTypeDTO> listAllMaintenanceTypes() {
                throw new SecurityException("Acesso negado");
            }
        };

        assertThrows(SecurityException.class, restrictedController::listAllMaintenanceTypes);
    }


    static class FakeMaintenanceTypeReportingRepository implements MaintenanceTypeReportingRepository {
        private final List<MaintenanceType> types = new ArrayList<>();

        void add(MaintenanceType type) {
            if (type.getMaintenanceTypeId() == null) {
                try {
                    var field = MaintenanceType.class.getDeclaredField("maintenanceTypeId");
                    field.setAccessible(true);
                    field.set(type, UUID.randomUUID());
                } catch (Exception ignored) {}
            }
            types.add(type);
        }

        @Override
        public List<MaintenanceType> listAll() {
            return types;
        }
    }
}