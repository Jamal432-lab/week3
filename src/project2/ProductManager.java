package project2;

// ProductManager.java
import java.util.*;

public class ProductManager {

    // Product collection
    private ArrayList<Product> products =
            new ArrayList<>();

    // Categories using Set
    private Set<String> categories =
            new HashSet<>();

    // Purchase history
    private LinkedList<Product> purchaseHistory =
            new LinkedList<>();

    // Generic cart
    private Cart<Product> cart =
            new Cart<>();

    // Add Product
    public void addProduct(Product product) {

        products.add(product);

        categories.add(
                product.getCategory()
        );

        System.out.println(
                "Product added."
        );
    }

    // View Products
    public void viewProducts() {

        if (products.isEmpty()) {

            System.out.println(
                    "No products available."
            );

            return;
        }

        for (Product product : products) {

            System.out.println(product);
        }
    }

    // Search Product
    public void searchProduct(String name) {

        boolean found = false;

        for (Product product : products) {

            if (product.getName()
                    .equalsIgnoreCase(name)) {

                System.out.println(product);

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "Product not found."
            );
        }
    }

    // Sort by Price
    public void sortProductsByPrice() {

        Collections.sort(
                products,
                new SortByPrice()
        );

        System.out.println(
                "Products sorted by price."
        );
    }

    // Add to Cart
    public void addToCart(int id) {

        for (Product product : products) {

            if (product.getId() == id) {

                cart.addItem(product);

                purchaseHistory.add(product);

                return;
            }
        }

        System.out.println(
                "Product not found."
        );
    }

    // Remove from Cart
    public void removeFromCart(int id) {

        for (Product product :
                cart.getItems()) {

            if (product.getId() == id) {

                cart.removeItem(product);

                return;
            }
        }

        System.out.println(
                "Product not in cart."
        );
    }

    // View Cart
    public void viewCart() {

        if (cart.getItems().isEmpty()) {

            System.out.println(
                    "Cart is empty."
            );

            return;
        }

        for (Product product :
                cart.getItems()) {

            System.out.println(product);
        }
    }

    // View Categories
    public void viewCategories() {

        System.out.println(
                "\nAvailable Categories:"
        );

        for (String category : categories) {

            System.out.println(category);
        }
    }

    // Purchase History
    public void viewPurchaseHistory() {

        if (purchaseHistory.isEmpty()) {

            System.out.println(
                    "No purchase history."
            );

            return;
        }

        System.out.println(
                "\nPurchase History:"
        );

        for (Product product :
                purchaseHistory) {

            System.out.println(product);
        }
    }
}
