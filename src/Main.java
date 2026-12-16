
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Inventory inventory = new Inventory();
        Report report = new Report();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("   INVENTORY MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. View Products");
            System.out.println("4. Manage Stock");
            System.out.println("5. Record Purchase");
            System.out.println("6. Record Sales");
            System.out.println("7. Generate Low Stock Report");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Enter Product ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter Quantity: ");
                    int quantity = Integer.parseInt(sc.nextLine());

                    if (price <= 0 || quantity < 0) {
                        System.out.println("Invalid price or quantity!");
                        break;
                    }

                    Product p = new Product(id, name, price, quantity);

                    inventory.addProduct(p);

                    break;

                case 2:

                    System.out.print("Enter Product ID: ");
                    id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Product Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter New Price: ");
                    price = Double.parseDouble(sc.nextLine());

                    if (price <= 0) {
                        System.out.println("Invalid price!");
                        break;
                    }

                    inventory.updateProduct(id, name, price);

                    break;

                case 3:

                    inventory.displayProducts();

                    break;

                case 4:

                    System.out.println("1. Increase Stock");
                    System.out.println("2. Decrease Stock");

                    System.out.print("Enter choice: ");
                    int stockChoice = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Product ID: ");
                    id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Quantity: ");
                    quantity = Integer.parseInt(sc.nextLine());

                    if (stockChoice == 1) {
                        inventory.increaseStock(id, quantity);
                    } else if (stockChoice == 2) {
                        inventory.decreaseStock(id, quantity);
                    } else {
                        System.out.println("Invalid choice!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Product ID: ");
                    id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Purchase Quantity: ");
                    quantity = Integer.parseInt(sc.nextLine());

                    inventory.increaseStock(id, quantity);

                    System.out.println("Purchase operation completed.");

                    break;

                case 6:

                    System.out.print("Enter Product ID: ");
                    id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Sales Quantity: ");
                    quantity = Integer.parseInt(sc.nextLine());

                    inventory.decreaseStock(id, quantity);

                    System.out.println("Sales operation completed.");

                    break;

                case 7:

                    report.generateLowStockReport(
                            inventory.getProducts());

                    break;

                case 8:

                    System.out.println("Thank you for using the system!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
