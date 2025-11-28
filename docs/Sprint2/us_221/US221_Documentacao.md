# US221 – Add a customer representative

## 1. Contexto

**Como** CRM Collaborator,  
**Quero** registar um novo representante de um dado cliente
**Para que** para os representantes de um dado cliente serem capazes de representar o cliente via COSTUMER APP

As a CRM Collaborator, I want to register a new representative of a customer.

### 1.1 Lista de Tarefas

- **Análise:** Regras de criação dos representantes.
- **Design:** Definir as relações e possíveis agregações entre cliente e o utilizador.
- **Validação:** Garantir singularidade do e-mail introduzido e uma correta associaçao ao cliente
- **Segurança:** Apenas CRM Collaborator podem efetuar esta operação

---

## 2. Requisitos

A funcionalidade deve permitir:

- Adicionar um novo representante a um cliente ativo.
- Associar o representante ao cliente e criar uma entrada correspondente na entidade Customer.
- Armazenar o nome, e-mail, posição e estado inicial do representante (ACTIVE)
- Garantir que o e-mail fornecido é único no sistema.
- Permitir adicionar representantes com e-mails externos à empresa do cliente.

### Dependências / Referências

- **US220**: Um representante é criado automaticamente ao registar um cliente.
- **US222**: Representantes ativos são listados por cliente.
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

- Customer
- CustomerRepresentative
- User
- Enum RepresentativeStatus { ACTIVE, INACTIVE }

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

- Criar representante com dados válidos
- Impedir a criação com um e-mail duplicado
- Representante é associado a um cliente
- Verificar o estado inicial (como ACTIVE).

### Integração

- Verificar persistência de dados do representante
- Verificar criação do User correspondente
- Validar associação correta ao cliente

### Segurança

- Apenas CRM Collaborator pode realizar a operação

---

## 7. Integração e Demonstração

Esta funcionalidade afeta:

- **US222** Representantes criados aparecem na listagem.
- **US223/224** Representantes podem ser editados ou desativados após criação.

---

## 8. Definição de "Done"

- [ ] User Story implementado e testado
- [ ] Validações realizadas
- [ ] CustomerRepresentative ligado ao Customer
- [ ] User criado com papel adequado
- [ ] Documentação e testes atualizados

---

## 9. Observações

- O sistema deve estar preparado para múltiplos representantes por cliente.

**Referências:**

- Enunciado do Projeto Integrador (v2a)
- US220, US222, US223, US224
