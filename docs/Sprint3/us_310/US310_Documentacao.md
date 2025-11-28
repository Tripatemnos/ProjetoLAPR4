# US310 –Create Show Proposal

## 1. Contexto

**Como** CRM Collaborator,  
**Quero** Criar uma nova proposta de show,  
**Para que** para poder submeter a proposta ao cliente.

As CRM Collaborator I want to start the process for crea ng a show proposal so that we can reply to 
the customer.
### 1.1 Lista de Tarefas

- **Análise:** Regras de criação das Proposals.
- **Design:** Definir as relações e possíveis agregações entre proposal e request.
- **Validação:** Garantir qur todas as proposal tem argumentos válidos e que o estado é válido.
- **Segurança:** Apenas CRM Collaborator podem efetuar esta operação

---

## 2. Requisitos

A funcionalidade deve permitir:

- Adicionar uma nova show proposal.
- Associar a nova show proposal com uma show requeste existente.
- Armazenar todas as informações relevantes da proposta, incluindo o estado inicial (PENDING).
- Permitir adicionar drones e figuras à proposta.

### Dependências / Referências

- **US311**: Um representante é criado automaticamente ao registar um cliente.
- **US312**: Representantes ativos são listados por cliente.

---

## 3. Análise

- Uma Show Proposal é uma entidade referente ao agregado Show Request. A quais são partes do ciclo de vida de um mesmo conseito mas representado em entidades diferentes.
- A Show Proposal é criada por um CRM Collaborator e associada a uma Show Request existente.
- Esta é a proposta inicial que será enviada ao cliente para análise.
- O sistema não deve permitir duplicação de propostas para a mesma Show Request.
- O estado inicial da proposta será PENDING.

---

## 4. Desenho

### 4.1 Entidades Envolvidas

- ShowRequest
- Drone
- Figure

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

- Criar Show Proposal com dados válidos
- Sempre ter de associar a Show Request existente
- Verificar o estado inicial (como PENDING).
- Verificar que não é possível criar uma Show Proposal duplicada para a mesma Show Request.
- Validar que a Show Proposal contém todas as informações necessárias.

### Integração

- Verificar persistência de dados das Show Proposals
- Verificar criação do Show Proposal no repositório
- Validar associação correta ao Show Request
- Verificar que a Show Proposal é listada corretamente na interface do CRM.

### Segurança

- Apenas CRM Collaborator pode realizar a operação

---

## 7. Integração e Demonstração

Esta funcionalidade afeta:

- **US311**
- **US312**
- **US315**
- **US316**
- **US317**
- **US318**

---

## 8. Definição de "Done"

- [ ] User Story implementado e testado
- [ ] Validações realizadas
- [ ] Show Proposal ligado a Show Request existente
- [ ] Estado inicial definido como PENDING
- [ ] Documentação e testes atualizados

---

## 9. Observações

n/a