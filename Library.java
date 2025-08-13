import java.util.*;

public class Library {
    private final Map<Integer, Book> books = new HashMap<>();
    private int nextId = 1;

    public void addBook(String title, String author) {
        Book book = new Book(nextId++, title, author);
        books.put(book.getId(), book);
        System.out.println("Added: " + book);
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        books.values().forEach(System.out::println);
    }

    public void borrowBook(int id) {
        Book b = books.get(id);
        if (b == null) {
            System.out.println("Book ID not found.");
        } else if (b.isBorrowed()) {
            System.out.println("Book is already borrowed.");
        } else {
            b.borrow();
            System.out.println("You borrowed: " + b);
        }
    }

    public void returnBook(int id) {
        Book b = books.get(id);
        if (b == null) {
            System.out.println("Book ID not found.");
        } else if (!b.isBorrowed()) {
            System.out.println("Book is already available.");
        } else {
            b.returns();
            System.out.println("You returned: " + b);
        }
    }
}
