# US371 – Accept/Reject Show Proposal

## 1. Contexto

**Como** Customer,  
**Quero** aceitar ou rejeitar uma proposta de show,  
**Para que** possa expressar se concordo com o plano apresentado e, opcionalmente, fornecer feedback.

_As propostas chegam ao Customer App após terem sido enviadas (US316) e precisam de uma resposta final do cliente._

### 1.1 Lista de Tarefas

- **Análise:** Validar pré‑condições da proposta (status correto).
- **Design:** Definir operação de domínio (`accept(...)` / `reject(...)`) e payload de feedback.
- **Validação:** Apenas propostas em `SENT` / `WAITING_FOR_RESPONSE` aceitas/rejeitadas.
- **Segurança:** Somente Customer (representante) autenticado pode executar.

---

## 2. Requisitos

A funcionalidade deve permitir:

1. O cliente visualizar propostas pendentes de decisão.
2. Aceitar ou rejeitar uma proposta.
3. Fornecer feedback textual opcional.
4. Atualizar `ShowProposal.proposalStatus` para `ACCEPTED` ou `REJECTED`.
5. Armazenar `CustomerFeedback` associado à proposta.
6. Impedir ação em propostas já respondidas.

### Dependências / Referências

- **US370** – Analisar uma proposta (listagem).
- **US316** – Proposta enviada previamente.
- **Domain Model** – `ShowProposal.accept(feedback)` / `ShowProposal.reject(feedback)`.

---

## 3. Análise

- Apenas propostas em estado `SENT` (ou `WAITING_FOR_RESPONSE`) podem mudar para `ACCEPTED` ou `REJECTED`.
- Feedback opcional encapsulado em `CustomerFeedback`.
- Estado e feedback persistidos via `ShowProposalRepository`.

---

## 4. Desenho

### 4.1 Entidades Envolvidas

- **ShowProposal**
  - `proposalStatus: ProposalStatus`
  - `customerFeedback: CustomerFeedback`

---

### 4.2 Padrões Aplicados

- **Domain-Driven Design** – comportamento encapsulado em `ShowProposal`.
- **Service Layer** – controller ou aplicação coordena transação.
- **Aggregate Pattern** – `ShowProposal` mantém consistência do estado.

---

## 5. Testes

### Unitários

| Cenário                               | Resultado esperado                                 |
|---------------------------------------|----------------------------------------------------|
| Proposta em `SENT`, decisão `ACCEPT`  | status → `ACCEPTED`, feedback salvo                |
| Proposta em `SENT`, decisão `REJECT`  | status → `REJECTED`, feedback salvo                |
| Proposta em outro estado              | lança `InvalidStateException`                      |
| Feedback nulo                         | aceita sem texto                                   |

### Integração

- Persistência de `ShowProposal` com novo status e feedback.
- UI exibe corretamente atualização.

### Segurança

- Apenas Customer autenticado pode executar a operação.

---

## 6. Integração e Demonstração

- **Fluxo Customer App:** listar → selecionar → decidir → confirmação.
- Afeta: **US370**, **US372** (consulta de shows agendados).

**Demonstração:**

1. Faça login como Customer.
2. Acesse “Minhas Propostas”.
3. Selecione uma proposta marcada como `SENT`.
4. Escolha “Aceitar” ou “Rejeitar” e, se desejar, insira comentário.
5. Clique em “Enviar”.
6. Verifique mensagem de confirmação e recarregue lista — proposta não deve mais aparecer como pendente.

---

## 7. Definição de "Done"

- [ ] Controller implementado e testes unitários verdes.
- [ ] `accept(...)` e `reject(...)` aplicados corretamente no domínio.
- [ ] Persistência via `ShowProposalRepository` validada.
- [ ] Feedback armazenado e exibido na UI.
- [ ] Cenários de erro cobertos (estado inválido).
- [ ] Documentação e exemplos de uso atualizados.

---

## 8. Observações

- A decisão do cliente é final: não há reversão de estado.
- Feedback livre deve ser sanitizado para evitar XSS.

---

**Referências:**
- Enunciado do Projeto Integrador v3b (US371)
- Domain Model: `ShowProposal`, `CustomerFeedback`  
