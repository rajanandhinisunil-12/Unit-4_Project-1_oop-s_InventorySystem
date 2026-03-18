import java.util.*;

// Product Class
class Product {
    int id;
    String name;
    double price;
    int quantity;

    Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("---------------------");
    }
}

// Main Class
public class Main {

    static HashMap<Integer, Product> inventory = new HashMap<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Inventory Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Stock");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    Product p = new Product(id, name, price, qty);
                    inventory.put(id, p);

                    System.out.println("Product Added Successfully!");
                    break;

                case 2:
                    if (inventory.isEmpty()) {
                        System.out.println("Inventory is empty!");
                    } else {
                        for (Product product : inventory.values()) {
                            product.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID to update: ");
                    int updateId = sc.nextInt();

                    if (inventory.containsKey(updateId)) {
                        System.out.print("Enter New Quantity: ");
                        int newQty = sc.nextInt();

                        inventory.get(updateId).quantity = newQty;

                        System.out.println("Stock Updated!");
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Product ID to delete: ");
                    int deleteId = sc.nextInt();

                    if (inventory.remove(deleteId) != null) {
                        System.out.println("Product Deleted!");
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 5:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}   
