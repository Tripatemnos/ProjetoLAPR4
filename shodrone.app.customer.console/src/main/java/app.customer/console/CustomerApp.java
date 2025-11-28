package app.customer.console;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.pubsub.EventDispatcher;
import eapli.shodrone.app.backoffice.console.presentation.MainMenu;
import eapli.shodrone.app.common.console.BaseApp;
import eapli.shodrone.app.common.console.presentation.authz.LoginUI;
import eapli.shodrone.infrastructure.authz.AuthenticationCredentialHandler;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.application.eventhandlers.NewUserRegisteredFromSignupWatchDog;
import eapli.shodrone.shodroneusermanagement.domain.events.NewUserRegisteredFromSignupEvent;
import eapli.shodrone.shodroneusermanagement.domain.events.SignupAcceptedEvent;
import eapli.shodrone.user.application.eventhandlers.SignupAcceptedWatchDog;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;

public final class CustomerApp extends BaseApp {

    private CustomerApp() {
        // avoid instantiation
    }

    public static void main(final String[] args) {
        new CustomerApp().run(args);
    }

    @Override
    protected void doMain(final String[] args) {

        try {
            configureAuthorization();
            final boolean authenticated = new LoginUI(new AuthenticationCredentialHandler()).show(); // 3º: login
            if (authenticated) {
                final var menu = new MainMenu();
                menu.mainLoop();
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }


    protected String appTitle() {
        return "Customer App - Shodrone";
    }

    @Override
    protected String appGoodbye() {
        return "Thank you for using Shodrone!";
    }

    //	@Override
    protected void configureAuthorization() {
        AuthzRegistry.configure(
                PersistenceContext.repositories().users(),
                new ShodronePasswordPolicy(),
                new PlainTextEncoder()
        );
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doSetupEventHandlers(final EventDispatcher dispatcher) {
        dispatcher.subscribe(new NewUserRegisteredFromSignupWatchDog(), NewUserRegisteredFromSignupEvent.class);
        dispatcher.subscribe(new SignupAcceptedWatchDog(), SignupAcceptedEvent.class);
    }
}

