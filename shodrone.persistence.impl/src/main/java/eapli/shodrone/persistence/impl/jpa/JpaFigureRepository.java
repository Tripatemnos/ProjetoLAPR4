package eapli.shodrone.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.figures.domain.Category;
import eapli.shodrone.figures.domain.Figure;
import eapli.shodrone.figures.domain.FigureID;
import eapli.shodrone.figures.repositories.FigureRepository;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.text.Normalizer;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

public class JpaFigureRepository extends JpaAutoTxRepository<Figure, FigureID, FigureID> implements FigureRepository {
    public JpaFigureRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    public JpaFigureRepository(final String puname) {
        super(puname, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public Iterable<Figure> findAllActiveNotDecommissioned() {
        TypedQuery<Figure> query = this.createQuery(
                "SELECT f FROM Figure f WHERE NOT f.decommissioned.decommissioned AND f.category.status = eapli.shodrone.figures.domain.CategoryStatus.ACTIVE", Figure.class);
        return query.getResultList();
    }

    @Override
    public Iterable<Figure> findBySearchTerm(String searchTerm) {
        String normalizedSearchTerm = normalize(searchTerm);

        TypedQuery<Figure> query = this.createQuery(
                "SELECT DISTINCT f FROM Figure f " +
                        "JOIN f.keyWords.keywords kw " +
                        "WHERE (LOWER(kw) LIKE :term " +
                        "   OR LOWER(f.category.name) LIKE :term) " +
                        "AND NOT f.decommissioned.decommissioned " +
                        "AND f.category.status = eapli.shodrone.figures.domain.CategoryStatus.ACTIVE",
                Figure.class
        );
        query.setParameter("term", "%" + searchTerm.toLowerCase() + "%");

        return StreamSupport.stream(query.getResultList().spliterator(), false)
                .filter(f -> matchesAccentInsensitive(f, normalizedSearchTerm))
                .toList();
    }

    private boolean matchesAccentInsensitive(Figure figure, String normalizedSearchTerm) {
        for (String kw : figure.getKeyWords().asString()) {
            if (normalize(kw).contains(normalizedSearchTerm)) {
                return true;
            }
        }
        return normalize(figure.getCategory().getName()).contains(normalizedSearchTerm);
    }

    private String normalize(String input) {
        return Normalizer.normalize(input, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .toLowerCase();
    }

    // Métodos de Category

    @Override
    public Optional<Category> findCategoryByNameIgnoreCase(String name) {
        TypedQuery<Category> query = this.createQuery(
                "SELECT c FROM Category c WHERE LOWER(c.name) = :name", Category.class);
        query.setParameter("name", name.toLowerCase());
        List<Category> result = query.getResultList();
        if (result.isEmpty()) return Optional.empty();
        return Optional.of(result.get(0));
    }

    @Override
    public boolean existsCategoryByNameIgnoreCase(String name) {
        TypedQuery<Long> query = this.createQuery(
                "SELECT COUNT(c) FROM Category c WHERE LOWER(c.name) = :name", Long.class);
        query.setParameter("name", name.toLowerCase());
        return query.getSingleResult() > 0;
    }

    @Override
    public List<Category> findAllCategories() {
        TypedQuery<Category> query = this.createQuery(
                "SELECT c FROM Category c", Category.class);
        return query.getResultList();
    }

    @Override
    public List<Category> findAllCategoriesByStatusIgnoreCase(String status) {
        TypedQuery<Category> query = this.createQuery(
                "SELECT c FROM Category c WHERE LOWER(c.status) = :status", Category.class);
        query.setParameter("status", status.toLowerCase());
        return query.getResultList();
    }

    @Override
    public Category saveCategory(Category category) {
        return this.entityManager().merge(category);
    }

    @Override
    public void deleteCategory(Category category) {
        Category managed = this.entityManager().find(Category.class, category.getName());
        if (managed != null) {
            this.entityManager().remove(managed);
        }
    }
}