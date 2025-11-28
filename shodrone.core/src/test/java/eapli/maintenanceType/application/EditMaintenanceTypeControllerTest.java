package eapli.shodrone.maintenanceType.application;

import eapli.shodrone.maintenanceType.dto.MaintenanceTypeDTO;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeReportingRepository;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeRepository;
import eapli.shodrone.maintenance.repositories.MaintenanceRecordRepository;
import eapli.shodrone.maintenanceType.domain.MaintenanceType;
import eapli.shodrone.shared.domain.Description;
import eapli.shodrone.shared.domain.Name;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EditMaintenanceTypeControllerTest {

    private EditMaintenanceTypeService service;
    private MaintenanceTypeRepository typeRepo;
    private MaintenanceRecordRepository recordRepo;
    private EditMaintenanceTypeController controller;

    @BeforeEach
    void setUp() {
        typeRepo = mock(MaintenanceTypeRepository.class);
        recordRepo = mock(MaintenanceRecordRepository.class);
        service = new EditMaintenanceTypeService(typeRepo, recordRepo);

        ListMaintenanceTypeService fakeReportingService = new ListMaintenanceTypeService(new MaintenanceTypeReportingRepository() {
            @Override
            public List<MaintenanceType> listAll() {
                return new ArrayList<>();
            }
        });

        controller = new EditMaintenanceTypeController(service, fakeReportingService);
    }
    @Test
    void deveEditarTipoComDadosValidosSemRegistos() {
        UUID id = UUID.randomUUID();
        MaintenanceType mt = MaintenanceType.builder()
                .maintenanceTypeId(id)
                .name(new Name("OldName"))
                .description(new Description("OldDesc"))
                .build();

        when(typeRepo.ofIdentity(id)).thenReturn(Optional.of(mt));
        when(recordRepo.existsByMaintenanceType(id)).thenReturn(false);
        when(typeRepo.save(any())).thenReturn(mt);

        MaintenanceTypeDTO dto = controller.editMaintenanceType(id, "NovoNome", "NovaDesc");

        assertEquals("NovoNome", dto.getName().getName());
        assertEquals("NovaDesc", dto.getDescription().getDescription());
    }

    @Test
    void deveImpedirEdicaoComRegistosExistentes() {
        UUID id = UUID.randomUUID();
        MaintenanceType mt = MaintenanceType.builder()
                .maintenanceTypeId(id)
                .name(new Name("Tipo"))
                .description(new Description("Desc"))
                .build();

        when(typeRepo.ofIdentity(id)).thenReturn(Optional.of(mt));
        when(recordRepo.existsByMaintenanceType(id)).thenReturn(true);

        assertThrows(IllegalStateException.class, () ->
                controller.editMaintenanceType(id, "NovoNome", "NovaDesc"));
    }



    @Test
    void deveValidarMensagemErroTipoNaoPermitido() {
        UUID id = UUID.randomUUID();
        when(typeRepo.ofIdentity(id)).thenReturn(Optional.empty());

        Exception ex = assertThrows(IllegalArgumentException.class, () ->
                controller.editMaintenanceType(id, "Nome", "Desc"));
        assertTrue(ex.getMessage().contains("MaintenanceType not found"));
    }
}