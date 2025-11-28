# Testes de Aceitação – US318 – Configuração de Template de Proposta

---

## 🧪 Teste 1: Registo de template válido com plugin registado

**Pré-condições:**
- Utilizador autenticado com o papel `CRM_MANAGER`.
- Plugin com `pluginId="validador-v1"` previamente registado e ativo.

**Passos:**
1. Aceder à interface de configuração de templates.
2. Inserir:
   - Nome: `"Template Padrão"`
   - Conteúdo DSL válido.
   - DSL Version: `"1.0.0"`
   - Plugin ID: `"validador-v1"`
3. Submeter.

**Resultado Esperado:**
- Template validado com sucesso pelo plugin.
- Template armazenado no sistema.
- Confirmação visual apresentada ao utilizador.

---

## 🧪 Teste 2: Falha ao utilizar plugin inexistente

**Pré-condições:**
- Plugin `"validador-inexistente"` não registado.

**Passos:**
1. Inserir dados válidos no template.
2. Definir Plugin ID como `"validador-inexistente"`.
3. Submeter.

**Resultado Esperado:**
- O sistema rejeita o registo.
- Mensagem de erro: `"Plugin não encontrado ou inativo."`

---

## 🧪 Teste 3: Falha de validação de template por plugin

**Pré-condições:**
- Plugin `"validador-v1"` registado e ativo.

**Passos:**
1. Inserir conteúdo DSL malformado.
2. Submeter.

**Resultado Esperado:**
- O plugin retorna erro de validação.
- Template não é armazenado.
- Mensagens de erro exibidas.

---

## 🧪 Teste 4: Apenas CRM Manager pode aceder

**Pré-condições:**
- Utilizador com papel diferente de `CRM_MANAGER`.

**Passos:**
1. Aceder à UI de configuração de template.

**Resultado Esperado:**
- Acesso negado.
- Mensagem de erro: `"Permissão insuficiente para configurar templates."`

---

## 🧪 Teste 5: Validação de placeholders do template

**Pré-condições:**
- Plugin ativo.

**Passos:**
1. Inserir conteúdo com placeholder inválido.
2. Submeter.

**Resultado Esperado:**
- Plugin identifica erro no placeholder.
- Template é rejeitado com mensagem de erro.