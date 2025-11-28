package eapli.shodrone.figures.application;

import eapli.shodrone.figures.dto.FigureDto;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
@AllArgsConstructor
@Controller
public class SearchFigureController {
    private static final Logger LOGGER = LoggerFactory.getLogger(SearchFigureController.class);
    private final FigureService service;

    public Iterable<FigureDto> searchFigure(String searchTerm){
        try {
            return service.searchFigure(searchTerm);
        } catch (Throwable e) {
            LOGGER.error("Something went wrong searching for figure!", e);
            LOGGER.warn("Proceeding with no results!");
            return new ArrayList<>();
        }
    }
}
