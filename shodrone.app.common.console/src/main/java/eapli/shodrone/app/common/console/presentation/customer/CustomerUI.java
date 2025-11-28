package eapli.shodrone.app.common.console.presentation.customer;

import eapli.framework.presentation.console.AbstractUI;

public class CustomerUI extends AbstractUI {

    @Override
    protected boolean doShow() {
        System.out.println("Welcome, Customer!");
        // Implement specific functionality here
        return true;
    }

    @Override
    public String headline() {
        return "Customer Dashboard";
    }
}