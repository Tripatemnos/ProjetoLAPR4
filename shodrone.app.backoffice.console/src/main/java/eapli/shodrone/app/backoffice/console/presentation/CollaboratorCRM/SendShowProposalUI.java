package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.showProposal.application.SendShowProposalController;
import eapli.shodrone.showProposal.domain.ShowProposal;

import java.util.UUID;


public class SendShowProposalUI extends AbstractUI {
    @Override
    protected boolean doShow() {
        SendShowProposalController controller = new SendShowProposalController();
        String vatNumber = Console.readLine("Introduza o VAT Number do cliente: ");
        var proposals = controller.findProposalsReadyToSendForCustomer(vatNumber);
        if (!proposals.iterator().hasNext()) {
            System.out.println("Não existem propostas prontas para envio para este cliente.");
            return false;
        }
        System.out.println("Propostas prontas para envio:");
        for (ShowProposal p : proposals) {
            System.out.printf("ID: %s | Nome: %s\n", p.identity(), p.getName());
        }
        String proposalIdStr = Console.readLine("Introduza o ID da proposta a enviar: ");
        try {
            controller.sendProposal(UUID.fromString(proposalIdStr));
            System.out.println("Proposta enviada com sucesso!");
        } catch (Exception e) {
            System.out.printf("Erro ao enviar proposta: %s\n", e.getMessage());
        }
        return true;
    }

    @Override
    public String headline() {
        return "Enviar Proposta de Show ao Cliente";
    }
}
