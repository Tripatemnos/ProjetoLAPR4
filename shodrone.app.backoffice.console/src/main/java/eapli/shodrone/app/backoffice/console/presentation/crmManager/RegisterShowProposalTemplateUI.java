//package eapli.shodrone.app.backoffice.console.presentation.crmManager;
//
//import eapli.framework.presentation.console.AbstractUI;
//import eapli.framework.io.util.Console;
//import eapli.shodrone.showProposal.application.RegisterShowProposalTemplateController;
//
//import java.util.UUID;
//
//public class RegisterShowProposalTemplateUI extends AbstractUI {
//    private final RegisterShowProposalTemplateController controller = new RegisterShowProposalTemplateController();
//
//    @Override
//    protected boolean doShow() {
//        try {
//            String proposalIdStr = Console.readLine("ID da Show Proposal:");
//            UUID proposalId = UUID.fromString(proposalIdStr);
//            String template = Console.readLine("Insira o conteúdo do template:");
//            controller.registerTemplate(proposalId, template);
//            System.out.println("Template registado com sucesso!");
//        } catch (Exception e) {
//            System.out.println("Erro ao registar template: " + e.getMessage());
//        }
//        return false;
//    }
//
//    @Override
//    public String headline() {
//        return "Registar/Atualizar Template de Show Proposal";
//    }
//}
