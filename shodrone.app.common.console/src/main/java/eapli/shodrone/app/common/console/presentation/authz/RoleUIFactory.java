package eapli.shodrone.app.common.console.presentation.authz;

import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.presentation.console.AbstractUI;

public interface RoleUIFactory {
    AbstractUI createUI(Role role);
}