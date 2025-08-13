import java.util.Scanner;

public class LibraryManagement {
    private static final Scanner SC = new Scanner(System.in);
    private static final Library LIB = new Library();

    public static void main(String[] args) {
        System.out.println("=== Library Management System ===");

        while (true) {
            System.out.println("\nMenu:\n1) Add Book\n2) View All Books\n3) Borrow Book\n4) Return Book\n5) Exit");
            System.out.print("Choose an option: ");
            int choice = SC.nextInt();
            SC.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = SC.nextLine();
                    System.out.print("Enter author: ");
                    String author = SC.nextLine();
                    LIB.addBook(title, author);
                    break;
                case 2:
                    LIB.viewBooks();
                    break;
                case 3:
                    System.out.print("Enter Book ID to borrow: ");
                    LIB.borrowBook(SC.nextInt());
                    break;
                case 4:
                    System.out.print("Enter Book ID to return: ");
                    LIB.returnBook(SC.nextInt());
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    SC.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
