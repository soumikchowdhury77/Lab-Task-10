import java.util.ArrayList;

// Book class
class Book {
    private String title;
    private String author;
    private String isbn;

    // Constructor
    Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // Getters
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public String getIsbn() {
        return isbn;
    }

    // Method to display book details
    public void displayBook() {
        System.out.println("Title: " + title + ", Author: " + author + ", ISBN: " + isbn);
    }
}

// Library class to manage collection of books
class Library {
    private ArrayList<Book> books = new ArrayList<>();

    // Add a book
    public void addBook(Book book) {
        books.add(book);
        System.out.println(book.getTitle() + " has been added to the library.");
    }

    // Remove a book by ISBN
    public void removeBook(String isbn) {
        books.removeIf(book -> book.getIsbn().equals(isbn));
        System.out.println("Book with ISBN " + isbn + " has been removed.");
    }

    // Display all books
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            System.out.println("Books in the library:");
            for (Book book : books) {
                book.displayBook();
            }
        }
    }
}

// Main class
public class Task5 {
    public static void main(String[] args) {
        Library library = new Library();

        // Create books
        Book b1 = new Book("Java Programming", "James Gosling", "1111");
        Book b2 = new Book("Effective Java", "Joshua Bloch", "2222");

        // Add books
        library.addBook(b1);
        library.addBook(b2);

        // Display all books
        library.displayAllBooks();

        // Remove a book
        library.removeBook("1111");

        // Display after removal
        library.displayAllBooks();
    }
}
