# US246 – Edit figure category

## 1. Contexto

**Como** Show Designer,  
**Quero** editar uma categoria existente no catálogo de figuras  
**Para que** possa corrigir ou atualizar o nome da categoria quando necessário

As a Show Designer, I want to edit an existing figure category in the figure category catalogue.

---

## 2. Requisitos

A funcionalidade deve permitir:

- Editar o **nome** de uma categoria de figura existente.
- Validar que o novo nome é único no sistema (não sensível a maiúsculas/minúsculas).
- Impedir a edição de categorias inativas.
- Manter o estado atual da categoria após a edição (não alterar ACTIVE/INACTIVE).
- Não permitir deixar o nome vazio após a edição.

### Dependências / Referências

- **US245**: Criação de categorias.
- **US247**: Listagem de categorias (antes e depois da edição).
- **US248**: Ativação/Inativação da categoria (pode afetar se é possível editar).
- **Secção 4.2 – US246** do enunciado do projeto.

---

## 3. Análise

- Apenas o nome da categoria pode ser editado.
- A edição deve ser feita apenas se a categoria estiver ativa.
- O sistema deve validar se o novo nome é único (ignorar capitalização).
- A funcionalidade é acessível apenas por utilizadores com o papel de Show Designer.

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

- Criar endpoint para atualização do nome de uma categoria por parte de Show Designers.
- Garantir que apenas categorias ativas podem ser editadas.
- Verificar se o novo nome já existe no sistema (case-insensitive).
- Atualizar a entidade `FigureCategory` com o novo nome mantendo o estado atual.
- Rejeitar inputs inválidos (ex: nome vazio).

---

## 6. Testes

### Testes Unitários

- Editar categoria com novo nome válido.
- Impedir edição com nome já existente (case-insensitive).
- Impedir edição se categoria estiver inativa.
- Verificar que o estado da categoria não é alterado.

### Testes de Integração

- Validar persistência após edição.
- Confirmar que a listagem (US247) reflete o nome atualizado.
- Confirmar rejeição se nome for inválido ou duplicado.

### Testes de Segurança

- Apenas utilizadores com papel de **Show Designer** podem editar categorias.

---

## 7. Integração e Demonstração

Esta funcionalidade afeta:

- **US245**: A edição complementa a criação de categorias.
- **US247**: A listagem de categorias deve refletir alterações no nome.
- **US248**: Se a categoria for inativa, a edição deve ser impedida.

---

## 8. Definição de "Done"

- [ ] O nome da categoria pode ser alterado com sucesso.
- [ ] Validação de unicidade e não-vazio do novo nome.
- [ ] Estado da categoria não é modificado.
- [ ] Apenas Show Designers podem aceder a esta funcionalidade.
- [ ] Testes realizados e documentação atualizada.

---

## 9. Observações

- A edição é restrita a categorias ativas.
- O nome antigo não deve ser mantido em histórico.
- Pode ser necessário atualizar visualizações onde o nome da categoria é exibido.
- O diagrama de sequência ainda deve ser convertido em imagem renderizada a partir do código PlantUML.
