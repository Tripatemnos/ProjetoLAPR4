# US373 – Obter Informação de Show

## 1. Contexto

**Como** Customer,  
**Quero** ver os detalhes de um show (agendado ou passado), incluindo modelos de drones, figuras, duração, etc.,  
**Para que** saiba o que vou assistir.

Esta user story faz parte da Sprint 3 e introduz a funcionalidade que permite a um **Customer** visualizar os detalhes de um show.

### 1.1 Lista de Tarefas

- **Análise:** Regras de visualização dos detalhes do show.
- **Design:** Definir o tipo de dados a serem mostrados.
- **Implementação:** Garantir que os detalhes são obtidos corretamente.
- **Testes:** Validar a correta exibição dos detalhes do show.

---

## 2. Requisitos

A funcionalidade deve permitir:

- Um servidor deve ligar-se à base de dados e obter a informação do show.
- A informação devolvida deve conter os dados mais relevantes do show.
- Deve ser usada comunicação por **sockets** para obter os dados do show.

### Dependências / Referências

- **US371** pois só após aceitação da proposta é que o show é considerado agendado.

---

## 3. Análise

- É essencial que o cliente consiga visualizar os detalhes de shows agendados ou anteriores.
- No modelo de domínio, a ShowProposal está relacionada com uma ShowRequest (many-to-one), e a ShowRequest com um Customer (many-to-one).
- Isso permite aceder aos detalhes do show a partir do cliente.

---

## 4. Desenho

### 4.1 Entidades Envolvidas

- Customer
- ShowRequest
- ShowProposal
- Drone
- Figure

### 4.2 Padrões Aplicados

- **Domain-Driven Design**
- **Service Layer**
- **Aggregate Pattern**
- **Client/Server via Socket Communication**

---

## 6. Testes

### Unitários

- Obter detalhes de um show com dados válidos
- Verificar se a informação inclui modelos de drones, figuras, duração, etc.
- Garantir que apenas shows agendados ou passados são acessíveis

### Integração

- Testar comunicação via socket entre cliente e servidor
- Verificar recuperação de dados no repositório
- Validar a correta formação da resposta para a UI

### Segurança

- Garantir que apenas o cliente autenticado pode aceder às suas informações de shows

---

## Implementação

A implementação segue a análise e design definidos:

- Utiliza o padrão `repository`. Criado o `ShowReportingRepository` para consultar ShowProposal e ShowRequest.
- Adicionadas funções para tratar pedidos de informação de shows.
- Adicionadas views e validações para mostrar os detalhes de shows.
- O cliente envia o pedido ao servidor, que responde com os dados do show.
- Criado para permitir consultas eficientes de propostas e pedidos.


---

## 7. Integração e Demonstração

Esta funcionalidade afeta:

...
---

## 8. Observações

n/a