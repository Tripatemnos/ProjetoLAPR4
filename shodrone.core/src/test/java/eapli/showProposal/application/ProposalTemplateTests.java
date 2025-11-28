//package eapli.showProposal.application;
//
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//
//public class ProposalTemplateTests {
//
//    @Test
//    public void testValidTemplateRegistration() {
//        ProposalTemplate template = new ProposalTemplate("Template Padrão", validDsl(), "1.0.0", "validador-v1");
//        ValidationResult result = DslPluginRegistry.validate(template.getPluginId(), template.getContent());
//        assertTrue(result.isValid());
//    }
//
//    @Test
//    public void testPluginNotFound() {
//        ProposalTemplate template = new ProposalTemplate("Template Erro", validDsl(), "1.0.0", "inexistente");
//        Exception exception = assertThrows(RuntimeException.class, () -> {
//            DslPluginRegistry.validate(template.getPluginId(), template.getContent());
//        });
//        assertTrue(exception.getMessage().contains("Plugin não encontrado"));
//    }
//
//    @Test
//    public void testInvalidDslTemplate() {
//        ProposalTemplate template = new ProposalTemplate("Template Inválido", invalidDsl(), "1.0.0", "validador-v1");
//        ValidationResult result = DslPluginRegistry.validate(template.getPluginId(), template.getContent());
//        assertFalse(result.isValid());
//    }
//
//    @Test
//    public void testUnauthorizedAccess() {
//        User user = new User("showdesigner@test.com", UserRole.SHOW_DESIGNER);
//        boolean canAccess = user.hasRole(UserRole.CRM_MANAGER);
//        assertFalse(canAccess);
//    }
//
//    @Test
//    public void testInvalidPlaceholders() {
//        ProposalTemplate template = new ProposalTemplate("Template Placeholders", invalidPlaceholders(), "1.0.0", "validador-v1");
//        ValidationResult result = DslPluginRegistry.validate(template.getPluginId(), template.getContent());
//        assertFalse(result.isValid());
//    }
//
//    private String validDsl() {
//        return "Template CustomerProposal { Title = \"Show Proposal for {{customer.name}}\"; }";
//    }
//
//    private String invalidDsl() {
//        return "Template { Title = \"Proposta\"; "; // falta de fechamento
//    }
//
//    private String invalidPlaceholders() {
//        return "Title = \"Olá {{cliente.nome}}\";";
//    }
//}