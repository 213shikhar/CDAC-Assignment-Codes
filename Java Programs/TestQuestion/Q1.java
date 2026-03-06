class Product {
    private String productCode;
    private String name;
    private double price;
    private int stockQuantity;
    // implementing constructor
    public Product(String productCode, String name, double price, int stockQuantity) {
        this.productCode = productCode;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }
    // getter methods
    public String getProductCode() {
        return productCode;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    // updating stock
    public boolean updateStock(int quantityChange) {
        int newStock = stockQuantity + quantityChange;
        if (newStock < 0) {
            System.out.println("Error: Not enough stock for product " + productCode + " (" + name + ")");
            return false;
        } else {
            stockQuantity = newStock;
            return true;
        }
    }

    // Override toString() metjod
    public String toString() {
        return "Product Code: " + productCode + ", Name: " + name + ", Price: " + price + ", Stock: " + stockQuantity;
    }
}
// another class
class InventoryManager {
    Product[] products;
    int productCount;

    // Constructor
    InventoryManager() {
        products = new Product[50];
        productCount = 0;
    }

    // Method to add product
    boolean addProduct(String productCode, String name, double price, int initialStock) {
        if (productCount >= 50) {
            System.out.println("Error: Inventory full! Cannot add more products.");
            return false;
        }

        Product newProduct = new Product(productCode, name, price, initialStock);
        products[productCount] = newProduct;
        productCount++;
        return true;
    }

    // Method to record a sale
    boolean recordSale(String productCode, int quantitySold) {
        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductCode().equals(productCode)) {
                return products[i].updateStock(-quantitySold);
            }
        }
        System.out.println("Error: Product with code " + productCode + " not found.");
        return false;
    }

    // Method to calculate total inventory value
    double calculateTotalInventoryValue() {
        double totalValue = 0;
        for (int i = 0; i < productCount; i++) {
            totalValue += products[i].getStockQuantity() * getProductPrice(products[i]);
        }
        return totalValue;
    }

    // helper method
    double getProductPrice(Product product) {
        try {
            java.lang.reflect.Field field = Product.class.getDeclaredField("price");
            field.setAccessible(true);
            return field.getDouble(product);
        } catch (Exception e) {
            return 0;
        }
    }
    void displayAllProducts() {
        for (int i = 0; i < productCount; i++) {
            System.out.println(products[i]);
        }
    }
}

public class Q1 {
    public static void main(String[] args) {
        InventoryManager m = new InventoryManager();
        m.addProduct("P1", "Mobile", 60000, 10);
        m.addProduct("P2", "Stylus", 1500, 20);
        m.addProduct("P3", "Speaker", 800, 25);
        m.addProduct("P4", "Laptop", 12000, 8);
        m.recordSale("P1", 2); 
        m.recordSale("P3", 5); 
        m.recordSale("P4", 10);
        double totalValue = m.calculateTotalInventoryValue();
        System.out.println("\nTotal Inventory Value: " + totalValue);
        System.out.println("\nFinal Product Details:");
        m.displayAllProducts();
    }
}
/*
PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\TestQuestion> java Q1      
Error: Not enough stock for product P4 (Laptop)

Total Inventory Value: 622000.0

Final Product Details:
Product Code: P1, Name: Mobile, Price: 60000.0, Stock: 8
Product Code: P2, Name: Stylus, Price: 1500.0, Stock: 20
Product Code: P3, Name: Speaker, Price: 800.0, Stock: 20
Product Code: P4, Name: Laptop, Price: 12000.0, Stock: 8
 */