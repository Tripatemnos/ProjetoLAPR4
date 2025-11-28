# Testes Unitários - US312

## 1. shouldAddActiveFigureSuccessfully
**Dado** uma figura ativa  
**Quando** é adicionada a uma proposta válida  
**Então** deve ser adicionada com sucesso

## 2. shouldNotAddSameFigureConsecutively
**Dado** uma figura já adicionada na última posição  
**Quando** é tentada nova adição da mesma figura  
**Então** deve ser rejeitada por violar a regra de consecutividade

## 3. shouldAddSameFigureInNonConsecutivePositions
**Dado** uma figura A adicionada, seguida de outra figura B  
**Quando** a figura A é adicionada novamente  
**Então** a operação deve ser permitida

## 4. shouldNotAddInactiveFigure
**Dado** uma figura inativa  
**Quando** é tentada a sua adição a uma proposta  
**Então** a operação deve ser rejeitada

## 5. shouldNotAllowAddWhenProposalNotDraft
**Dado** uma proposta com estado diferente de DRAFT  
**Quando** é tentada a adição de uma figura  
**Então** a operação deve ser rejeitada