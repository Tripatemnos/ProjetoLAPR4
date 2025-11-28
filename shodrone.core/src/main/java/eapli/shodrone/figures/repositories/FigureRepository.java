package eapli.shodrone.figures.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.figures.domain.Category;
import eapli.shodrone.figures.domain.Figure;
import eapli.shodrone.figures.domain.FigureID;

import java.util.List;
import java.util.Optional;

public interface FigureRepository extends DomainRepository<FigureID, Figure> {

    // Existing figure-related methods
    Iterable<Figure> findAllActiveNotDecommissioned();


    Iterable<Figure> findBySearchTerm(String searchTerm);

    // Category

    Optional<Category> findCategoryByNameIgnoreCase(String name);

    boolean existsCategoryByNameIgnoreCase(String name);

    List<Category> findAllCategories();

    List<Category> findAllCategoriesByStatusIgnoreCase(String status);

    Category saveCategory(Category category);

    void deleteCategory(Category category);

}
