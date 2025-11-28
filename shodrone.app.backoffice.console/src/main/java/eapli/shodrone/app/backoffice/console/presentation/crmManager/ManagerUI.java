package eapli.shodrone.app.backoffice.console.presentation.crmManager;

import eapli.framework.presentation.console.AbstractUI;

public class ManagerUI extends AbstractUI {

    @Override
    protected boolean doShow() {
        System.out.println("Welcome, CRM Manager!");
        // Implement specific functionality here
        return true;
    }

    @Override
    public String headline() {
        return "CRM Manager Dashboard";
    }
}