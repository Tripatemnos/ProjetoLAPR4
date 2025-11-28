package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.droneModel.domain.DroneModel;
import eapli.shodrone.showProposal.application.AddDroneModelToProposalController;
import eapli.shodrone.showProposal.domain.ShowProposal;
import eapli.shodrone.droneModel.repositories.DroneModelRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shared.domain.Name;

import java.util.List;
import java.util.Scanner;

public class AddDroneModelToProposalUI extends AbstractUI {
    private final AddDroneModelToProposalController controller = new AddDroneModelToProposalController();

    @Override
    protected boolean doShow() {
        List<ShowProposal> proposals = controller.listProposalsEligibleForDroneModel();
        if (proposals.isEmpty()) {
            System.out.println("Não existem propostas elegíveis.");
            return false;
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira o nome da Show Proposal: ");
        String nomeProposta = sc.nextLine();
        ShowProposal proposal = proposals.stream()
                .filter(p -> p.getName().toString().equalsIgnoreCase(nomeProposta))
                .findFirst()
                .orElse(null);
        if (proposal == null) {
            System.out.println("Proposta não existe.");
            return false;
        }
        DroneModelRepository droneModelRepo = PersistenceContext.repositories().droneModelRepository();
        System.out.print("Insira o nome do DroneModel: ");
        sc.nextLine(); // Limpar buffer
        String nomeDroneModel = sc.nextLine();
        DroneModel droneModel = droneModelRepo.findByName(new Name(nomeDroneModel)).orElse(null);
        if (droneModel == null) {
            System.out.println("DroneModel não existe.");
            return false;
        }
        System.out.print("Quantidade: ");
        int quantity = sc.nextInt();
        try {
            controller.addDroneModelToProposal(proposal, droneModel, quantity);
            System.out.println("DroneModel adicionado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        return false;
    }

    @Override
    public String headline() {
        return "Adicionar DroneModel a ShowProposal";
    }
}
