package eapli.shodrone.app.backoffice.console.presentation.utente;

import eapli.shodrone.shodroneusermanagement.domain.SignupRequest;
import eapli.framework.visitor.Visitor;

@SuppressWarnings("squid:S106")
class SignupRequestPrinter implements Visitor<SignupRequest> {

    @Override
    public void visit(final SignupRequest visitee) {
        System.out.printf("%-10s%-20s%-10s%n", visitee.identity(), visitee.name(),
                visitee.phoneNumber());
    }
}