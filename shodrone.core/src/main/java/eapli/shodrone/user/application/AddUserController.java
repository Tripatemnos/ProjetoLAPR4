package eapli.shodrone.user.application;

import java.util.Calendar;
import java.util.Set;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.time.util.CurrentTimeCalendars;
import eapli.shodrone.shodroneusermanagement.domain.PhoneNumber;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.user.domain.Roles;

@UseCaseController
public class AddUserController {

    private final AuthorizationService authz;
    private final UserManagementService userSvc;
    private final ShodroneUserRepository shodroneUserRepo;

    public AddUserController(final ShodroneUserRepository shodroneUserRepo) {
        this.authz = AuthzRegistry.authorizationService();
        this.userSvc = AuthzRegistry.userService();
        this.shodroneUserRepo = shodroneUserRepo;
    }

    public Role[] getRoleTypes() {
        return Roles.nonUserValues();
    }

    public ShodroneUser addShodroneUser(final String username, final String password, final String firstName,
                                        final String lastName, final String email, final Set<Role> roles,
                                        final PhoneNumber phoneNumber, final Calendar createdOn) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.POWER_USER, Roles.ADMIN);

        final SystemUser systemUser = userSvc.registerNewUser(username, password, firstName, lastName, email, roles, createdOn);
        final ShodroneUser shodroneUser = new ShodroneUser(systemUser, phoneNumber);

        return shodroneUserRepo.save(shodroneUser);
    }

    public ShodroneUser addShodroneUser(final String username, final String password, final String firstName,
                                        final String lastName, final String email, final Set<Role> roles,
                                        final PhoneNumber phoneNumber) {
        return addShodroneUser(username, password, firstName, lastName, email, roles, phoneNumber, CurrentTimeCalendars.now());
    }
}