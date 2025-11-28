package app.customer.authz;

    /**
     * Armazena temporariamente as credenciais do utilizador autenticado.
     *
     * NOTA: Não é seguro para produção, apenas para simulação/ambiente de testes.
     */
    public final class Credential {
        private static volatile String username;
        private static volatile String password;

        private Credential() {
            // Impede instâncias
        }

        public static String getUsername() {
            return username;
        }

        public static String getPassword() {
            return password;
        }

        /**
         * Handler para guardar credenciais em memória.
         */
        public static final CredentialHandler STORE_CREDENTIALS = (u, p, r) -> {
            username = u;
            password = p;
            return true;
        };
    }