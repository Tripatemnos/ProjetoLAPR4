# US341 - Validate figure description

## 1. Contexto

**Como** Show Designer,  
**Quero** Validar a descrição de uma figura,  
**Para que** Para seer registrada de forma correta.


### 1.1 Lista de Tarefas

- **Análise:** Regras de criação de descrições de Figuras.
- **Design:** Definir as regras e exceções da Descrição.
- **Validação:** Garantir que a descrição respeite todas as regras impostas atendendo as exceções .
- **Segurança:** O sistme comprova automatiacamente que a descrição é válida e não permite a criação de figuras com descrições inválidas.

---

## 2. Requisitos

A funcionalidade deve permitir:

- Validar a descrição de uma figura.
- Armazenar a descrição de forma consistente.
- Permitir a atualização da descrição, desde que respeite as regras de validação.
- Garantir que a descrição não contenha caracteres inválidos ou formatos errôneos.
- Permitir a remoção de descrições inválidas.
- Validar que a descrição não exceda o tamanho máximo permitido.


### Dependências / Referências

- **US340**: Pluguin DSL

---

## 3. Análise

- A descrição de uma figura é uma entidade que deve ser validada antes de ser registrada.
- A descrição deve seguir regras específicas de formatação e conteúdo.
- O sistema deve garantir que a descrição não contenha caracteres inválidos ou formatos errôneos.
- O tamanho máximo da descrição deve ser respeitado.
- O sistema deve permitir a atualização da descrição, desde que respeite as regras de validação.

---

## 4. Desenho

### 4.1 Entidades Envolvidas

- Description
- Drone
- Figure

---



### 4.3 Padrões Aplicados

- **Domain-Driven Design**
- **Service Layer**
- **Aggregate Pattern**
- **Role-based Access Control**
---

## 6. Testes

### Unitários

- Validar descrição de figura com dados válidos
- Validar atualização de descrição de figura com dados válidos
- Validar remoção de descrição inválida
- Validar que a descrição não excede o tamanho máximo permitido

### Integração

### Segurança

- A descrição deve ser validada automaticamente pelo sistema.

---

## 7. Integração e Demonstração

Esta funcionalidade afeta:

---

## 8. Definição de "Done"

- [ ] User Story implementado e testado
- [ ] Validações realizadas
- [ ] Testes unitários e de integração realizados

---

## 9. Observações

n/a