
package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.shared.domain.Name;
import eapli.shodrone.showProposal.application.CreateShowProposalController;

public class CreateShowProposalUI extends AbstractUI {

    private final CreateShowProposalController controller = new CreateShowProposalController();

    @Override
    protected boolean doShow() {
        try {
            final String nameRequest = Console.readLine("Nome da Show Request:");
            final String nameProposal = Console.readLine("Nome da Show Proposal:");

            controller.addShowProposalFromRequestName(Name.of(nameProposal), Name.of(nameRequest));

            System.out.println("Proposta de show criada com sucesso!");
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao criar proposta de show: " + e.getMessage());
            return false;
        }
    }

    @Override
    public String headline() {
        return "Criar Proposta de Show";
    }
}
