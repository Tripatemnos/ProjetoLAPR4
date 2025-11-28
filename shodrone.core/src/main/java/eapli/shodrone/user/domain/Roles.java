package eapli.shodrone.user.domain;

import eapli.framework.infrastructure.authz.domain.model.Role;

import java.util.List;

public final class Roles {

    public static final Role ADMIN = Role.valueOf("ADMIN");
    public static final Role POWER_USER = Role.valueOf("POWER_USER");
    public static final Role MANAGER_CRM = Role.valueOf("CRM_MANAGER");
    public static final Role CRM_COLLABORATOR = Role.valueOf("CRM_COLLABORATOR");
    public static final Role DESIGNER_SHOW = Role.valueOf("SHOW_DESIGNER");
    public static final Role DRONE_TECH = Role.valueOf("DRONE_TECH");
    public static final Role CUSTOMER_REPRESENTATIVE = Role.valueOf("CUSTOMER_REPRESENTATIVE");
//  public static final Role USER = Role.valueOf("USER");

    private Roles() {
        // utility class
    }

    public static Role[] nonUserValues() {
        return new Role[]{
                POWER_USER, ADMIN, CRM_COLLABORATOR,
                DRONE_TECH, CUSTOMER_REPRESENTATIVE
        };
    }
}