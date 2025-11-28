package eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM;

import eapli.framework.actions.Action;
import eapli.shodrone.app.backoffice.console.presentation.authz.AddUserUI;

public class AddCustomerAction implements Action {

    @Override
    public boolean execute() {
        return new AddCustomerUI().show();
    }
}
