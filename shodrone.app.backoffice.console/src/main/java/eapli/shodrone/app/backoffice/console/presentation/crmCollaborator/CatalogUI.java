package eapli.shodrone.app.backoffice.console.presentation.crmCollaborator;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.figures.application.*;
import eapli.shodrone.figures.dto.FigureDto;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;

public class CatalogUI extends AbstractUI {

    private final ObtainCatalogController obtainCatalogController;
    private final SearchFigureController searchFigureController;

    public CatalogUI() {
        FigureMapper mapper = new FigureMapper();
        FigureService service = new FigureService(PersistenceContext.repositories(), mapper);
        CategoryService categoryService = new CategoryService();

        this.obtainCatalogController = new ObtainCatalogController(service, categoryService);
        this.searchFigureController = new SearchFigureController(service);
    }

    @Override
    public boolean doShow() {
        boolean running = true;

        Iterable<FigureDto> figures = obtainCatalogController.obtainCatalog();
        DisplayFigureWidget.printFigures(figures);
        System.out.println();
        do {
            int option = promptForAction();
            switch (option) {
                case 1:
                    String keyword = Console.readLine("Search Term:> ");
                    Iterable<FigureDto> results = searchFigureController.searchFigure(keyword);
                    DisplayFigureWidget.printFigures(results);
                    System.out.println();
                    Console.readLine("Press Enter to continue...");
                case 0:
                    running = false;
                default:
                    break;
            }
        } while (running);
        return true;
    }



    public int promptForAction() {
        System.out.println("1. Search figure");
        System.out.println("0. Back");
        System.out.println();
        return Console.readInteger("> ");
    }

    public String headline() {
        return "Catálogo de Figuras";
    }

}
