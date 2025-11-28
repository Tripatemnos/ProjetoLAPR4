# US311 – Add drones to a proposal

## 1. Contexto

**Como** CRM Collaborator,  
**Quero** Atribuir drones a uma proposta de show, 
**Para que** possamos incluir drones na proposta enviada ao cliente.

As a CRM Collaborator, I want to register a new representative of a customer.

### 1.1 Lista de Tarefas

- **Análise:** Regras para a atribuição de drones a uma proposta.
- **Design:** Definir as relações e possíveis agregações entre drones e .
- **Validação:** Garantir que todos os drones atribuídos são válidos e que o estado é adequado.
- **Segurança:** Apenas CRM Collaborator podem efetuar esta operação

---

## 2. Requisitos

A funcionalidade deve permitir:

- Associar o drone a uma proposta de show existente.
- Armazenar todas as informações relevantes do drone, incluindo o estado inicial (ACTIVE).
- Permitir a atribuição de múltiplos drones a uma proposta.
- Validar que o drone não está já associado a outra proposta.
- Permitir a remoção de drones de uma proposta.
- Permitir a atualização do estado do drone (por exemplo, de ACTIVE para INACTIVE).

### Dependências / Referências


- **Secção 3.1.2** do enunciado do projeto.

---

## 3. Análise

- Um representante é uma entidade referente ao agregado Customer.
- Representantes são utilizadores do sistema, criados com o papel Customer Representative
- O sistema não deve permitir duplicação de e-mail.
- Não há obrigatoriedade de o e-mail pertencer ao domínio da empresa do cliente.
- O status inicial do representante será ACTIVE.

---

## 4. Desenho

### 4.1 Entidades Envolvidas

- Drone
- Show Proposal
- ProposalStatus {ACTIVE, INACTIVE, PENDING}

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

- Adicionar drone a uma proposta com dados válidos
- Verificar associação a proposta existente
- Verificar estado inicial (como ACTIVE)
- Verificar que o drone não está associado a outra proposta
- Permitir remoção de drones de uma proposta
- Permitir atualização do estado do drone
- Verificar que o drone não pode ser adicionado se já estiver associado a outra proposta

### Integração

- Verificar persistência de dados da Show Proposal e Drone
- Verificar atribuição correta de drones a propostas
- Validar associação entre Drone e Show Proposal

### Segurança

- Apenas CRM Collaborator pode realizar a operação

---

## 7. Integração e Demonstração

Esta funcionalidade afeta:

- **US312**

---

## 8. Definição de "Done"

- [ ] User Story implementado e testado
- [ ] Validações realizadas
- [ ] Drone associado a proposta
- [ ] Documentação e testes atualizados

---

## 9. Observações

n/a
**Referências:**

- Enunciado do Projeto Integrador (v2a)
- US220, US222, US223, US224
