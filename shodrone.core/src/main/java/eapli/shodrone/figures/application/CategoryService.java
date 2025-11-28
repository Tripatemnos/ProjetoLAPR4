package eapli.shodrone.figures.application;

import eapli.shodrone.figures.domain.Category;
import eapli.shodrone.figures.domain.CategoryStatus;
import eapli.shodrone.figures.repositories.FigureRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private static final Logger logger = LoggerFactory.getLogger(CategoryService.class);
    private final EntityManagerFactory emf;

    public CategoryService() {
        this.emf = Persistence.createEntityManagerFactory("eapli.shodrone");
        logger.info("CategoryService initialized with EntityManagerFactory");
    }

    public Category createCategory(String name) {
        logger.info("Starting to create category with name: {}", name);
        validateName(name);

        // Check if category exists
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = null;

        try {
            // First check if category exists
            boolean exists = em.createQuery(
                            "SELECT COUNT(c) > 0 FROM Category c WHERE LOWER(c.name) = :name", Boolean.class)
                    .setParameter("name", name.toLowerCase())
                    .getSingleResult();

            if (exists) {
                logger.warn("Category already exists with name: {}", name);
                throw new IllegalArgumentException("Category already exists.");
            }

            // Create and save new category
            Category category = Category.of(name);
            logger.info("Created category object: {}", category);

            tx = em.getTransaction();
            tx.begin();
            em.persist(category);
            tx.commit();

            logger.info("Category saved successfully: {}", category);
            return category;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            logger.error("Error saving category: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to save category: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public Category activateCategory(String name) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = null;

        try {
            Category category = em.createQuery(
                            "SELECT c FROM Category c WHERE LOWER(c.name) = :name", Category.class)
                    .setParameter("name", name.toLowerCase())
                    .getResultStream()
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Category not found: " + name));

            category.activate();

            tx = em.getTransaction();
            tx.begin();
            Category managedCategory = em.merge(category);
            tx.commit();

            logger.info("Category activated successfully: {}", managedCategory);
            return managedCategory;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            logger.error("Error activating category: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to activate category: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public Category deactivateCategory(String name) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = null;

        try {
            Category category = em.createQuery(
                            "SELECT c FROM Category c WHERE LOWER(c.name) = :name", Category.class)
                    .setParameter("name", name.toLowerCase())
                    .getResultStream()
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Category not found: " + name));

            category.deactivate();

            tx = em.getTransaction();
            tx.begin();
            Category managedCategory = em.merge(category);
            tx.commit();

            logger.info("Category deactivated successfully: {}", managedCategory);
            return managedCategory;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            logger.error("Error deactivating category: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to deactivate category: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public List<Category> listAll() {
        EntityManager em = emf.createEntityManager();
        try {
            List<Category> categories = em.createQuery("SELECT c FROM Category c", Category.class).getResultList();
            logger.info("Retrieved all categories, count: {}", categories.size());
            return categories;
        } finally {
            em.close();
        }
    }

    public List<Category> listActive() {
        EntityManager em = emf.createEntityManager();
        try {
            List<Category> categories = em.createQuery(
                            "SELECT c FROM Category c WHERE c.status = :status",
                            Category.class)
                    .setParameter("status", CategoryStatus.ACTIVE)
                    .getResultList();
            logger.info("Retrieved active categories, count: {}", categories.size());
            return categories;
        } finally {
            em.close();
        }
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Category name cannot be null or empty.");
        }
    }
}
