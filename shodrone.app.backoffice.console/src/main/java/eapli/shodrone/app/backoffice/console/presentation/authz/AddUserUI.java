package eapli.shodrone.app.backoffice.console.presentation.authz;

import eapli.framework.actions.Actions;
import eapli.framework.actions.menu.Menu;
import eapli.framework.actions.menu.MenuItem;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;
import eapli.shodrone.shodroneusermanagement.domain.PhoneNumber;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.usermanagement.application.AddUserController;

import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;

public class AddUserUI extends AbstractUI {

    private static final String EMAIL_DOMAIN = "@shodrone.com";
    private final AddUserController theController;

    public AddUserUI() {
        this.theController = new AddUserController();
    }

    @Override
    protected boolean doShow() {
        try {
            final ShodroneUser shodroneUser = collectShodroneUserData();
            this.theController.addShodroneUser(shodroneUser);
            System.out.println("User successfully added!");
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            System.out.println("That username is already in use.");
        }
        return false;
    }

    private ShodroneUser collectShodroneUserData() {
        final String username = readInput("Username");
        final String password = readInput("Password");
        final String firstName = readInput("First Name");
        final String lastName = readInput("Last Name");
        final String email = ensureEmailDomain(readInput("E-Mail"));
        final PhoneNumber phoneNumber = new PhoneNumber(readInput("Phone Number"));

        final Set<Role> roles = selectRoles();

        return new ShodroneUser(
                theController.addUser(username, password, firstName, lastName, email, roles),
                phoneNumber
        );
    }

    private String readInput(String prompt) {
        String input;
        do {
            input = Console.readLine(prompt);
        } while (input == null || input.isBlank());
        return input;
    }

    private String ensureEmailDomain(String email) {
        if (!email.endsWith(EMAIL_DOMAIN)) {
            return email.split("@")[0] + EMAIL_DOMAIN;
        }
        return email;
    }

    private Set<Role> selectRoles() {
        final Set<Role> roles = new HashSet<>();
        while (!showRoles(roles)) {
            System.out.println("Please select at least one role.");
        }
        return roles;
    }

    private boolean showRoles(final Set<Role> roles) {
        final Menu rolesMenu = buildRolesMenu(roles);
        final MenuRenderer renderer = new VerticalMenuRenderer(rolesMenu, MenuItemRenderer.DEFAULT);
        return renderer.render();
    }

    private Menu buildRolesMenu(final Set<Role> roles) {
        final Menu rolesMenu = new Menu();
        int counter = 0;
        rolesMenu.addItem(MenuItem.of(counter++, "No Role", Actions.SUCCESS));
        for (final Role role : theController.getRoleTypes()) {
            rolesMenu.addItem(MenuItem.of(counter++, role.toString(), () -> roles.add(role)));
        }
        return rolesMenu;
    }

    @Override
    public String headline() {
        return "Add Shodrone User";
    }
}