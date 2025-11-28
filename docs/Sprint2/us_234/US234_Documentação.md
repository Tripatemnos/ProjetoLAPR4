# US234 – Desativar Figura do Catálogo (Decommission Figure)

## 1. Contexto

**Como** CRM Manager,  
**Quero** desativar uma figura do catálogo,  
**Para que** ela deixe de ser usada em novos espetáculos ou propostas.

Esta funcionalidade permite ao CRM Manager desativar uma figura existente, impedindo o seu uso em novas propostas. A figura continua a existir no sistema por motivos de histórico e rastreabilidade.

### 1.1 Lista de Tarefas

- **Análise:** Entender implicações do estado da figura.
- **Design:** Criar serviço de alteração de estado da figura.
- **Validação:** Garantir que apenas figuras ativas podem ser desativadas.
- **Segurança:** Garantir que apenas CRM Managers podem realizar esta operação.

---

## 2. Requisitos

A funcionalidade deve permitir:

- Desativar uma figura pública ou exclusiva existente.
- Alterar o estado da figura de `ACTIVE` para `INACTIVE`.
- Impedir utilização futura em propostas (por exemplo, via US312).
- Manter todos os dados da figura intocados (não eliminar nem editar).

### Dependências / Referências

- **US231/US232**: As figuras desativadas não aparecem nas listagens/pesquisas.
- **US312**: Apenas figuras ativas podem ser adicionadas a uma proposta.
- **Secção 3.1.3** do enunciado do projeto.

---

## 3. Análise

- Uma figura com `status = INACTIVE` deve ser tratada como “indisponível”.
- O utilizador deve poder ver quais figuras estão ativas e quais não.
- A operação é reversível? (Não especificado no enunciado, assumir que não.)

---

## 4. Desenho

### 4.1 Entidades Envolvidas

- `Figure` (estado `status`)
- Enum `FigureStatus { ACTIVE, INACTIVE }`

---

### 4.2 Diagrama de Sequência

![Diagrama de Sequência](US234_SequenceDiagram_EN.puml)

---

### 4.3 Padrões Aplicados

- **Domain-Driven Design**
- **Service Layer**
- **Enum Pattern**
- **Role-based Access Control**

---

## 5. Implementação

### Repositório
```java
Optional<Figure> findByCode(String code);
void save(Figure figure);
```

### Serviço
```java
public class DecommissionFigureService {
    private final FigureRepository repo;

    public void deactivateFigure(String code) {
        Figure fig = repo.findByCode(code)
                         .orElseThrow(() -> new FigureNotFoundException(code));

        if (fig.status() == FigureStatus.INACTIVE)
            throw new IllegalStateException("Figure already inactive");

        fig.deactivate(); // método na entidade que muda o estado
        repo.save(fig);
    }
}
```

---

## 6. Testes

### Unitários
- Figura com estado ACTIVE → passa a INACTIVE
- Tentativa de desativar figura já INACTIVE → exceção

### Integração
- Persistência do novo estado
- Verificação de exclusão em listagens (US231/232)

### Segurança
- Só CRM Managers podem desativar figuras

---

## 7. Integração e Demonstração

Esta funcionalidade afeta:

- **US231/US232** (não listam figuras inativas)
- **US312** (não permite usar figuras inativas)

---

## 8. Definição de "Done"

- [ ] Serviço implementado com validação de estado
- [ ] Atualização de estado de figura para INACTIVE
- [ ] Testes unitários e integração realizados
- [ ] Restrição de acesso a CRM Manager
- [ ] Documentação atualizada

---

## 9. Observações

- Esta operação é considerada administrativa. A reversão (reativação) poderá ser discutida numa futura US.
- Uma figura INACTIVE pode continuar a aparecer em históricos de propostas/show executados.

**Referências:**
- Enunciado do Projeto Integrador (v2a)
- US231, US232, US312
