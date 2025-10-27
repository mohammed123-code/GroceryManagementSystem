package grocery;
public class Product {
    private int productId;
    private String productName;
    private String category;
    private double price;
    private int quantity;
    private String supplier;
    
    // Constructor
    public Product() {}
    
    public Product(int productId, String productName, String category, 
                   double price, int quantity, String supplier) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.supplier = supplier;
    }
    
    // Getters and Setters
    public int getProductId() {
        return productId;
    }
    
    public void setProductId(int productId) {
        this.productId = productId;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public String getSupplier() {
        return supplier;
    }
    
    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Category: %s | Price: ₹%.2f | Quantity: %d | Supplier: %s",
                productId, productName, category, price, quantity, supplier);
    }
}