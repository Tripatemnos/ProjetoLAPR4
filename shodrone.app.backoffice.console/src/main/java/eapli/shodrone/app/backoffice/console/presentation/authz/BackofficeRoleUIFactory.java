package eapli.shodrone.app.backoffice.console.presentation.authz;

import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.app.backoffice.console.presentation.admin.AdminUI;
import eapli.shodrone.app.backoffice.console.presentation.crmManager.ManagerUI;
import eapli.shodrone.app.common.console.presentation.authz.RoleUIFactory;

public class BackofficeRoleUIFactory implements RoleUIFactory {
    @Override
    public AbstractUI createUI(Role role) {
        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }

        switch (role.toString()) {
            case "ADMIN":
                return new AdminUI();
            case "MANAGER":
                return new ManagerUI();
            default:
                throw new IllegalArgumentException("No UI found for role: " + role);
        }
    }
}