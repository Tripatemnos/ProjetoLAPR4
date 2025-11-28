# US248 – Inactivate/Activate a Figure Category

---

## 1. Contexto

**Como** Show Designer,  
**Quero** inativar ou ativar uma categoria de figura existente no catálogo,  
**Para que** seja possível controlar se uma categoria pode ser usada na criação de novas figuras.

---

## 2. Requisitos

A funcionalidade deve permitir:

- Inativar uma categoria de figura, impedindo que esta seja usada na criação de novas figuras.
- Ativar uma categoria de figura previamente inativada.
- Garantir que apenas categorias existentes podem ser ativadas ou inativadas.
- Apenas utilizadores com o papel de **Show Designer** podem aceder à funcionalidade.

### Dependências / Referências

- **US245**: Adição de novas categorias.
- **US246**: Edição de categorias existentes.
- **US247**: Listagem de todas as categorias.
- **Secção 3.1.3** e **4.2 – US248** do enunciado do projeto.

---

## 3. Análise

- As categorias são utilizadas para classificar figuras no catálogo.
- O estado da categoria (ativo/inativo) determina se pode ser usada em novas figuras.
- Uma categoria inativa **não deve** ser apresentada como opção ao adicionar figuras (ex. US233).
- A alteração do estado não deve afetar figuras já existentes que utilizem a categoria.
- A operação deve ser segura, com validação do nome (case-insensitive) e existência da categoria.

---

## 4. Desenho

### 4.1 Entidades Envolvidas

- **FigureCategory**
    - `name` (String, único, insensitive case)
    - `status` (Enum: ACTIVE, INACTIVE)

---

### 4.2 Diagrama de Sequência

(por fazer)

---

### 4.3 Padrões Aplicados

- **Domain-Driven Design**
- **Service Layer**
- **Repository Pattern**
- **Role-based Access Control**

---

## 5. Implementação

- Criar endpoint que permita a um **Show Designer** ativar/inativar uma categoria.
- Validar se a categoria existe (nome insensitive case).
- Atualizar o estado para `ACTIVE` ou `INACTIVE`, conforme a operação.
- Garantir persistência da alteração.
- Rejeitar a operação caso a categoria não exista.

---

## 6. Testes

### Testes Unitários

- Alterar estado de uma categoria existente com sucesso.
- Rejeitar pedido de alteração se a categoria não existir.
- Verificar que o estado é corretamente atualizado na entidade.

### Testes de Integração

- Confirmar persistência da alteração de estado.
- Verificar que categorias inativas não podem ser atribuídas a novas figuras (ex. US233).
- Confirmar que a listagem de categorias (US247) reflete o novo estado.

### Testes de Segurança

- Apenas utilizadores com o papel **Show Designer** podem executar esta operação.

---

## 7. Integração e Demonstração

Esta funcionalidade afeta:

- **US233**: Impede a utilização de categorias inativas ao criar novas figuras.
- **US247**: A listagem de categorias deve mostrar o estado atualizado.
- **US245**/**US246**: A criação e edição de categorias são complementadas com esta funcionalidade de gestão de estado.

---

## 8. Definição de "Done"

- [ ] A categoria tem o seu estado alterado corretamente.
- [ ] Apenas utilizadores com o papel **Show Designer** têm acesso à funcionalidade.
- [ ] Nome validado de forma insensitive case.
- [ ] Categorias inativas não podem ser usadas na criação de figuras.
- [ ] Estado refletido corretamente na listagem (US247).
- [ ] Testes unitários e de integração realizados com sucesso.
- [ ] Documentação e diagramas atualizados.

---

## 9. Observações

- A operação é idempotente: ativar uma categoria já ativa ou inativar uma já inativa não deve causar erro.
- O nome da categoria deve continuar a ser validado sem distinguir maiúsculas/minúsculas, conforme definido em US245.
- A funcionalidade não deve permitir a criação implícita de categorias — só pode alterar o estado de categorias existentes.
- O diagrama de sequência e o caso de uso devem ser renderizados a partir do código PlantUML existente.

---

## Diagrama de Caso de Uso

(por fazer)
