package grocery;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class GroceryFXMain extends Application {
    
    private Stage primaryStage;
    private ProductDAO productDAO = new ProductDAO();
    
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Grocery Management System - மளிகை கடை");
        
        showMainMenu();
    }
    
    private void showMainMenu() {
        // Main container
        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(30));
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setStyle("-fx-background-color: #f0f8ff;");
        
        // Title
        Label titleLabel = new Label("GROCERY MANAGEMENT SYSTEM");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titleLabel.setStyle("-fx-text-fill: #2c3e50;");
        
        Label tamilTitle = new Label("மளிகை கடை மேலாண்மை அமைப்பு");
        tamilTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        tamilTitle.setStyle("-fx-text-fill: #34495e;");
        
        // Buttons
        Button btnViewAll = createStyledButton("View All Products", "#3498db");
        Button btnAdd = createStyledButton("Add New Product", "#2ecc71");
        Button btnSearch = createStyledButton("Search Product", "#9b59b6");
        Button btnUpdate = createStyledButton("Update Product", "#f39c12");
        Button btnDelete = createStyledButton("Delete Product", "#e74c3c");
        Button btnExit = createStyledButton("Exit", "#95a5a6");
        
        // Button actions
        btnViewAll.setOnAction(e -> showAllProducts());
        btnAdd.setOnAction(e -> showAddProductForm());
        btnSearch.setOnAction(e -> showSearchForm());
        btnUpdate.setOnAction(e -> showUpdateForm());
        btnDelete.setOnAction(e -> showDeleteForm());
        btnExit.setOnAction(e -> primaryStage.close());
        
        // Add all to layout
        mainLayout.getChildren().addAll(
            titleLabel, tamilTitle,
            btnViewAll, btnAdd, btnSearch, btnUpdate, btnDelete, btnExit
        );
        
        Scene scene = new Scene(mainLayout, 600, 550);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private Button createStyledButton(String text, String color) {
        Button button = new Button(text);
        button.setMinWidth(300);
        button.setMinHeight(45);
        button.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        button.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;"
        );
        
        // Hover effect
        button.setOnMouseEntered(e -> button.setStyle(
            "-fx-background-color: derive(" + color + ", -20%);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;"
        ));
        button.setOnMouseExited(e -> button.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;"
        ));
        
        return button;
    }
    
    private void showAllProducts() {
        Stage stage = new Stage();
        stage.setTitle("All Products");
        
        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        
        Label title = new Label("All Products in Store");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        
        TextArea textArea = new TextArea();
        textArea.setEditable(false);
        textArea.setFont(Font.font("Consolas", 12));
        textArea.setPrefHeight(400);
        
        // Get all products
        StringBuilder content = new StringBuilder();
        var products = productDAO.getAllProducts();
        
        if (products.isEmpty()) {
            content.append("No products found in database.");
        } else {
            content.append(String.format("%-5s %-25s %-15s %-10s %-10s %-20s\n",
                "ID", "Name", "Category", "Price", "Qty", "Supplier"));
            content.append("=".repeat(100)).append("\n");
            
            for (Product p : products) {
                content.append(String.format("%-5d %-25s %-15s ₹%-9.2f %-10d %-20s\n",
                    p.getProductId(), p.getProductName(), p.getCategory(),
                    p.getPrice(), p.getQuantity(), p.getSupplier()));
            }
        }
        
        textArea.setText(content.toString());
        
        Button btnClose = new Button("Close");
        btnClose.setOnAction(e -> stage.close());
        btnClose.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
        
        layout.getChildren().addAll(title, textArea, btnClose);
        
        Scene scene = new Scene(layout, 800, 500);
        stage.setScene(scene);
        stage.show();
    }
    
    private void showAddProductForm() {
        Stage stage = new Stage();
        stage.setTitle("Add New Product");
        
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(15);
        
        Label title = new Label("Add New Product");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        GridPane.setColumnSpan(title, 2);
        
        Label lblName = new Label("Product Name:");
        TextField txtName = new TextField();
        
        Label lblCategory = new Label("Category:");
        TextField txtCategory = new TextField();
        
        Label lblPrice = new Label("Price (₹):");
        TextField txtPrice = new TextField();
        
        Label lblQty = new Label("Quantity:");
        TextField txtQty = new TextField();
        
        Label lblSupplier = new Label("Supplier:");
        TextField txtSupplier = new TextField();
        
        Button btnSave = new Button("Save Product");
        btnSave.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white;");
        
        Button btnCancel = new Button("Cancel");
        btnCancel.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
        
        // Add to grid
        grid.add(title, 0, 0);
        grid.add(lblName, 0, 1);
        grid.add(txtName, 1, 1);
        grid.add(lblCategory, 0, 2);
        grid.add(txtCategory, 1, 2);
        grid.add(lblPrice, 0, 3);
        grid.add(txtPrice, 1, 3);
        grid.add(lblQty, 0, 4);
        grid.add(txtQty, 1, 4);
        grid.add(lblSupplier, 0, 5);
        grid.add(txtSupplier, 1, 5);
        
        HBox buttonBox = new HBox(10, btnSave, btnCancel);
        buttonBox.setAlignment(Pos.CENTER);
        grid.add(buttonBox, 0, 6, 2, 1);
        
        // Save action
        btnSave.setOnAction(e -> {
            try {
                Product product = new Product();
                product.setProductName(txtName.getText());
                product.setCategory(txtCategory.getText());
                product.setPrice(Double.parseDouble(txtPrice.getText()));
                product.setQuantity(Integer.parseInt(txtQty.getText()));
                product.setSupplier(txtSupplier.getText());
                
                if (productDAO.addProduct(product)) {
                    showAlert(Alert.AlertType.INFORMATION, "Success", 
                        "Product added successfully!");
                    stage.close();
                } else {
                    showAlert(Alert.AlertType.ERROR, "Error", 
                        "Failed to add product!");
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Invalid Input", 
                    "Please enter valid price and quantity!");
            }
        });
        
        btnCancel.setOnAction(e -> stage.close());
        
        Scene scene = new Scene(grid, 450, 400);
        stage.setScene(scene);
        stage.show();
    }
    
    private void showSearchForm() {
        Stage stage = new Stage();
        stage.setTitle("Search Product");
        
        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);
        
        Label title = new Label("Search Product by ID");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        
        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER);
        
        Label lblId = new Label("Product ID:");
        TextField txtId = new TextField();
        txtId.setPrefWidth(100);
        
        Button btnSearch = new Button("Search");
        btnSearch.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white;");
        
        searchBox.getChildren().addAll(lblId, txtId, btnSearch);
        
        TextArea resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setPrefHeight(200);
        
        btnSearch.setOnAction(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                Product product = productDAO.getProductById(id);
                
                if (product != null) {
                    resultArea.setText(
                        "Product Found!\n\n" +
                        "ID: " + product.getProductId() + "\n" +
                        "Name: " + product.getProductName() + "\n" +
                        "Category: " + product.getCategory() + "\n" +
                        "Price: ₹" + product.getPrice() + "\n" +
                        "Quantity: " + product.getQuantity() + "\n" +
                        "Supplier: " + product.getSupplier()
                    );
                } else {
                    resultArea.setText("Product not found with ID: " + id);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Invalid Input", 
                    "Please enter a valid product ID!");
            }
        });
        
        Button btnClose = new Button("Close");
        btnClose.setOnAction(e -> stage.close());
        
        layout.getChildren().addAll(title, searchBox, resultArea, btnClose);
        
        Scene scene = new Scene(layout, 500, 400);
        stage.setScene(scene);
        stage.show();
    }
    
    private void showUpdateForm() {
        showAlert(Alert.AlertType.INFORMATION, "Update Product", 
            "Search for product ID first, then update fields.\nImplement similar to Add form!");
    }
    
    private void showDeleteForm() {
        Stage stage = new Stage();
        stage.setTitle("Delete Product");
        
        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);
        
        Label title = new Label("Delete Product");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        
        Label lblId = new Label("Enter Product ID to Delete:");
        TextField txtId = new TextField();
        txtId.setPrefWidth(150);
        
        Button btnDelete = new Button("Delete");
        btnDelete.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
        
        Button btnCancel = new Button("Cancel");
        btnCancel.setOnAction(e -> stage.close());
        
        btnDelete.setOnAction(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                Product product = productDAO.getProductById(id);
                
                if (product != null) {
                    Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
                    confirm.setTitle("Confirm Delete");
                    confirm.setHeaderText("Delete Product: " + product.getProductName() + "?");
                    confirm.setContentText("This action cannot be undone!");
                    
                    if (confirm.showAndWait().get() == ButtonType.OK) {
                        if (productDAO.deleteProduct(id)) {
                            showAlert(Alert.AlertType.INFORMATION, "Success", 
                                "Product deleted successfully!");
                            stage.close();
                        }
                    }
                } else {
                    showAlert(Alert.AlertType.ERROR, "Not Found", 
                        "Product not found with ID: " + id);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Invalid Input", 
                    "Please enter a valid product ID!");
            }
        });
        
        HBox buttonBox = new HBox(10, btnDelete, btnCancel);
        buttonBox.setAlignment(Pos.CENTER);
        
        layout.getChildren().addAll(title, lblId, txtId, buttonBox);
        
        Scene scene = new Scene(layout, 400, 250);
        stage.setScene(scene);
        stage.show();
    }
    
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}