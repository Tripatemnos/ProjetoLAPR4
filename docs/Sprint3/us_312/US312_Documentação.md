# US312 – Adicionar Figura a uma Proposta de Espetáculo

## 1. Enunciado

**Como** CRM Collaborator  
**Quero** adicionar uma das figuras disponíveis a uma proposta de espetáculo  
**Para que** possa construir a proposta com base em figuras aprovadas e reutilizáveis.

**Regras funcionais:**
- Apenas figuras ativas podem ser adicionadas.  
- Uma figura pode ter múltiplas ocorrências na mesma proposta.  
- Uma figura não pode aparecer em posições consecutivas na proposta.

---

## 2. Requisitos

- Listar todas as figuras ativas disponíveis para seleção.
- Permitir selecionar uma proposta de espetáculo existente (com estado `DRAFT`).
- Adicionar uma figura a uma posição específica da proposta.
- Validar que a mesma figura não seja usada em posições consecutivas.
- Guardar as alterações à proposta.

---

## 3. Análise de Domínio

Com base no modelo de domínio fornecido:

- A entidade `Figure` possui um estado (`Status`) e está ligada a uma `Category`, que também tem um estado (`CategoryStatus`).
- A entidade `ShowProposal` é o agregado responsável pela proposta de espetáculo.
- A ligação entre `ShowProposal` e as figuras associadas ao espetáculo não está explicitamente modelada, mas presume-se que as figuras estejam referenciadas de forma ordenada através de um campo como `DSLDescription` ou uma lista dedicada.

Para garantir a correta implementação desta user story, o sistema deve:

- Permitir consultar todas as figuras com `Status = PUBLIC` e `CategoryStatus = ACTIVE`.
- Garantir que a adição de uma figura verifica se esta é igual à última figura adicionada.

---

## 4. Regras de Negócio

| Código | Regra |
|--------|-------|
| RN1 | Apenas figuras com `Status = PUBLIC` e cuja `Category.Status = ACTIVE` podem ser adicionadas. |
| RN2 | Uma figura pode ser adicionada múltiplas vezes à mesma proposta. |
| RN3 | Uma figura não pode ser colocada em duas posições consecutivas numa mesma proposta. |
| RN4 | A adição de figuras apenas é permitida quando a proposta estiver em estado `DRAFT`. |

---

## 5. Lógica de Aplicação

```java
boolean canAdd(Figure figure, List<Figure> currentFigures) {
    if (currentFigures.isEmpty()) return true;
    Figure lastFigure = currentFigures.get(currentFigures.size() - 1);
    return !lastFigure.equals(figure);
}
```

---

## 6. Casos de Teste

| Cenário | Resultado Esperado |
|---------|--------------------|
| Adicionar uma figura ativa | Sucesso |
| Adicionar uma figura inativa | Erro |
| Adicionar a mesma figura duas vezes seguidas | Erro |
| Adicionar a mesma figura em posições não consecutivas | Sucesso |
| Adicionar figuras a uma proposta que não está em `DRAFT` | Erro |

---

## 7. Diagrama de Classes (Simplificado)

```plantuml
@startuml
hide methods
hide stereotypes

class AddFigureToProposalController
class ShowProposalService
class ShowProposal
class Figure

AddFigureToProposalController --> ShowProposalService
ShowProposalService --> ShowProposal
ShowProposalService --> Figure

Figure : +Status
ShowProposal : +List<Figure>
@enduml
```

---

## 8. Diagrama de Sequência

```plantuml
@startuml
actor "CRM Collaborator" as User
boundary UI
controller AddFigureToProposalController
entity ShowProposalService
entity ShowProposal

User -> UI : Seleciona proposta e figura
UI -> AddFigureToProposalController : addFigureToProposal()
AddFigureToProposalController -> ShowProposalService : addFigureToProposal(proposalId, figureId)
ShowProposalService -> ShowProposal : getProposal(proposalId)
ShowProposalService -> Figure : getFigure(figureId)
ShowProposalService -> ShowProposal : addFigure(figura)
ShowProposal -> ShowProposalService : valida figura consecutiva
ShowProposalService -> AddFigureToProposalController : resultado
AddFigureToProposalController -> UI : feedback
@enduml
```

---

## 9. Artefactos de Implementação

- `AddFigureToProposalController.java` – Controlador responsável por orquestrar a adição da figura.
- `ShowProposalService.java` – Serviço de domínio que implementa a lógica de negócio da proposta.
- `AddFigureToProposalUI.java` – Interface de utilizador baseada em consola.
- `Figure.java` – Entidade da figura.
- `CreateShowProposalController.java` – Pode ser reutilizado para a gestão de propostas.

---

## 10. Validação da User Story

| Critério | Verificado |
|----------|------------|
| Interface permite a seleção e adição de figuras | Sim |
| Apenas figuras ativas aparecem na lista | Sim |
| Validação de consecutividade é aplicada | Sim |
| Edição apenas possível em estado `DRAFT` | Sim |