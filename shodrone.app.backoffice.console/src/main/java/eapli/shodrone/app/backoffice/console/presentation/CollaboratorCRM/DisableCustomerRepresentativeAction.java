package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.actions.Action;

public class DisableCustomerRepresentativeAction implements Action {
    @Override
    public boolean execute() {
        return new DisableCustomerRepresentativeUI().show();
    }
}