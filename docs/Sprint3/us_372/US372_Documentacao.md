# US372 – Listar Shows Agendados

## 1. Contexto

**Como** Customer,  
**Quero** ver a lista dos meus shows agendados,  
**Para que possa** acompanhar os espetáculos que tenho marcados.

Esta user story faz parte da Sprint 3 e introduz a funcionalidade que permite a um Customer consultar os seus shows agendados.

### 1.1 Lista de Tarefas

- **Análise:** Regras de visualização dos shows agendados.

- **Design:** Definir o tipo de lista a ser mostrado por Customer.

- **Implementação:** Garantir que a lista é obtida corretamente.

- **Testes:** Validar a correta exibição dos shows agendados.

## 2. Requisitos

A funcionalidade deve permitir:

- O Customer deve conseguir visualizar a lista de shows agendados.
- A comunicação deve utilizar sockets para obter os dados.

### Dependências / Referências

Esta funcionalidade depende da US371, pois só é possível agendar um show após a aceitação de uma proposta.

## 3. Análise

- É importante que o cliente consiga visualizar as datas dos shows agendados.
- No modelo de domínio, uma ShowProposal está associada a uma ShowRequest, que por sua vez está ligada a um Customer.
- Esta relação permite recuperar todos os shows agendados a partir do cliente.

## 4. Desenho

### 4.1 Entidades Envolvidas

- Customer
- ShowProposal


### 4.2 Padrões Aplicados

- **Domain-Driven Design**
- **Service Layer**
- **Aggregate Pattern**
- **Role-based Access Control**
---

## 6. Testes

- Obter lista de shows agendados a partir do cliente
- Validar o formato e conteúdo dos dados recebidos
- Garantir que apenas shows com proposta aceite são listados
- Validação de comunicação via socket entre cliente e servidor
- Garantir que apenas o Customer autenticado vê os seus shows

## 7. Integração e Demonstração

Esta funcionalidade afeta:

- **US371**

---

8. Definição de "Done"
9. 
- [] Todos os testes unitários e de integração foram realizados com sucesso.
- [] Todas as ShowProposals associadas a um Customer são exibidas corretamente.
- [] A comunicação via socket está implementada e testada.


9. Observações

n/a