package eapli.shodrone.figures.application;

import eapli.shodrone.figures.domain.Category;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class CategoryServiceController {

    private static final Logger LOGGER = LoggerFactory.getLogger(CategoryServiceController.class);
    private final CategoryService categoryService;

    public void createCategory(String categoryName) {
        try {
            categoryService.createCategory(categoryName);
            LOGGER.info("Category '{}' created successfully", categoryName);
        } catch (IllegalArgumentException e) {
            LOGGER.error("Error creating category: {}", e.getMessage());
            throw e;
        }
    }

    public void activateCategory(String categoryName) {
        try {
            categoryService.activateCategory(categoryName);
            LOGGER.info("Category '{}' activated successfully", categoryName);
        } catch (IllegalArgumentException e) {
            LOGGER.error("Error activating category: {}", e.getMessage());
            throw e;
        }
    }

    public void deactivateCategory(String categoryName) {
        try {
            categoryService.deactivateCategory(categoryName);
            LOGGER.info("Category '{}' deactivated successfully", categoryName);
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
