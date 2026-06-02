package project2;
// Main.java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ProductManager manager =
                new ProductManager();

        Scanner scanner =
                new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println(
                    "\n===== E-COMMERCE CART SYSTEM ====="
            );

            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Sort Products By Price");
            System.out.println("5. Add To Cart");
            System.out.println("6. Remove From Cart");
            System.out.println("7. View Cart");
            System.out.println("8. View Categories");
            System.out.println("9. View Purchase History");
            System.out.println("10. Exit");

            System.out.print(
                    "Choose option: "
            );

            int choice =
                    scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                // ADD PRODUCT
                case 1:

                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name =
                            scanner.nextLine();

                    System.out.print("Enter Price: ");
                    double price =
                            scanner.nextDouble();

                    scanner.nextLine();

                    System.out.print(
                            "Enter Category: "
                    );

                    String category =
                            scanner.nextLine();

                    Product product =
                            new Product(
                                    id,
                                    name,
                                    price,
                                    category
                            );

                    manager.addProduct(product);

                    break;

                // VIEW PRODUCTS
                case 2:

                    manager.viewProducts();

                    break;

                // SEARCH PRODUCT
                case 3:

                    System.out.print(
                            "Enter product name: "
                    );

                    String searchName =
                            scanner.nextLine();

                    manager.searchProduct(
                            searchName
                    );

                    break;

                // SORT PRODUCTS
                case 4:

                    manager.sortProductsByPrice();

                    manager.viewProducts();

                    break;

                // ADD TO CART
                case 5:

                    System.out.print(
                            "Enter product ID: "
                    );

                    int addId =
                            scanner.nextInt();

                    manager.addToCart(addId);

                    break;

                // REMOVE FROM CART
                case 6:

                    System.out.print(
                            "Enter product ID: "
                    );

                    int removeId =
                            scanner.nextInt();

                    manager.removeFromCart(
                            removeId
                    );

                    break;

                // VIEW CART
                case 7:

                    manager.viewCart();

                    break;

                // VIEW CATEGORIES
                case 8:

                    manager.viewCategories();

                    break;

                // VIEW HISTORY
                case 9:

                    manager.viewPurchaseHistory();

                    break;

                // EXIT
                case 10:

                    running = false;

                    System.out.println(
                            "Exiting system..."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid option."
                    );
            }
        }

        scanner.close();
    }
}