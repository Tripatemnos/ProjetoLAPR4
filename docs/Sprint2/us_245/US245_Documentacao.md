# US245 – Add figure category

## 1. Contexto

**Como** Show Designer,  
**Quero** adicionar uma nova categoria de figura ao catálogo  
**Para que** as figuras possam ser melhor organizadas e classificadas por tipo

As a Show Designer, I want to add a figure category to the figure category catalogue.

---

## 2. Requisitos

A funcionalidade deve permitir:

- Adicionar uma nova categoria de figura ao catálogo de categorias de figuras.
- Armazenar o nome da categoria.
- Garantir que o nome da categoria é único (não sensível a maiúsculas/minúsculas).
- Permitir o registo de categorias mesmo que ainda não existam figuras associadas.
- O estado inicial da categoria é **ACTIVE**.

### Dependências / Referências

- **US246**: Edição de categorias existentes.
- **US247**: Listagem de todas as categorias.
- **US248**: Ativação/Inativação de categorias.
- **Secção 3.1.3** e **4.2 – US245** do enunciado do projeto.

---

## 3. Análise

- As categorias de figuras servem para classificar as figuras disponíveis no catálogo.
- Uma categoria é identificada pelo seu nome, o qual deve ser único no sistema (ignorar capitalização).
- O estado inicial da categoria deve ser ACTIVE, permitindo a sua utilização imediata em novas figuras.
- A funcionalidade deve garantir que não são criadas categorias duplicadas.

---

## 4. Desenho

### 4.1 Entidades Envolvidas

- **FigureCategory**
    - `name` (String, único, insensitive case)
    - `status` (Enum: ACTIVE, INACTIVE)

---

### 4.2 Diagrama de Sequência (a fazer)

---

### 4.3 Padrões Aplicados

- **Domain-Driven Design**
- **Service Layer**
- **Repository Pattern**
- **Role-based Access Control**

---

## 5. Implementação

- Criar endpoint no backoffice para permitir o registo de uma nova categoria por utilizadores com o papel de Show Designer.
- Validar a unicidade do nome da categoria, ignorando diferenças de maiúsculas/minúsculas.
- Persistir a entidade `FigureCategory` com estado inicial `ACTIVE`.
- Rejeitar a operação se já existir uma categoria com o mesmo nome (case-insensitive).

---

## 6. Testes

### Testes Unitários

- Criar categoria com nome válido e único.
- Impedir criação de categoria com nome já existente (case-insensitive).
- Verificar que o estado inicial é `ACTIVE`.

### Testes de Integração

- Verificar persistência da nova categoria.
- Verificar que a categoria aparece corretamente na listagem de categorias (US247).
- Verificar que uma nova figura pode ser atribuída a essa categoria (US233).

### Testes de Segurança

- Apenas utilizadores com o papel de **Show Designer** podem aceder a esta funcionalidade.

---

## 7. Integração e Demonstração

Esta funcionalidade afeta:

- **US233**: As figuras criadas podem ser associadas a esta nova categoria.
- **US247**: A nova categoria deve aparecer na listagem após ser criada.
- **US248**: A nova categoria pode posteriormente ser ativada/inativada.

---

## 8. Definição de "Done"

- [ ] A categoria é criada com sucesso.
- [ ] Nome é único e validado (case-insensitive).
- [ ] Estado inicial da categoria é `ACTIVE`.
- [ ] Apenas utilizadores com o papel **Show Designer** têm acesso à funcionalidade.
- [ ] Testes unitários e de integração executados e verificados.
- [ ] Documentação e diagramas atualizados.

---

## 9. Observações

- O sistema deve estar preparado para suportar múltiplas categorias.
- O nome da categoria pode conter espaços e caracteres especiais, mas não pode ser vazio.
- Categorias inativas não devem ser atribuídas a novas figuras (ver US248).
- O diagrama de sequência ainda está por renderizar no formato final (.png) a partir do código PlantUML.
