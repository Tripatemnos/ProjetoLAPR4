# US318 – Configuração de Template de Proposta

## 1. Contexto

**Como** CRM Manager  
**Quero** configurar o template que formata o documento a enviar ao cliente  
**Para que** o documento enviado siga um formato padronizado e validado por um plugin previamente registado.

---

## 2. Requisitos Funcionais

- Permitir ao CRM Manager:
 - Criar, editar e guardar templates de propostas.
 - Selecionar o plugin de validação previamente registado no sistema.
- O template deve suportar placeholders e secções reutilizáveis.
- A validação do conteúdo DSL deve ser delegada a um plugin (`DslPlugin`) registado no sistema.
- O template fica associado à classe `ShowProposal`.

---

## 3. Regras de Negócio

1. Só utilizadores com o papel `CRM_MANAGER` podem configurar templates.
2. Um template é associado a uma versão de `DSL` e validado antes de ser persistido.
3. O plugin usado na validação deve estar ativo e registado.
4. Não é permitido associar mais do que um template simultâneo por proposta.
5. Templates inválidos (com placeholders incorretos ou erros de DSL) são rejeitados.

---

## 4. Modelo de Domínio (Extensão)

Adiciona-se o agregado `ProposalTemplate`, com a seguinte estrutura:

```plantuml
@startuml
class ProposalTemplate <<Entity>> {
  - templateId : Identity
  - name : String
  - content : String
  - dslVersion : String
  - pluginId : String
  - createdAt : DateTime
}
ProposalTemplate --> ShowProposal : formats

class DslPlugin <<Entity>> {
  - pluginId : String
  - deployedAt : DateTime
  - active : boolean
}

ProposalTemplate --> DslPlugin : uses
@enduml
```

---

## 5. Diagramas

### 5.1 Diagrama de Sequência – Registar Template

```plantuml
@startuml
actor CRMManager
participant "RegisterShowProposalTemplateUI"
participant "RegisterShowProposalTemplateController"
participant "DslPluginRegistry"
participant "ProposalTemplateRepository"

CRMManager -> RegisterShowProposalTemplateUI : introduz dados do template
RegisterShowProposalTemplateUI -> RegisterShowProposalTemplateController : submete template
RegisterShowProposalTemplateController -> DslPluginRegistry : validar plugin (pluginId)
DslPluginRegistry --> RegisterShowProposalTemplateController : plugin válido?
RegisterShowProposalTemplateController -> ProposalTemplateRepository : guardar template
ProposalTemplateRepository --> RegisterShowProposalTemplateController : persistido
RegisterShowProposalTemplateController --> RegisterShowProposalTemplateUI : sucesso
@enduml
```

---

## 6. Componentes Java Envolvidos

### `RegisterShowProposalTemplateUI.java`
- Interação com o utilizador CRM Manager.
- Solicita `nome`, `conteúdo do template`, `versão DSL`, `pluginId`.

### `RegisterShowProposalTemplateController.java`
- Verifica se o plugin existe e está ativo.
- Valida o conteúdo do template.
- Persiste a entidade `ProposalTemplate`.

### `ShowProposal.java`
- Pode conter referência ao template aplicado ou metadados derivados do mesmo.

### `ShowProposalEvalFacade.java`
- Realiza a chamada ao plugin para validar o conteúdo DSL antes da aplicação do template.

---

## 7. Validação com Plugin

O plugin é uma implementação da interface `DslPlugin` (definida no domínio), e deve:

- Receber o conteúdo DSL do template.
- Validar a sua estrutura e semântica.
- Devolver um `ValidationResult`.

Exemplo:
```java
ValidationResult result = dslPlugin.validate(templateContent);
if (!result.isValid()) {
   throw new InvalidTemplateException(result.getErrors());
}
```

---

## 8. Requisitos Técnicos

- Os templates são armazenados em base de dados com `content` textual.
- O plugin pode ser carregado dinamicamente via ServiceLoader ou JAR externo.
- A versão DSL é usada para validar a compatibilidade entre o template e o sistema.

---

## 9. Exemplo de Template DSL

```dsl
Template CustomerProposal {
  Title = "Show Proposal for {{customer.name}}";
  Section = "Scheduled on {{proposal.date}} at {{proposal.address}}";
  Footer = "Thank you for your preference!";
}
```