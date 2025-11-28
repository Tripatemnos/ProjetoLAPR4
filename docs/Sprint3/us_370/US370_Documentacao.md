# US372 – Analyse a proposal

## 1. Contexto

**Como** Customer Representa ,  
**Quero** Ver na minha apelicação as propostas de show,
**Para que possa** para poder descarregar o ficheiro.


### 1.1 Lista de Tarefas

- **Análise:** Regras de visualização dos shows agendados.

- **Design:** Definir a forma de apresentação das propostas.

- **Implementação:** Garantir que as propostas são obtidas corretamente.

- **Testes:** Validar a correta exibição dos shows agendados.

## 2. Requisitos

A funcionalidade deve permitir:

- O Customer Representante deve conseguir visualizar a lista de propostas de shows propostas.
- Descarregar o ficheiro da proposta.
- A comunicação deve utilizar sockets para obter os dados.


### Dependências / Referências



## 3. Análise

- É importante que o cliente consiga visualizar as propostas de shows Proposals.
- Possa descarregar o ficheiro da proposta.
- Aceder a proposta de show a partir da app Cliente.
## 4. Desenho

### 4.1 Entidades Envolvidas

- Customer Representante
- ShowProposal


### 4.2 Padrões Aplicados

- **Domain-Driven Design**
- **Service Layer**
- **Aggregate Pattern**
- **Role-based Access Control**
---

## 6. Testes

- Obter lista de propostas de shows por clinete
- Validar o formato e conteúdo dos dados recebidos
- Garantir que apenas propostas com estado SEND são listadas
- Validação de comunicação via socket entre cliente e servidor
- Garantir que apenas o Customer Representante autenticado vê as suas propostas
- Garantir que o ficheiro da proposta pode ser descarregado corretamente

## 7. Integração e Demonstração

Esta funcionalidade afeta:


---

## 8. Definição de "Done"

- [] Todos os testes unitários e de integração foram realizados com sucesso.
- [] Todas as ShowProposals associadas a um Customer são exibidas corretamente.
- [] A comunicação via socket está implementada e testada.
- [] O ficheiro da proposta pode ser descarregado corretamente.
- [] A proposta de show é apresentada de forma clara e acessível ao cliente.


## 9. Observações

n/a