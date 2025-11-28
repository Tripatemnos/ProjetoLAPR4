# US323 – Edit Maintenance Type

## 1. Contexto

**Como** Drone Tech  
**Quero** editar um tipo de manutenção existente no sistema  
**Para que** possa corrigir ou atualizar a descrição de um tipo de manutenção que ainda não foi utilizado

---

## 2. Requisitos

A funcionalidade deve permitir:

- Editar o nome e descrição de um tipo de manutenção existente
- Apenas tipos de manutenção **sem registos associados** podem ser editados
- A edição deve ser feita por utilizadores com o papel **Drone Tech**
- A alteração do nome não deve permitir duplicação de nomes existentes
- O sistema deve apresentar uma mensagem de erro clara se a edição não for permitida

---

## 3. Análise

- Um tipo de manutenção que já tenha sido utilizado (i.e., tem registos de manutenção associados) **não pode ser editado**
- O campo `name` deve ser único (não case-sensitive)
- O `status` do tipo de manutenção não é editável nesta funcionalidade
- A funcionalidade deve aplicar as validações de integridade de dados
- A operação requer verificação de permissões via RBAC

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
- A verificação de permissões deve ser feita antes de permitir qualquer alteração

---

## 6. Testes

### Testes Unitários

- Editar tipo de manutenção com dados válidos e sem registos associados
- Impedir edição de tipo de manutenção com registos existentes
- Impedir duplicação de nomes (case insensitive)
- Validar mensagens de erro ao tentar editar tipos não permitidos

---

### Testes de Integração

- Verificar persistência correta da alteração no repositório
- Validar que a interface apresenta o formulário com os dados atuais e aplica corretamente as alterações

---

### Testes de Segurança

- Garantir que apenas utilizadores Drone Tech conseguem editar
- Tentar editar com utilizadores não autorizados (ex: CRM Collaborator)

---

## 7. Integração e Demonstração

- US322: Permite visualizar os tipos existentes antes de editar
- US326: Apenas tipos válidos devem estar disponíveis para associação após edição

---

## 8. Definição de "Done"

- [ ] Funcionalidade implementada segundo o design definido
- [ ] Validações de integridade e negócio concluídas
- [ ] Testes unitários e de integração realizados com sucesso
- [ ] Apenas utilizadores Drone Tech têm acesso
- [ ] Nome único validado e persistência confirmada
- [ ] Documentação atualizada no repositório

---

## 9. Observações

- A edição não deve permitir alteração do status nem remover o tipo de manutenção
- Deve ser assegurado que alterações não quebram integridade com futuras dependências

**Referências:**

- Enunciado do Projeto Integrador (v3c)
- US322 – List maintenance types
- US321 – Add maintenance type
- US326 – Add maintenance record to drone
