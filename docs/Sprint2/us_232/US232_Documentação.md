# US232 – Pesquisa no Catálogo de Figuras

## 1. Contexto

**Como** Colaborador CRM,  
**Quero** pesquisar o catálogo de figuras por categoria e/ou palavra-chave,  
**Para que** possa encontrar rapidamente figuras relevantes para uma proposta de espetáculo.

Esta user story expande a funcionalidade de listagem de figuras públicas (US231), permitindo ao utilizador aplicar filtros para refinar os resultados com base em critérios relevantes para o negócio.

### 1.1 Lista de Tarefas

- **Análise:** Definir o comportamento da pesquisa e os critérios de filtragem.
- **Design:** Adaptar o serviço existente da US231 para aplicar filtros.
- **Validação:** Confirmar resultados consistentes com os critérios fornecidos.
- **Segurança:** Garantir que só utilizadores autorizados acedem à pesquisa.

---

## 2. Requisitos

Esta funcionalidade deve permitir:

- Pesquisar figuras **públicas e ativas** com base em:
  - **Categoria**
  - **Palavra-chave**
- Ignorar **acentos** e **maiúsculas/minúsculas** na pesquisa por palavras-chave.
- Permitir a combinação de filtros (ex: categoria + keyword).
- Manter os requisitos de segurança e acesso já definidos na US231.

### Dependências / Referências

- **US231 – Listar Figuras Públicas**: Esta user story reutiliza a listagem base, adicionando lógica de filtragem.
- **Secção 3.1.3 do enunciado**: Define os atributos das figuras e a sua organização por categorias e keywords.

---

## 3. Análise

Segundo o enunciado:
- Cada figura pertence a uma **categoria única**.
- Cada figura pode ter **várias palavras-chave** (keywords).
- A pesquisa deve ser tolerante a erros comuns (ex: caixa e acentuação).
- O catálogo pode crescer bastante, pelo que a filtragem é essencial para usabilidade.

A filtragem deve ser feita com base em:
- `Figure.category.name`
- `Figure.keywords.contains(keyword)` (com normalização)

---

## 4. Diagramas

#### Diagrama de Sequência

![Sequence Diagram](US232_SequenceDiagram.svg)

#### Diagrama de Caso de Uso

![Use Case Diagram](US232_UseCaseDiagram.svg)

---

## 5. Implementação


| Camada              | Classe / Método                                    | Responsabilidade-chave                                   |
|---------------------|-----------------------------------------------------|----------------------------------------------------------|
| **Controller**      | `SearchFigureController.searchFigure()`            | Recebe termo de pesquisa, lida com exceções, devolve lista de DTOs   |
| **Service**         | `FigureService.searchFigure(String searchTerm)`    | Orquestra pesquisa no repositório, filtra e converte `Figure` → `FigureDto` |
| **Repository**      | `FigureRepository.findBySearchTerm(String)`        | Executa a pesquisa na base de dados (por categoria ou keyword) |
| **Domínio**         | `KeyWords.matchesSearchTerm(String)`               | Verifica se uma keyword contém o termo (insensitive) |

### 5.1 Exemplo de método no controlador

```java
public Iterable<FigureDto> searchFigure(String searchTerm){
  try {
    return service.searchFigure(searchTerm);
  } catch (Throwable e) {
    LOGGER.error("Something went wrong searching for figure!", e);
    return new ArrayList<>();
  }
}
```

### 5.2 Exemplo de método no serviço

```java
public Iterable<FigureDto> searchFigure(String searchTerm) {
Iterable<Figure> figures = figureRepository.findBySearchTerm(searchTerm);
List<FigureDto> result = new ArrayList<>();
for (Figure figure : figures) {
result.add(mapper.toDto(figure));
}
return result;
}
```

---

## 6. Testes

### Unitários
- Pesquisa por categoria exata
- Pesquisa por palavra-chave (com e sem acentos)
- Pesquisa combinada

### Integração
- Verificação de resultados reais com base de dados

### Funcionais
- Pesquisar figura que existe → resultado correto
- Pesquisar com filtros inválidos → resultado vazio

---

## 7. Integração e Demonstração

Será demonstrada juntamente com:

- **US231** (como extensão)
- **US312** (durante escolha de figuras)

---

## 8. Definição de "Done"

- [ ] Filtragem por categoria e palavra-chave implementada
- [ ] Normalização de texto (case/acentos) aplicada corretamente
- [ ] Resultados apenas com figuras públicas e ativas
- [ ] Testes implementados com sucesso
- [ ] UI funcional com filtros
- [ ] Documentação atualizada

---

## 9. Observações

- A filtragem atual não inclui múltiplas palavras-chave (ex: “estrela 3D colorida”).
- Pode ser estendida no futuro com autocomplete, tags, ou relevância por frequência de uso.

**Referências:**
- Enunciado do Projeto Integrador (v2a)
- Documentação da US231
- Java Stream API para filtros funcionais
