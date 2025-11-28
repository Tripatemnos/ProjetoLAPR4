# US317 – Mark show proposal as accepted

## 1. Contexto

**Como** CRM Collaborator,  
**Quero** marcar uma proposta previamente enviada como aceite,  
**Para que**  o sistema avance com o agendamento do show e permita o início da sua preparação.

As CRM Collaborator, I want to mark the proposal as accepted by the customer after it has been accept by a Customer
Representative in the Customer App.

### 1.1 Lista de Tarefas

- **Análise:** Validar estados da proposta e confirmar a aceitação por parte do cliente.
- **Design:** Definir relação entre `ShowProposal` e o estado de aceitação do cliente.
- **Validação:** Garantir que apenas propostas no estado `SENT` e com decisão do cliente igual a `ACCEPTED` podem ser marcadas como aceites.  
- **Segurança:** Apenas CRM Collaborator podem efetuar esta operação

---

## 2. Requisitos

- Marcar uma proposta como aceite (`ACCEPTED`) no backoffice.
- Apenas propostas no estado `SENT` podem ser alteradas.
- A proposta deve conter a decisão do cliente como `ACCEPTED`.
- Atualizar o estado da proposta para `ACCEPTED`.
- Impedir múltiplas alterações ou reversão do estado.

### Dependências / Referências

- **US316:** A proposta tem de ter sido enviada previamente.
- **US371:** A aceitação pelo Customer Representative deve ter ocorrido anteriormente.
- **US318:** O documento da proposta já foi gerado e enviado.

---

## 3. Análise

- A operação de aceitação pelo CRM exige:
  1. Verificar que foi enviada. (Verificação de status)
  2. Verificar que o customer já aceitou a proposta enviada.(Verificação de status)
  3. Modificar o status da proposta conforme a aceitação da mesma (Modificação de status).
  4. Persistir as alterações.
- Caso qualquer pré-condição falhe, a operação deve lançar exceção apropriada.

---

## 4. Desenho

### 4.1 Entidades Envolvidas

- **ShowProposal**
  - `id: Identity`
  - `status: ProposalStatus` (`CUSTOMERACCEPTED`, `ACCEPTED`, ...)
  - `customerDecision: CustomerDecisionStatus` (`ACCEPTED`, `REJECTED`, ...)

---

### 4.2 Diagrama de Sequência

![Diagrama de Sequência](US221_SequenceDiagram_EN.puml)

---

### 4.3 Padrões Aplicados

- **Domain-Driven Design**
- **Service Layer**
- **Aggregate Pattern**
- **Role-based Access Control**

---

## 6. Testes

### Unitários

- Marcar proposta com status diferente de SENT → lançar exceção.
- Marcar proposta com customerDecision != ACCEPTED → lançar exceção.

### Integração

- Verificar persistência de dados na CustomerApp para o BackOffice (vice-versa)
- Proposta já aceite → segunda tentativa deve ser rejeitada

### Segurança

- Apenas CRM Collaborator pode realizar a operação

---

## 7. Integração e Demonstração

Esta funcionalidade afeta:

- **US316** A proposta precisa ter sido enviada.
- **US371** A proposta precisa ter sido aceite pelo Customer Representative.
- **US348** A proposta aceite poderá ser convertida num show agendado posteriormente.


---

## 8. Definição de "Done"

- [ ] Atualização de status persistida corretamente;
- [ ] Validações de estado e decisão do cliente implementadas;
- [ ] Documentação e testes atualizados;

---

## 9. Observações

- Após aceite, a proposta não pode mais ser editada.

**Referências:**

- Enunciado do Projeto Integrador v03b
- US316, US317, US371, US348
