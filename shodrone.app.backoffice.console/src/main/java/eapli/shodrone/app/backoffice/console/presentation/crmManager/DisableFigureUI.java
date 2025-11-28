package eapli.shodrone.app.backoffice.console.presentation.crmManager;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.app.backoffice.console.presentation.crmCollaborator.DisplayFigureWidget;
import eapli.shodrone.figures.application.*;
import eapli.shodrone.figures.dto.FigureDto;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;

public class DisableFigureUI extends AbstractUI {
    private final DecommissionFigureController decommissionFigureController;
    private final ObtainCatalogController obtainCatalogController;


    public DisableFigureUI() {
        obtainCatalogController = new ObtainCatalogController(new FigureService(PersistenceContext.repositories(), new FigureMapper()), new CategoryService());
        decommissionFigureController = new DecommissionFigureController(new FigureService(PersistenceContext.repositories(), new FigureMapper()));
    }

    @Override
    public boolean doShow() {
        List<FigureDto> figures = new ArrayList<>();
        for (FigureDto figureDto : obtainCatalogController.obtainCatalog()) {
            figures.add(figureDto);
        }
        DisplayFigureWidget.printFigures(figures);
        System.out.println();
        Long option = Console.readLong("Select a figure by its ID (0 or lower to exit): ");
        if (option <= 0) {
            return false;
        }
        boolean result = decommissionFigureController.decommission(figures.get(option.intValue() - 1));
        if (result) {
            Console.readLine("Figure successfully disabled!");
            return true;
        }
        Console.readLine("Figure could not be disabled!");
        return true;
    }

    @Override
    public String headline() {
        return "Disable Figure";
    }
}
