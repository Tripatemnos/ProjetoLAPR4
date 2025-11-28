package eapli.shodrone.user.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;

/**
 * Builder para a entidade User.
 */
public class UserBuilder implements DomainFactory<User> {

    private SystemUser systemUser;

    /**
     * Define o SystemUser associado ao User.
     *
     * @param systemUser o SystemUser a ser associado
     * @return a instância atual do UserBuilder
     */
    public UserBuilder withSystemUser(final SystemUser systemUser) {
        if (systemUser == null) {
            throw new IllegalArgumentException("SystemUser não pode ser nulo.");
        }
        this.systemUser = systemUser;
        return this;
    }

    /**
     * Constrói a instância de User.
     *
     * @return uma nova instância de User
     */
    @Override
    public User build() {
        if (this.systemUser == null) {
            throw new IllegalStateException("SystemUser deve ser definido antes de construir o User.");
        }
        User user = new User();
        user.setSystemUser(this.systemUser);
        return user;
    }
}