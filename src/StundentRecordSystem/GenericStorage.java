package StundentRecordSystem;

// GenericStorage.java
import java.util.ArrayList;
import java.util.List;

public class GenericStorage<T> {

    private List<T> items =
            new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
    }

    public List<T> getItems() {
        return items;
    }
}
