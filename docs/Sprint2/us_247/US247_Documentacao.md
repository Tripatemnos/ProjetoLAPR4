# US247 – List figure categories

## 1. Contexto

**Como** Show Designer ou CRM Collaborator,  
**Quero** listar todas as categorias de figuras disponíveis no sistema  
**Para que** possa visualizar e selecionar categorias ao criar ou editar figuras

As a Show Designer or CRM Collaborator, I want to list all figure categories in the catalogue.

---

## 2. Requisitos

A funcionalidade deve permitir:

- Listar todas as categorias de figuras registadas no sistema.
- Apresentar o nome e o estado (ACTIVE ou INACTIVE) de cada categoria.
- A listagem deve estar acessível tanto para Show Designers como para CRM Collaborators.
- Permitir a ordenação alfabética pelo nome da categoria.
- O sistema pode, futuramente, aplicar filtros por estado (não obrigatório nesta US).

### Dependências / Referências

- **US245**: Criação de categorias.
- **US246**: Edição de categorias (refletida na listagem).
- **US248**: Ativação/Inativação afeta o estado apresentado na listagem.
- **Secção 4.2 – US247** do enunciado do projeto.

---

## 3. Análise

- As categorias devem ser apresentadas com o respetivo estado atual.
- A funcionalidade é apenas de leitura, não permite edição ou remoção.
- Deve garantir que a listagem reflete as atualizações feitas por outras user stories.
- Deve garantir que a listagem funciona corretamente com muitas categorias.

---

## 4. Desenho

### 4.1 Entidades Envolvidas

- **FigureCategory**
    - `name` (String)
    - `status` (Enum: ACTIVE, INACTIVE)

---

### 4.2 Diagrama de Sequência (a fazer)


---

### 4.3 Padrões Aplicados

- **Domain-Driven Design**
- **Service Layer**
- **Repository Pattern**
- **Role-based Access Control** (Show Designer ou CRM Collaborator)

---

## 5. Implementação

- Criar endpoint público (para Show Designers e CRM Collaborators) que retorna a lista de categorias.
- A listagem deve incluir nome e estado de cada categoria.
- Opcional: permitir ordenação alfabética por nome.
- Garantir que categorias criadas, editadas ou ativadas/inativadas são refletidas corretamente.

---

## 6. Testes

### Testes Unitários

- Listar categorias existentes com sucesso.
- Verificar que cada entrada contém nome e estado.
- Verificar listagem vazia quando não existem categorias.

### Testes de Integração

- Confirmar integração com US245 (criação).
- Confirmar atualização de nomes (US246) e estados (US248) na listagem.

### Testes de Segurança

- Apenas Show Designers e CRM Collaborators devem aceder à listagem.
- Impedir acesso por utilizadores com outros papéis.

---

## 7. Integração e Demonstração

Esta funcionalidade afeta:

- **US233**: Ao criar figuras, o utilizador escolhe a categoria a partir da listagem.
- **US245**: Categorias criadas devem aparecer nesta listagem.
- **US246/248**: A edição ou inativação deve atualizar a listagem.

---

## 8. Definição de "Done"

- [ ] Categorias listadas com nome e estado corretamente.
- [ ] Testes unitários e de integração validados.
- [ ] Apenas utilizadores autorizados acedem à funcionalidade.
- [ ] Categorias novas, editadas ou inativadas são refletidas.
- [ ] Documentação e diagrama atualizados.

---

## 9. Observações

- Esta funcionalidade serve de base para múltiplas operações futuras com figuras.
- O sistema deve garantir boa performance mesmo com muitas categorias.
- O diagrama de sequência ainda precisa ser convertido para imagem (renderização PlantUML).
