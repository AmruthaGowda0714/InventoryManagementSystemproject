
import java.util.ArrayList;

public class Inventory {

    ArrayList<Product> products = new ArrayList<>();

    // Find product using ID
    public Product findProduct(int id) {

        for (Product p : products) {

            if (p.getProductId() == id) {
                return p;
            }
        }

        return null;
    }

    // 1. Add product
    public void addProduct(Product p) {

        if (findProduct(p.getProductId()) != null) {
            System.out.println("Product ID already exists!");
            return;
        }

        products.add(p);
        System.out.println("Product added successfully!");
    }

    // 2. Update product
    public void updateProduct(int id, String name, double price) {

        Product p = findProduct(id);

        if (p != null) {

            p.setProductName(name);
            p.setPrice(price);

            System.out.println("Product updated successfully!");

        } else {
            System.out.println("Product not found!");
        }
    }

    // 3. Display all products
    public void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product p : products) {
            p.displayProduct();
        }
    }

    // 4. Increase stock
    public void increaseStock(int id, int amount) {

        Product p = findProduct(id);

        if (p != null && amount > 0) {

            p.setQuantity(p.getQuantity() + amount);

            System.out.println("Stock increased successfully!");
            System.out.println("Available Stock: " + p.getQuantity());

        } else {
            System.out.println("Invalid product or quantity!");
        }
    }

    // 5. Decrease stock
    public void decreaseStock(int id, int amount) {

        Product p = findProduct(id);

        if (p != null && amount > 0) {

            if (p.getQuantity() >= amount) {

                p.setQuantity(p.getQuantity() - amount);

                System.out.println("Stock decreased successfully!");
                System.out.println("Remaining Stock: " + p.getQuantity());

            } else {
                System.out.println("Insufficient stock!");
            }

        } else {
            System.out.println("Invalid product or quantity!");
        }
    }

    // Get product list for reports
    public ArrayList<Product> getProducts() {
        return products;
    }
    public void displayTotalStock() {
    int total = 0;

    for (Product p : products) {
        total += p.getQuantity();
    }

    System.out.println("Total Stock: " + total);
}
}
