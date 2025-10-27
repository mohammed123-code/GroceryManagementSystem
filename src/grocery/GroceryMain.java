package grocery;
import java.util.List;
import java.util.Scanner;

public class GroceryMain {
    private static ProductDAO productDAO = new ProductDAO();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   GROCERY MANAGEMENT SYSTEM (மளிகை கடை)");
        System.out.println("===========================================");
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    viewAllProducts();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    updateProduct();
                    break;
                case 5:
                    deleteProduct();
                    break;
                case 6:
                    searchByName();
                    break;
                case 7:
                    System.out.println("\nThank you for using Grocery Management System!");
                    System.out.println("நன்றி! (Thank you!)");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add New Product");
        System.out.println("2. View All Products");
        System.out.println("3. Search Product by ID");
        System.out.println("4. Update Product");
        System.out.println("5. Delete Product");
        System.out.println("6. Search Products by Name");
        System.out.println("7. Exit");
        System.out.println("================================");
    }
    
    private static void addProduct() {
        System.out.println("\n--- Add New Product ---");
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Category: ");
        String category = scanner.nextLine();
        
        double price = getDoubleInput("Enter Price: ");
        int quantity = getIntInput("Enter Quantity: ");
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Enter Supplier Name: ");
        String supplier = scanner.nextLine();
        
        Product product = new Product();
        product.setProductName(name);
        product.setCategory(category);
        product.setPrice(price);
        product.setQuantity(quantity);
        product.setSupplier(supplier);
        
        if (productDAO.addProduct(product)) {
            System.out.println("✓ Product added successfully!");
        } else {
            System.out.println("✗ Failed to add product.");
        }
    }
    
    private static void viewAllProducts() {
        System.out.println("\n--- All Products ---");
        List<Product> products = productDAO.getAllProducts();
        
        if (products.isEmpty()) {
            System.out.println("No products found in the database.");
        } else {
            System.out.println("\nTotal Products: " + products.size());
            System.out.println("---------------------------------------------------");
            for (Product product : products) {
                System.out.println(product);
            }
        }
    }
    
    private static void searchProduct() {
        System.out.println("\n--- Search Product by ID ---");
        int id = getIntInput("Enter Product ID: ");
        
        Product product = productDAO.getProductById(id);
        
        if (product != null) {
            System.out.println("\nProduct Found:");
            System.out.println(product);
        } else {
            System.out.println("Product not found!");
        }
    }
    
    private static void updateProduct() {
        System.out.println("\n--- Update Product ---");
        int id = getIntInput("Enter Product ID to update: ");
        
        Product product = productDAO.getProductById(id);
        
        if (product == null) {
            System.out.println("Product not found!");
            return;
        }
        
        System.out.println("\nCurrent Details:");
        System.out.println(product);
        
        scanner.nextLine(); // Clear buffer
        System.out.print("\nEnter New Product Name (or press Enter to keep current): ");
        String name = scanner.nextLine();
        if (!name.trim().isEmpty()) {
            product.setProductName(name);
        }
        
        System.out.print("Enter New Category (or press Enter to keep current): ");
        String category = scanner.nextLine();
        if (!category.trim().isEmpty()) {
            product.setCategory(category);
        }
        
        System.out.print("Enter New Price (or 0 to keep current): ");
        double price = scanner.nextDouble();
        if (price > 0) {
            product.setPrice(price);
        }
        
        System.out.print("Enter New Quantity (or -1 to keep current): ");
        int quantity = scanner.nextInt();
        if (quantity >= 0) {
            product.setQuantity(quantity);
        }
        
        scanner.nextLine(); // Clear buffer
        System.out.print("Enter New Supplier (or press Enter to keep current): ");
        String supplier = scanner.nextLine();
        if (!supplier.trim().isEmpty()) {
            product.setSupplier(supplier);
        }
        
        if (productDAO.updateProduct(product)) {
            System.out.println("✓ Product updated successfully!");
        } else {
            System.out.println("✗ Failed to update product.");
        }
    }
    
    private static void deleteProduct() {
        System.out.println("\n--- Delete Product ---");
        int id = getIntInput("Enter Product ID to delete: ");
        
        Product product = productDAO.getProductById(id);
        
        if (product == null) {
            System.out.println("Product not found!");
            return;
        }
        
        System.out.println("\nProduct to be deleted:");
        System.out.println(product);
        
        scanner.nextLine(); // Clear buffer
        System.out.print("\nAre you sure you want to delete? (yes/no): ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("yes")) {
            if (productDAO.deleteProduct(id)) {
                System.out.println("✓ Product deleted successfully!");
            } else {
                System.out.println("✗ Failed to delete product.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    private static void searchByName() {
        System.out.println("\n--- Search Products by Name ---");
        scanner.nextLine(); // Clear buffer
        System.out.print("Enter product name to search: ");
        String name = scanner.nextLine();
        
        List<Product> products = productDAO.searchProductsByName(name);
        
        if (products.isEmpty()) {
            System.out.println("No products found matching: " + name);
        } else {
            System.out.println("\nFound " + products.size() + " product(s):");
            System.out.println("---------------------------------------------------");
            for (Product product : products) {
                System.out.println(product);
            }
        }
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
    
    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input! Please enter a valid price: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}