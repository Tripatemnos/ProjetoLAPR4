package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.showProposal.application.MarkShowProposalAcceptedController;
import eapli.shodrone.showProposal.dto.ShowProposalDTO;

import java.util.List;
import java.util.UUID;

public class MarkShowProposalAcceptedUI extends AbstractUI {
    @Override
    protected boolean doShow() {
        MarkShowProposalAcceptedController controller = new MarkShowProposalAcceptedController();

        List<ShowProposalDTO> proposals = controller.listCustomerAcceptedProposals();
        if (proposals.isEmpty()) {
            System.out.println("Não existem propostas aceites pelo cliente para marcar como aceites.");
            return false;
        }
        System.out.println("Propostas aceites pelo cliente:");
        for (ShowProposalDTO dto : proposals) {
            System.out.printf("ID: %s | Nome: %s | Cliente: %s | Estado: %s\n", dto.id, dto.name, dto.customerName, dto.status);
        }
        String proposalIdStr = Console.readLine("Introduza o ID da proposta a marcar como aceite: ");
        try {
            controller.markAsAccepted(UUID.fromString(proposalIdStr));
            System.out.println("Proposta marcada como aceite com sucesso!");
        } catch (Exception e) {
            System.out.printf("Erro ao marcar proposta como aceite: %s\n", e.getMessage());
        }
        return true;
    }

    @Override
    public String headline() {
        return "Marcar Proposta de Show como Aceite";
    }
}

