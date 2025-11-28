package eapli.shodrone.deamon.booking;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.shodrone.customerbooking.application.CustomerAppController;
import eapli.shodrone.customerbooking.csvprotocol.server.CustomerAppProtocolMessageParser;
import eapli.shodrone.deamon.booking.presentation.CustomerAppServer;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;
import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;

/**
 * eCafeteria Booking daemon. Check the Kiosk application for a demo client of
 * this server application.
 *
 * @author Paulo Gandra Sousa 01/06/2020
 */
// TODO use ECafeteriaBaseApplication class
@SuppressWarnings("squid:S106")
public final class ShodroneBookingDaemon {

    // TODO read port number from property file
    private static final int BOOKING_PORT = 8000;

    private static final Logger LOGGER = LogManager.getLogger(ShodroneBookingDaemon.class);

    /**
     * Avoid instantiation of this class.
     */
    private ShodroneBookingDaemon() {
    }

    public static void main(final String[] args) {
        LOGGER.info("Configuring the daemon");

        AuthzRegistry.configure(PersistenceContext.repositories().users(), new ShodronePasswordPolicy(),
                new PlainTextEncoder());
        ;
        LOGGER.info("Starting the server socket on port {}", BOOKING_PORT);
        final var server = new CustomerAppServer(buildServerDependencies());
        server.start(BOOKING_PORT, true);

        LOGGER.info("Exiting the daemon");
        System.exit(0);
    }

    private static CustomerAppProtocolMessageParser buildServerDependencies() {
        return new CustomerAppProtocolMessageParser(new CustomerAppController(),
                AuthzRegistry.authenticationService());
    }
}
