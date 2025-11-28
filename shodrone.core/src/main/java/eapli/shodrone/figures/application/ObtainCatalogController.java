package eapli.shodrone.figures.application;

import eapli.shodrone.figures.domain.Category;
import eapli.shodrone.figures.dto.FigureDto;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;

@Controller
@AllArgsConstructor
public class ObtainCatalogController {
    private static final Logger LOGGER = LoggerFactory.getLogger(ObtainCatalogController.class);
    private final FigureService service;
    private final CategoryService categoryService;


    public Iterable<FigureDto> obtainCatalog() {
        try {
            return service.obtainCatalog();
        } catch (Throwable e) {
            LOGGER.error("Something went wrong displaying catalog!", e);
            LOGGER.warn("Proceeding with no results!");
            return new ArrayList<>();
        }
    }

    public Iterable<FigureDto> searchFigure(String searchTerm){
        try {
            return service.searchFigure(searchTerm);
        } catch (Throwable e) {
            LOGGER.error("Something went wrong searching for figure!", e);
            LOGGER.warn("Proceeding with no results!");
            return new ArrayList<>();
        }
    }

    public void createCategory(String categoryName) {
        try {
            categoryService.createCategory(categoryName);
        } catch (IllegalArgumentException e) {
            LOGGER.error("Error creating category: {}", e.getMessage());
            throw e;
        }
    }

    public void activateCategory(String categoryName) {
        try {
            categoryService.activateCategory(categoryName);
        } catch (IllegalArgumentException e) {
            LOGGER.error("Error activating category: {}", e.getMessage());
            throw e;
        }
    }

    public void deactivateCategory(String categoryName) {
        try {
            categoryService.deactivateCategory(categoryName);
        } catch (IllegalArgumentException e) {
            LOGGER.error("Error deactivating category: {}", e.getMessage());
            throw e;
        }
    }

    public List<Category> listAllCategories() {
        return categoryService.listAll();
    }

    public List<Category> listActiveCategories() {
        return categoryService.listActive();
    }


}
