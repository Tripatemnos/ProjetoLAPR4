//package eapli.shodrone.persistence.impl.inmemory;
//
//import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryRepository;
//import eapli.shodrone.figures.domain.Category;
//import eapli.shodrone.figures.domain.Figure;
//import eapli.shodrone.figures.repositories.FigureRepository;
//
//import java.util.*;
//import java.util.function.Function;
//
//public class InMemoryFigureRepository implements FigureRepository {
//
//    private final Map<String, Category> categories = new HashMap<>();
//
//    public InMemoryFigureRepository() {
//        // Construtor padrão sem argumentos
//    }
//
////    @Override
////    public Iterable<Figure> findAllActiveNotDecommissioned() {
////        return match(this::isActiveAndNotDecommissioned);
////    }
//
////    @Override
////    public Iterable<Figure> findBySearchTerm(String searchTerm) {
////        return match(f -> f.getKeyWords().matchesSearchTerm(searchTerm) ||
////                f.getCategory().getName().toLowerCase().contains(searchTerm.toLowerCase()));
////    }
//
////    private boolean isActiveAndNotDecommissioned(Figure figure) {
////        return !figure.getDecommissioned().isDecommissioned();
////    }
//
////    @Override
////    public Optional<Figure> ofIdentity(Long id) {
////        Iterable<Figure> results = findAll();
////        for (Figure result : results) {
////            if (result.identity().equals(id)) {
////                return Optional.of(result);
////            }
////        }
////        return Optional.empty();
////    }
//
////    @Override
////    public void deleteOfIdentity(Long entityId) {
////        Optional<Figure> opt = ofIdentity(entityId);
////        opt.ifPresent(this::remove);
////    }
//
//    // Categorias
//
//    @Override
//    public Optional<Category> findCategoryByNameIgnoreCase(String name) {
//        return categories.values().stream()
//                .filter(c -> c.getName().equalsIgnoreCase(name))
//                .findFirst();
//    }
//
//    @Override
//    public boolean existsCategoryByNameIgnoreCase(String name) {
//        return categories.containsKey(name.toLowerCase());
//    }
//
//    @Override
//    public List<Category> findAllCategories() {
//        return new ArrayList<>(categories.values());
//    }
//
//    @Override
//    public List<Category> findAllCategoriesByStatusIgnoreCase(String status) {
//        return categories.values().stream()
//                .filter(c -> c.getStatus().equalsIgnoreCase(status))
//                .toList();
//    }
//
//    @Override
//    public Category saveCategory(Category category) {
//        categories.put(category.getName().toLowerCase(), category);
//        return category;
//    }
//
//    @Override
//    public void deleteCategory(Category category) {
//        categories.remove(category.getName().toLowerCase());
//    }
//}
