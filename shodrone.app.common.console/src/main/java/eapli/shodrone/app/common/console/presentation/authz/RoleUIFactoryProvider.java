package eapli.shodrone.app.common.console.presentation.authz;

public class RoleUIFactoryProvider {
    private static RoleUIFactory factory;

    public static void registerFactory(RoleUIFactory roleUIFactory) {
        factory = roleUIFactory;
    }

    public static RoleUIFactory getFactory() {
        if (factory == null) {
            throw new IllegalStateException("RoleUIFactory not registered");
        }
        return factory;
    }
}