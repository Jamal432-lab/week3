package project2;

// Cart.java
import java.util.ArrayList;
import java.util.List;

public class Cart<T> {

    private List<T> items =
            new ArrayList<>();

    // Add item
    public void addItem(T item) {

        items.add(item);

        System.out.println(
                "Item added to cart."
        );
    }

    // Remove item
    public void removeItem(T item) {

        items.remove(item);

        System.out.println(
                "Item removed from cart."
        );
    }

    // View cart
    public List<T> getItems() {
        return items;
    }
}
