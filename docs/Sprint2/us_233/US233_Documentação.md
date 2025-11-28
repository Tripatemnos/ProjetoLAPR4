# US233 – Adicionar Figura ao Catálogo

## 1. Contexto

**Como** Show Designer,  
**Quero** adicionar uma figura ao catálogo,  
**Para que** ela possa ser reutilizada em propostas de espetáculos e execuções futuras.

Esta user story permite que os Show Designers registrem novas figuras no sistema, classificando-as com categoria e palavras-chave. A figura poderá ser pública ou exclusiva para um cliente específico, dependendo do objetivo do espetáculo.

### 1.1 Lista de Tarefas

- **Análise:** Definir os campos obrigatórios para o registo de figuras.
- **Design:** Criar o fluxo de inserção no repositório e estrutura de entidade.
- **Validação:** Garantir unicidade do código, e consistência dos campos obrigatórios.
- **Segurança:** Garantir que apenas utilizadores autenticados com papel Show Designer adicionam figuras.

---

## 2. Requisitos

A funcionalidade deve permitir:

- Inserção de uma nova figura com os seguintes atributos:
  - Código
  - Descrição
  - Versão
  - Categoria (obrigatória)
  - Lista de palavras-chave
  - Código DSL e versão DSL
  - Designer (atual utilizador)
  - Cliente (caso seja exclusiva)
- O estado inicial da figura será **ACTIVE**.
- A figura será pública, exceto se estiver associada a um cliente.

### Dependências / Referências

- **US231 – Listar Figuras Públicas**: As figuras inseridas aqui podem aparecer na listagem.
- **US232 – Pesquisa no Catálogo de Figuras**: A figura poderá ser pesquisada posteriormente.
- **Secção 3.1.3** do enunciado do projeto

---

## 3. Análise

- Se `cliente == null` → figura é pública
- Se `cliente != null` → figura é exclusiva
- Cada figura pode conter um conjunto de palavras-chave (sem limite explícito)
- Cada figura pertence a uma única categoria (já existente ou a ser criada previamente)

---

## 4. Desenho

### 4.1 Modelo de Domínio Envolvido

- `Figure` (entidade principal)
- `Category` (associação obrigatória)
- `Client` (opcional)
- `DSLVersion` (value object)

### 4.2 Diagramas

#### Diagrama de Sequência

![Sequence Diagram](US233_SequenceDiagram.svg)

#### Diagrama de Caso de Uso

![Use Case Diagram](US233_UseCaseDiagram.svg)

---

### 4.3 Padrões Aplicados

- **Domain-Driven Design**
- **Repository Pattern**
- **Service Layer**
- **Role-based Authorization**

---

## 5. Implementação

### Repositório
```java
void save(Figure figure);
boolean existsByCode(String code);
```

### Serviço
```java
public class RegisterFigureService {
    private final FigureRepository repo;

    public void register(FigureDTO dto) {
        if (repo.existsByCode(dto.code())) {
            throw new DuplicateCodeException();
        }

        Figure figure = new Figure(dto.code(), dto.description(), dto.version(), dto.dslCode(), 
                                   dto.dslVersion(), dto.category(), dto.keywords(), 
                                   dto.client(), dto.designer(), FigureStatus.ACTIVE);
        repo.save(figure);
    }
}
```

### Interface de Utilizador

Prompt para introduzir:
- Código
- Descrição
- Versão
- DSL e versão
- Categoria (escolher de lista)
- Palavras-chave (lista separada por vírgulas)
- Cliente (opcional)

---

## 6. Testes

### Unitários
- Criar figura com todos os campos válidos
- Tentativa de criação com código duplicado → exceção

### Integração
- Gravar figura na base de dados e verificar persistência

### Funcionais
- Validação de campos obrigatórios
- Registo por utilizador com role diferente → bloqueado

---

## 7. Integração e Demonstração

- **US231**: figura inserida aqui deve poder aparecer na listagem pública
- **US232**: figura inserida deve ser pesquisável

---

## 8. Definição de "Done"

- [ ] Validação de dados obrigatórios
- [ ] Verificação de unicidade de código
- [ ] Repositório e serviço funcional
- [ ] UI funcional e clara
- [ ] Acesso restrito a Show Designers
- [ ] Testes realizados com sucesso
- [ ] Documentação atualizada

---

## 9. Observações

- Este fluxo assume que categorias já foram previamente criadas.
- No futuro, poderá ser incluída validação de código DSL via plugin (ver US341).
- Suporte a múltiplas versões da mesma figura poderá ser refinado mais tarde.

**Referências:**
- Enunciado do Projeto (v2a)
- Slides DDD (EAPLI)
- US231/US232

