package Project3;

// SearchUtil.java
import java.util.List;

public class SearchUtil {

    // Generic search by title
    public static <T extends Book>
    void searchByTitle(List<T> books,
                       String title) {

        boolean found = false;

        for (T book : books) {

            if (book.getTitle()
                    .equalsIgnoreCase(title)) {

                System.out.println(book);

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "Book not found."
            );
        }
    }

    // Generic search by author
    public static <T extends Book>
    void searchByAuthor(List<T> books,
                        String author) {

        boolean found = false;

        for (T book : books) {

            if (book.getAuthor()
                    .equalsIgnoreCase(author)) {

                System.out.println(book);

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "Author not found."
            );
        }
    }
}
