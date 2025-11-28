package eapli.maintenanceType.application;

import eapli.shodrone.maintenanceType.application.AddMaintenanceTypeController;
import eapli.shodrone.maintenanceType.domain.MaintenanceType;
import eapli.shodrone.maintenanceType.repositories.MaintenanceTypeRepository;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.shared.domain.Description;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AddMaintenanceTypeControllerTest {

    private MaintenanceTypeRepository repo;
    private AddMaintenanceTypeController controller;

    @BeforeEach
    void setUp() {
        repo = mock(MaintenanceTypeRepository.class);
        controller = new AddMaintenanceTypeController(repo);
    }

    // T1: Adicionar um tipo de manutenção válido e confirmar sua persistência
    @Test
    void deveAdicionarTipoManutencaoValidoEConfirmarPersistencia() {
        String nome = "Inspeção";
        String descricao = "Inspeção de rotina";
        when(repo.findMaintenanceByName(new Name(nome))).thenReturn(Optional.empty());
        when(repo.save(any(MaintenanceType.class))).thenAnswer(invocation -> invocation.getArgument(0));

        MaintenanceType resultado = controller.addMaintenanceType(nome, descricao);

        assertEquals(nome, resultado.getName().getName());
        assertEquals(descricao, resultado.getDescription().getDescription());
        verify(repo).save(any(MaintenanceType.class));
    }

    // T2: Rejeitar a adição de tipo de manutenção com nome duplicado
    @Test
    void deveRejeitarNomeDuplicado() {
        String nome = "Inspeção";
        MaintenanceType existente = new MaintenanceType(
                UUID.randomUUID(), new Name(nome), new Description("desc"));
        when(repo.findMaintenanceByName(new Name(nome))).thenReturn(Optional.of(existente));

        assertThrows(IllegalArgumentException.class, () -> controller.addMaintenanceType(nome, "desc"));
    }

    // T4: Garantir a validação de todos os campos obrigatórios
    @Test
    void deveValidarCamposObrigatorios() {
        assertThrows(IllegalArgumentException.class, () -> controller.addMaintenanceType(null, "desc"));
        assertThrows(IllegalArgumentException.class, () -> controller.addMaintenanceType("Nome", null));
        assertThrows(IllegalArgumentException.class, () -> controller.addMaintenanceType("", "desc"));
        assertThrows(IllegalArgumentException.class, () -> controller.addMaintenanceType("Nome", ""));
    }
}