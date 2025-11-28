# US231 - Listar figuras públicas ativas

## 1. Contexto

**Como** Colaborador de CRM,  
**Quero** listar todas as figuras públicas ativas no catálogo,  
**Para que** as possa selecionar durante o desenho de uma proposta de espetáculo.

---

## 2. Requisitos e Critérios de Aceitação

- US231.1 O sistema deve permitir listar todas as figuras com `decommissioned = false`.
- US231.2 Apenas figuras públicas (sem cliente associado/exclusividade) devem ser listadas.
- US231.3 A listagem deve ser apresentada na interface de utilizador ou comando respetivo.
- US231.4 A listagem deve usar DTOs com os dados relevantes da figura.

---

## 3. Análise

A entidade principal é `Figure`, com os seguintes campos relevantes:
- `description`, `dslVersion`, `dslCode`, `category`, `keywords`, `decommissioned`
- Uma figura é pública se não for exclusiva a nenhum cliente.
- É considerada ativa se o campo `decommissioned` estiver a `false`.

---

## 4. Design

### 4.1 Diagrama de Classes

```plantuml
@startuml
class Figure {
  - id : Long
  - description : Description
  - dslVersion : DSLVersion
  - dslCode : DSLCode
  - decommissioned : Decommissioned
  - category : Category
  - keyWords : KeyWords
  - version : Long
}

class Category
class DSLCode
class DSLVersion
class Description
class KeyWords
class Decommissioned

Figure --> Category
Figure --> DSLCode
Figure --> DSLVersion
Figure --> Description
Figure --> KeyWords
Figure --> Decommissioned
@enduml
```
### 4.2 Diagrama de Sequência
```plantuml
@startuml
actor CRM_Collaborator
participant ObtainCatalogController
participant FigureService
participant FigureRepository

CRM_Collaborator -> ObtainCatalogController : obtainCatalog()
activate ObtainCatalogController

ObtainCatalogController -> FigureService : obtainCatalog()
activate FigureService

FigureService -> FigureRepository : findAllActiveNotDecommissioned()
activate FigureRepository
FigureRepository --> FigureService : Iterable<Figure>
deactivate FigureRepository

FigureService --> ObtainCatalogController : Iterable<FigureDto>
deactivate FigureService

ObtainCatalogController --> CRM_Collaborator : Iterable<FigureDto>
deactivate ObtainCatalogController
@enduml
```

---

## 5. Implementação

### 5.1 Repositório – `FigureRepository.java`

```java
@Query("SELECT f FROM Figure f WHERE f.decommissioned = 'NO' AND f.exclusiveClient IS NULL")
Iterable<Figure> findAllActiveNotDecommissioned();
```
### 5.2 Serviço de Aplicação – `FigureService.java`

```java
public Iterable<FigureDto> obtainCatalog() {
  Iterable<Figure> figures = repository.findAllActiveNotDecommissioned();
  return StreamSupport.stream(figures.spliterator(), false)
          .map(FigureDto::from)
          .collect(Collectors.toList());
}
```

### 5.3 Controlador – `ObtainCatalogController.java`
```java
public Iterable<FigureDto> obtainCatalog() {
try {
return service.obtainCatalog();
} catch (Throwable e) {
LOGGER.error("Something went wrong displaying catalog!", e);
LOGGER.warn("Proceeding with no results!");
return new ArrayList<>();
}
}
```
5.4 DTO – FigureDto.java

## 6. Motivação para o uso de DTOs

A implementação da US231 recorre à utilização da classe `FigureDto` para transportar os dados da entidade `Figure` até à camada de apresentação. Esta opção é justificada pelas seguintes razões:

### Encapsulamento e segurança
A entidade `Figure` pode conter dados internos ou sensíveis que não devem ser expostos fora da camada de domínio. O uso de DTOs permite controlar de forma precisa quais os atributos expostos, garantindo que apenas os dados relevantes chegam à interface de utilizador ou API.

### Separação de camadas
Os DTOs ajudam a desacoplar a camada de domínio da camada de apresentação, respeitando o princípio da separação de responsabilidades. Isto facilita a manutenção e evolução do sistema, uma vez que alterações à entidade não afetam diretamente a UI nem vice-versa.

### Transformação e simplificação de dados
Através dos DTOs é possível converter:
- Objetos complexos em representações simples (por exemplo, `Category` para `String`)
- Tipos compostos em primitivos (e vice-versa)
- Estruturas aninhadas em estruturas planas (flattening)

Desta forma, os dados tornam-se mais simples de processar e exibir.

### Eficiência e performance
Utilizando DTOs evitamos a transferência de dados desnecessários, o que reduz a utilização de memória e largura de banda. Além disso, evita-se o carregamento automático de relações (e.g., `@ManyToOne`, `@OneToMany`) que não são necessárias para o caso de uso.

### Facilidade de teste e serialização
Os DTOs, sendo objetos simples (POJOs), são mais fáceis de:
- Serializar para formatos como JSON ou XML
- Mockar em testes unitários
- Validar ou exibir diretamente em interfaces gráficas

---
