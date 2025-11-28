package eapli.shodrone.app.common.console.presentation.poweruser;

import eapli.framework.presentation.console.AbstractUI;

public class PowerUserUI extends AbstractUI {

    @Override
    protected boolean doShow() {
        System.out.println("Welcome, Power User!");
        // Implement specific functionality here
        return true;
    }

    @Override
    public String headline() {
        return "Power User Dashboard";
    }
}