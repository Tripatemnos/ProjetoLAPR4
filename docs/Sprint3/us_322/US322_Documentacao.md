# US322 – List Maintenance Types

## 1. Contexto

**Como** Drone Tech  
**Quero** listar todos os tipos de manutenção existentes no sistema  
**Para que** possa consultá-los e utilizar o tipo adequado ao registar manutenções em drones

---

## 2. Requisitos

A funcionalidade deve permitir:

- Listar todos os tipos de manutenção atualmente existentes no sistema
- Apresentar informação relevante de cada tipo de manutenção (ex: nome, descrição, status)
- Não permitir operações de edição ou remoção diretamente nesta vista
- Estar disponível apenas para utilizadores com o papel de **Drone Tech**
- Ser acessível através do backoffice

---

## 3. Análise

- Um tipo de manutenção é uma entidade do domínio associada à manutenção de drones
- Os dados apresentados são apenas para leitura
- O acesso à funcionalidade deve ser validado via RBAC (Role-Based Access Control)
- A listagem deve ser ordenada alfabeticamente pelo nome do tipo de manutenção

---

## 4. Desenho


### 4.1 Entidades Envolvidas

- `MaintenanceType`
    - `name: String`
    - `description: String`
    - `status: Enum { ACTIVE, INACTIVE }`

---

### 4.2 Diagrama de Sequência (a fazer)



---

### 4.3 Padrões Aplicados

- Domain-Driven Design (DDD)
- Repository Pattern
- Role-Based Access Control (RBAC)
- Service Layer

---

## 5. Segurança

- Apenas utilizadores com o papel "Drone Tech" têm acesso a esta funcionalidade
- A verificação de permissões deve ser feita antes de retornar qualquer dado

---

## 6. Testes


### Testes Unitários

- Deve retornar todos os tipos de manutenção existentes
- Deve garantir a ordenação por nome
- Deve impedir acesso por perfis não autorizados

---

### Testes de Integração

- Validar a ligação entre o repositório e a interface de apresentação
- Verificar consistência dos dados retornados com os persistidos

---

### Testes de Segurança

- Testar se apenas Drone Tech consegue aceder
- Tentar acesso com diferentes papéis para garantir isolamento de permissões

---

## 7. Integração e Demonstração

- US326: Esta listagem é usada para selecionar o tipo ao adicionar registos de manutenção
- US323: Permite visualizar os tipos existentes antes de editar

---

## 8. Definição de "Done"

- [ ] Funcionalidade implementada segundo o design definido
- [ ] Validações de segurança concluídas
- [ ] Testes unitários e de integração implementados
- [ ] Apenas utilizadores Drone Tech têm acesso
- [ ] Listagem corretamente ordenada por nome
- [ ] Documentação atualizada no repositório

---

## 9. Observações

- Nenhuma observação adicional no momento


**Referências:**

- Enunciado do Projeto Integrador (v3c)
- US321 – Add maintenance type
- US323 – Edit maintenance type
- US326 – Add maintenance record to drone

