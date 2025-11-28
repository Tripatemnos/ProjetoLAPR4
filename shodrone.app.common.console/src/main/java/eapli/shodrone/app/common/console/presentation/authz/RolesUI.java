package eapli.shodrone.app.common.console.presentation.authz;

import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.presentation.console.AbstractUI;

public class RolesUI {
    public static AbstractUI createUI(Role role) {
        return RoleUIFactoryProvider.getFactory().createUI(role);
    }
}