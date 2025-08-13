public class Book {
    private final int id;
    private final String title;
    private final String author;
    private boolean isBorrowed;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isBorrowed() { return isBorrowed; }

    public void borrow() { isBorrowed = true; }
    public void returns() { isBorrowed = false; }

    @Override
    public String toString() {
        return String.format("[%d] \"%s\" by %s - %s",
            id, title, author, (isBorrowed ? "Borrowed" : "Available"));
    }
}
