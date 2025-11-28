//package eapli.shodrone.showProposal.application;
//
//import eapli.framework.application.UseCaseController;
//import eapli.framework.infrastructure.authz.application.AuthzRegistry;
//import eapli.framework.infrastructure.authz.domain.model.SystemUser;
//import eapli.shodrone.infrastructure.persistence.PersistenceContext;
//import eapli.shodrone.showProposal.domain.ShowProposal;
//import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
//import shodrone.integrations.plugin.dsl.lang.figure.ModelingException;
//import shodrone.integrations.plugin.dsl.lang.proposal.ShowProposalEvalFacade;
//
//import java.io.IOException;
//import java.util.Optional;
//import java.util.UUID;
//
///**
// * Controller para registo/atualização do template de uma ShowProposal.
// * Segue o padrão dos restantes controllers do core.
// */
//@UseCaseController
//public class RegisterShowProposalTemplateController {
//
//    private final ShowProposalRepository showProposalRepository;
//
//    public RegisterShowProposalTemplateController() {
//        this.showProposalRepository = PersistenceContext.repositories().showProposalRepository();
//    }
//
//    /**
//     * Regista ou atualiza o template de uma ShowProposal, validando o template e associando o SystemUser autenticado.
//     *
//     * @param showProposalId ID da proposta
//     * @param template       Conteúdo do template
//     */
//    public void registerTemplate(UUID showProposalId, String template) {
//        // 1. Buscar a proposal pelo ID
//        Optional<ShowProposal> proposalOpt = showProposalRepository.ofIdentity(showProposalId);
//        if (proposalOpt.isEmpty()) {
//            throw new IllegalArgumentException("ShowProposal não encontrada para o id fornecido.");
//        }
//        ShowProposal proposal = proposalOpt.get();
//
//        // 2. Validar o template
//        ShowProposalEvalFacade validator = new ShowProposalEvalFacade();
//        try {
//            validator.validate(template);
//        } catch (IOException | ModelingException e) {
//            throw new IllegalArgumentException("Template inválido: " + e.getMessage(), e);
//        }
//
//        // 3. Obter SystemUser autenticado
//        SystemUser registeredByUser = AuthzRegistry.authorizationService().session().get().authenticatedUser();
//
//        // 4. Registar template e utilizador
//        proposal.registerTemplate(template, registeredByUser);
//        showProposalRepository.save(proposal);
//    }
//}
