package eapli.shodrone.app.backoffice.console.presentation.droneTech;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.maintenanceType.application.EditMaintenanceTypeController;
import eapli.shodrone.maintenanceType.dto.MaintenanceTypeDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class EditMaintenanceTypeUI extends AbstractUI {

    private final EditMaintenanceTypeController controller = new EditMaintenanceTypeController();

    @Override
    protected boolean doShow() {
        System.out.println("\nEditar Tipo de Manutenção:");
        List<MaintenanceTypeDTO> types = new ArrayList<>();
        controller.listAllMaintenanceTypes().forEach(types::add);

        if (types.isEmpty()) {
            System.out.println("Não existem tipos de manutenção.");
            return false;
        }

        int i = 1;
        for (MaintenanceTypeDTO type : types) {
            System.out.printf("%d. Nome: %s | Descrição: %s%n", i++, type.getName().getName(), type.getDescription().getDescription());
        }

        int option = Console.readInteger("Selecione o número do tipo a editar (0 para cancelar): ");
        if (option <= 0 || option > types.size()) {
            System.out.println("Operação cancelada.");
            return false;
        }

        MaintenanceTypeDTO selected = types.get(option - 1);
        String newName = Console.readLine("Novo nome: ");
        String newDescription = Console.readLine("Nova descrição: ");

        try {
            controller.editMaintenanceType(selected.getId(), newName, newDescription);
            System.out.println("Tipo de manutenção editado com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro ao editar: " + e.getMessage());
        }
        return false;
    }

    @Override
    public String headline() {
        return "Edit Maintenance Type";
    }
}