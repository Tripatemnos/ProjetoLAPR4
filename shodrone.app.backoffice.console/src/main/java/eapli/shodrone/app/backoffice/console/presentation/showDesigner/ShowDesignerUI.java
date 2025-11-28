package eapli.shodrone.app.backoffice.console.presentation.showDesigner;

import eapli.shodrone.figures.application.CategoryServiceController;
import eapli.shodrone.figures.domain.Category;

import java.util.List;
import java.util.Scanner;

public class ShowDesignerUI {

    private final CategoryServiceController controller;
    private final Scanner scanner = new Scanner(System.in);

    public ShowDesignerUI(final CategoryServiceController controller) {
        this.controller = controller;
    }

    public void runMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\n--- CATEGORY MANAGEMENT ---");
            System.out.println("1. Create Category");
            System.out.println("2. Activate Category");
            System.out.println("3. Deactivate Category");
            System.out.println("4. List All Categories");
            System.out.println("5. List Active Categories");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();
            try {
                switch (choice) {
                    case "1" -> createCategory();
                    case "2" -> activateCategory();
                    case "3" -> deactivateCategory();
                    case "4" -> listAllCategories();
                    case "5" -> listActiveCategories();
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("[UNEXPECTED ERROR] " + e.getMessage());
            }
        }
    }

    private void createCategory() {
        while (true) {
            try {
                System.out.print("Enter new category name: ");
                String name = scanner.nextLine();
                controller.createCategory(name);

                // Verify the category was actually saved
                List<Category> categories = controller.listAllCategories();
                boolean found = categories.stream()
                        .anyMatch(c -> c.getName().equalsIgnoreCase(name));

                if (found) {
                    System.out.println("Category created and verified in database successfully.");
                } else {
                    System.out.println("WARNING: Category was created but could not be verified in database!");
                }
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
                System.out.println("Please try again.");
            } catch (Exception e) {
                System.out.println("[UNEXPECTED ERROR] " + e.getMessage());
                System.out.println("Please try again.");
            }
        }
    }

    private void activateCategory() {
        while (true) {
            try {
                List<Category> categories = controller.listAllCategories();
                if (categories.isEmpty()) {
                    System.out.println("There are no categories to activate.");
                    return;
                }
                System.out.println("Available categories to activate:");
                for (int i = 0; i < categories.size(); i++) {
                    System.out.printf("%d. %s [%s]%n", i + 1, categories.get(i).getName(), categories.get(i).getStatus());
                }
                System.out.print("Select the number of the category to activate: ");
                int idx;
                try {
                    idx = Integer.parseInt(scanner.nextLine()) - 1;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid option. Please enter a valid number.");
                    continue;
                }
                if (idx < 0 || idx >= categories.size()) {
                    System.out.println("Invalid option. Please select a valid category.");
                    continue;
                }
                String name = categories.get(idx).getName();
                controller.activateCategory(name);
                System.out.println("Category activated successfully.");
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
                System.out.println("Please try again.");
            } catch (Exception e) {
                System.out.println("[UNEXPECTED ERROR] " + e.getMessage());
                System.out.println("Please try again.");
            }
        }
    }

    private void deactivateCategory() {
        while (true) {
            try {
                List<Category> categories = controller.listAllCategories();
                if (categories.isEmpty()) {
                    System.out.println("There are no categories to deactivate.");
                    return;
                }
                System.out.println("Available categories to deactivate:");
                for (int i = 0; i < categories.size(); i++) {
                    System.out.printf("%d. %s [%s]%n", i + 1, categories.get(i).getName(), categories.get(i).getStatus());
                }
                System.out.print("Select the number of the category to deactivate: ");
                int idx;
                try {
                    idx = Integer.parseInt(scanner.nextLine()) - 1;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid option. Please enter a valid number.");
                    continue;
                }
                if (idx < 0 || idx >= categories.size()) {
                    System.out.println("Invalid option. Please select a valid category.");
                    continue;
                }
                String name = categories.get(idx).getName();
                controller.deactivateCategory(name);
                System.out.println("Category deactivated successfully.");
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
                System.out.println("Please try again.");
            } catch (Exception e) {
                System.out.println("[UNEXPECTED ERROR] " + e.getMessage());
                System.out.println("Please try again.");
            }
        }
    }

    private void listAllCategories() {
        try {
            List<Category> categories = controller.listAllCategories();
            System.out.println("\nAll Categories:");
            for (Category c : categories) {
                System.out.printf("- %s [%s]%n", c.getName(), c.getStatus());
            }
        } catch (Exception e) {
            System.out.println("[ERROR LISTING] " + e.getMessage());
        }
    }

    private void listActiveCategories() {
        try {
            List<Category> categories = controller.listActiveCategories();
            System.out.println("\nActive Categories:");
            for (Category c : categories) {
                System.out.printf("- %s [%s]%n", c.getName(), c.getStatus());
            }
        } catch (Exception e) {
            System.out.println("[ERROR LISTING] " + e.getMessage());
        }
    }
}