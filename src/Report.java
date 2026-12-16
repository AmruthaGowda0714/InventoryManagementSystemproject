
import java.util.ArrayList;

public class Report {

    public void generateLowStockReport(
            ArrayList<Product> products) {

        int minimumStock = 5;

        System.out.println("\n========== LOW STOCK REPORT ==========");

        boolean found = false;

        for (Product p : products) {

            if (p.getQuantity() < minimumStock) {

                System.out.println("Products ID: " + p.getProductId());
                System.out.println("Product Name: " + p.getProductName());
                System.out.println("Available Stock: " + p.getQuantity());
                System.out.println("--------------------------------");
                
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock products found!");
        }

        System.out.println("======================================");
    }
    public void displayReportTitle() {
    System.out.println("INVENTORY STOCK REPORT");
}
}
