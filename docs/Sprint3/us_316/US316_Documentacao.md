# US316 – Send show proposal to the customer

## 1. Contexto

**Como** CRM Collaborator,  
**Quero** enviar uma proposta de show ao cliente,
**Para que** o cliente receba um documento formatado contendo todos os detalhes do show e o link para o vídeo de simulação.

As a CRM Collaborator, I want to send the show proposal to the customer.

### 1.1 Lista de Tarefas

- **Análise:** Defenir regras de verificacao e de pré-condicoes
- **Design:** Criar um serviço para formatação de documento e validação do plugin do template.
- **Validação:** Garantir que apenas propostas com simulação aprovada são enviadas.
- **Segurança:** Apenas o CRM Collaborator pode executar esta operação.

---

## 2. Requisitos

A funcionalidade deve permitir:

- Enviar uma proposta de show **somente** se a simulação associada tiver sido aprovada.
- Incorporar no documento detalhes do show (figuras, drones, datas, local) e link para o vídeo de simulação (US315).
- Notificar o Customer Representative (via sistema) que a proposta está disponível. *justificado com as respostas do cliente
- 
### Dependências / Referências

- **US312**: Proposta deve conter lista de figuras
- **US315:** Proposta deve conter o link de vídeo.
- **US318:** Deve existir ao menos um template válido registrado.
- **US347:** O documento gerado deve passar pela validação do plugin antes do envio.
- **US370:** O Customer Representative vai analisar  após receber a proposta.
- **US371:** O Customer Representative vai aceitar/rejeitar após receber a proposta.
---

## 3. Análise

- A operação de envio contém:

---

## 4. Desenho

### 4.1 Entidades Envolvidas

1. Verifica `ShowProposal (simulationStatus == PASSED=)`.
2. Carrega `ProposalTemplate`
3. Gera documento final usando `ProposalGeneratorService` (US347).
4. Valida o documento gerado através de plugin associado ao template.
5. Persiste documento físico/URL (e.g., `/documents/proposals/{proposalId}.pdf`).
6. Atualiza `ShowProposal.status = SENT` e `sentDate = now()`.
7. Opcional: envia notificação via Customer Representative.

---

### 4.2 Diagrama de Sequência

[Diagrama de Sequência](US316_SequenceDiagram.puml)

---

### 4.3 Padrões Aplicados

- **Domain-Driven Design**
- **Service Layer**
- **Aggregate Pattern**
- **Role-based Access Control**
---

## 5. Testes

### Unitários

- Simulação Aprovada (PASSED)
- Simulação Não Aprovada.
- Sem Template Ativo.
- Falhar a validação da Template 

### Integração

- Criar ShowProposal
- Registrar um ProposalTemplate ativo no banco.
- Verificar que:
  1. A show proposal foi enviada
  2. A notificação foi persistida e enviada para a Customer App.

### Segurança

- Apenas CRM Collaborator pode realizar a operação

---

## 6. Integração e Demonstração

Esta funcionalidade afeta:

- **US315** O link do vídeo de simulação deve já estar disponível em ShowProposal.
- **US347:** Geração do documento deverx\á usar o template ativo.

---

## 8. Definição de "Done"

- [ ] Validações: simulação aprovada e template ativo.
- [ ] Documento gerado e salvo na pasta esperada.
- [ ] Status da proposta atualizado.
- [ ] Notificação ao Customer Representative disparada.
- [ ] Testes unitários e de integração cobrindo todos os cenários.

---

## 9. Observações

- A aceitação da proposta pelo Customer Representative (US371) só pode acontecer após o envio (US316).

**Referências:**

- Enunciado do Projeto Integrador (v3b)
- US315, US318, US347, US370, US371
