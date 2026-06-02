package Project3;

// Main.java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        LibraryManager manager =
                new LibraryManager();

        Scanner scanner =
                new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println(
                    "\n===== LIBRARY MANAGEMENT SYSTEM ====="
            );

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search By Title");
            System.out.println("6. Search By Author");
            System.out.println("7. Sort Books Alphabetically");
            System.out.println("8. View Categories");
            System.out.println("9. Exit");

            System.out.print(
                    "Choose option: "
            );

            int choice =
                    scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                // ADD BOOK
                case 1:

                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Enter Title: ");
                    String title =
                            scanner.nextLine();

                    System.out.print("Enter Author: ");
                    String author =
                            scanner.nextLine();

                    System.out.print("Enter Category: ");
                    String category =
                            scanner.nextLine();

                    Book book =
                            new Book(
                                    id,
                                    title,
                                    author
                            );

                    manager.addBook(
                            book,
                            category
                    );

                    break;

                // VIEW BOOKS
                case 2:

                    manager.viewBooks();

                    break;

                // BORROW
                case 3:

                    System.out.print(
                            "Enter Book ID: "
                    );

                    int borrowId =
                            scanner.nextInt();

                    manager.borrowBook(
                            borrowId
                    );

                    break;

                // RETURN
                case 4:

                    System.out.print(
                            "Enter Book ID: "
                    );

                    int returnId =
                            scanner.nextInt();

                    manager.returnBook(
                            returnId
                    );

                    break;

                // SEARCH TITLE
                case 5:

                    System.out.print(
                            "Enter title: "
                    );

                    String searchTitle =
                            scanner.nextLine();

                    manager.searchTitle(
                            searchTitle
                    );

                    break;

                // SEARCH AUTHOR
                case 6:

                    System.out.print(
                            "Enter author: "
                    );

                    String searchAuthor =
                            scanner.nextLine();

                    manager.searchAuthor(
                            searchAuthor
                    );

                    break;

                // SORT
                case 7:

                    manager.sortBooksAlphabetically();

                    manager.viewBooks();

                    break;

                // VIEW CATEGORIES
                case 8:

                    manager.viewCategories();

                    break;

                // EXIT
                case 9:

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
