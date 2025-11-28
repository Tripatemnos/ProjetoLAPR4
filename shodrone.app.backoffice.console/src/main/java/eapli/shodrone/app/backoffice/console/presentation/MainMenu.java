package eapli.shodrone.app.backoffice.console.presentation;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.app.backoffice.console.presentation.CollaboratorCRM.ColaboratorUI;
import eapli.shodrone.app.backoffice.console.presentation.admin.AdminUI;
import eapli.shodrone.app.backoffice.console.presentation.crmCollaborator.CollaboratorUI;
import eapli.shodrone.app.backoffice.console.presentation.crmManager.ManagerUI;
import eapli.shodrone.app.backoffice.console.presentation.droneTech.DroneTechUI;
import eapli.shodrone.app.backoffice.console.presentation.showDesigner.ShowDesignerUI;
import eapli.shodrone.figures.application.CategoryService;
import eapli.shodrone.figures.application.CategoryServiceController;
import eapli.shodrone.user.domain.Roles;

public class MainMenu extends AbstractUI {

	private final AuthorizationService authz = AuthzRegistry.authorizationService();

	@Override
	protected boolean doShow() {
		return showRoleSpecificUI();
	}

	private boolean showRoleSpecificUI() {
		if (authz.isAuthenticatedUserAuthorizedTo(Roles.ADMIN)) {
			return new AdminUI().show();
		} else if (authz.isAuthenticatedUserAuthorizedTo(Roles.CRM_COLLABORATOR)) {
			return new ColaboratorUI().show();
		} else if (authz.isAuthenticatedUserAuthorizedTo(Roles.MANAGER_CRM)) {
			return new ManagerUI().show();
		} else if (authz.isAuthenticatedUserAuthorizedTo(Roles.DRONE_TECH)) {
			return new DroneTechUI().show();
		} else if (authz.isAuthenticatedUserAuthorizedTo(Roles.DESIGNER_SHOW)) {
			var categoryService = new CategoryService();
			var controller = new CategoryServiceController(categoryService);
			new ShowDesignerUI(controller).runMenu();
			return true;
		} else {
			System.out.println("❌ Sem permissões para acessar o sistema.");
			return false;
		}
	}

	@Override
	public String headline() {
		return authz.session().map(s -> "Backoffice [ @" + s.authenticatedUser().identity() + " ]")
				.orElse("Backoffice [ ==Anonymous== ]");
	}
}