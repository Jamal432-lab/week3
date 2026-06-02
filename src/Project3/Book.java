package Project3;

// Book.java
public class Book {

    private int id;
    private String title;
    private String author;
    private boolean borrowed;

    public Book(int id,
                String title,
                String author) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.borrowed = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void borrowBook() {

        if (borrowed) {

            System.out.println(
                    "Book already borrowed."
            );

        } else {

            borrowed = true;

            System.out.println(
                    "Book borrowed successfully."
            );
        }
    }

    public void returnBook() {

        borrowed = false;

        System.out.println(
                "Book returned successfully."
        );
    }

    @Override
    public String toString() {

        return "ID: " + id +
                " | Title: " + title +
                " | Author: " + author +
                " | Borrowed: " + borrowed;
    }
}
