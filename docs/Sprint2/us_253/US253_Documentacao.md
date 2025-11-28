# US253 – Configuration of a drone's language

---

## 1. Contexto

**Como** Drone Tech,  
**Quero** configurar no sistema a linguagem de programação utilizada por um determinado modelo de drone,  
**Para que** o sistema possa gerar corretamente o código de voo para drones desse modelo.

---

## 2. Requisitos

A funcionalidade deve permitir:

- Associar uma linguagem de programação a um modelo de drone.
- Permitir a reutilização da mesma linguagem em múltiplos modelos.
- Garantir que a linguagem configurada está previamente registada no sistema (ver US345).
- Validar que o modelo de drone existe antes da associação.
- Apenas utilizadores com o papel de **Drone Tech** podem executar esta operação.

### Dependências / Referências

- **US240**: Criação de modelos de drone.
- **US344**: Geração de código de drones.
- **US345**: Registo de plugins para linguagens de drones.
- **Secção 3.1.3** e **4.2 – US253** do enunciado do projeto.

---

## 3. Análise

- Cada modelo de drone no sistema precisa de ter uma linguagem de programação associada.
- Esta associação permite que o sistema use o plugin correto ao gerar o código de voo.
- O plugin de linguagem de programação é registado previamente no sistema (US345).
- A linguagem pode ser partilhada por diferentes modelos.
- O modelo de drone deve existir no sistema antes da configuração da linguagem.
- A operação é sensível a permissões e deve ser restrita a utilizadores com o perfil adequado.

---

## 4. Desenho

### 4.1 Entidades Envolvidas

- **DroneModel**
    - `modelId` (String, único)
    - `name` (String)
    - `language` (DroneLanguage) ← associação
- **DroneLanguage**
    - `languageId` (String, único)
    - `name` (String)
    - `pluginPath` (String)

---

### 4.2 Diagrama de Sequência

(por fazer)

---

### 4.3 Padrões Aplicados

- **Domain-Driven Design**
- **Service Layer**
- **Repository Pattern**
- **Plugin Architecture**
- **Role-based Access Control**

---

## 5. Implementação

- Criar endpoint restrito a utilizadores com o papel de **Drone Tech**.
- Validar se o modelo de drone existe no sistema.
- Validar se a linguagem especificada está registada (plugin existente).
- Associar a linguagem ao modelo de drone.
- Persistir essa associação no repositório.
- A operação deve ser segura e idempotente.

---

## 6. Testes

### Testes Unitários

- Associar linguagem a modelo válido com sucesso.
- Rejeitar associação se o modelo de drone não existir.
- Rejeitar associação se a linguagem não estiver registada.
- Verificar que a associação é corretamente refletida no modelo.

### Testes de Integração

- Confirmar persistência da associação no repositório.
- Verificar que a linguagem é usada na geração de código (US344).
- Confirmar reutilização da mesma linguagem entre diferentes modelos.

### Testes de Segurança

- Apenas utilizadores com o papel **Drone Tech** podem configurar a linguagem.
- Verificar que utilizadores não autorizados são bloqueados.

---

## 7. Integração e Demonstração

Esta funcionalidade afeta diretamente:

- **US344**: O sistema utiliza a linguagem configurada para gerar o código do drone.
- **US345**: A linguagem a ser associada deve já ter o plugin registado.
- **US240**: Após a criação do modelo de drone, pode ser feita a associação da linguagem.

---

## 8. Definição de "Done"

- [ ] A linguagem é associada corretamente a um modelo de drone.
- [ ] Apenas utilizadores com o papel **Drone Tech** podem executar a operação.
- [ ] O modelo e a linguagem são validados antes da associação.
- [ ] Associação é persistida com sucesso.
- [ ] Geração de código utiliza corretamente a linguagem associada.
- [ ] Testes unitários e de integração realizados com sucesso.
- [ ] Documentação e diagramas atualizados.

---

## 9. Observações

- A operação deve ser reversível, ou seja, deve ser possível atualizar a linguagem associada a um modelo (se necessário).
- A linguagem é um conceito reutilizável — não deve ser duplicada para cada modelo.
- A associação deve ser refletida automaticamente na geração de código (ex. simulações ou testes).
- O sistema deve tratar a linguagem como um **plugin** externo, permitindo evolução futura.

---

## Diagrama de Caso de Uso

(por fazer)
