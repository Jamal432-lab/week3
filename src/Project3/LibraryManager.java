package Project3;

// LibraryManager.java
import java.util.*;

public class LibraryManager {

    // Arrays
    private Book[] bookArray =
            new Book[100];

    private int count = 0;

    // ArrayList
    private ArrayList<Book> bookList =
            new ArrayList<>();

    // HashSet
    private HashSet<String> categories =
            new HashSet<>();

    // TreeMap
    private TreeMap<Integer, Book> bookMap =
            new TreeMap<>();

    // Add Book
    public void addBook(Book book,
                        String category) {

        // Array
        if (count < bookArray.length) {

            bookArray[count] = book;
            count++;
        }

        // ArrayList
        bookList.add(book);

        // HashSet
        categories.add(category);

        // TreeMap
        bookMap.put(book.getId(), book);

        System.out.println(
                "Book added successfully."
        );
    }

    // View Books
    public void viewBooks() {

        if (bookList.isEmpty()) {

            System.out.println(
                    "No books available."
            );

            return;
        }

        for (Book book : bookList) {

            System.out.println(book);
        }
    }

    // Borrow Book
    public void borrowBook(int id) {

        Book book = bookMap.get(id);

        if (book != null) {

            book.borrowBook();

        } else {

            System.out.println(
                    "Book not found."
            );
        }
    }

    // Return Book
    public void returnBook(int id) {

        Book book = bookMap.get(id);

        if (book != null) {

            book.returnBook();

        } else {

            System.out.println(
                    "Book not found."
            );
        }
    }

    // Sort Alphabetically
    public void sortBooksAlphabetically() {

        Collections.sort(
                bookList,
                Comparator.comparing(
                        Book::getTitle
                )
        );

        System.out.println(
                "Books sorted alphabetically."
        );
    }

    // Search Title
    public void searchTitle(String title) {

        SearchUtil.searchByTitle(
                bookList,
                title
        );
    }

    // Search Author
    public void searchAuthor(String author) {

        SearchUtil.searchByAuthor(
                bookList,
                author
        );
    }

    // View Categories
    public void viewCategories() {

        System.out.println(
                "\nBook Categories:"
        );

        for (String category : categories) {

            System.out.println(category);
        }
    }
}
