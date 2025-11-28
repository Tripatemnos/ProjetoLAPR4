package eapli.shodrone.app.backoffice.console.presentation.crmCollaborator;

import eapli.shodrone.figures.dto.FigureDto;

public class DisplayFigureWidget {

    public static void printFigures(Iterable<FigureDto> figures) {
        int index = 1;
        System.out.printf("%-7s %-5s %-10s %-15s %-20s %-50s %-100s%n", "Index", "ID", "Version", "Version (DSL)", "Category", "Keywords", "Description");
        for (FigureDto figure : figures) {
            System.out.printf("%-7s %-5s %-10s %-15s %-20s %-50s %-100s%n", index + ".",
                    figure.getName(),
                    figure.getVersion(),
                    figure.getDslVersion(),
                    figure.getCategory(),
                    figure.getKeywords().isEmpty() ? "N/A" : figure.getKeywords().stream().reduce("", (a, b) -> a + " " + "[" + b + "]"),
                    figure.getDescription());
            index++;
        }
    }
}
