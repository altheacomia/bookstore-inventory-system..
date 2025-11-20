import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Inventory {

    private static LinkedList<Book> inventory = new LinkedList<>();
    private static Queue<String> orderQueue = new LinkedList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to the Bookstore Inventory Management System!");

        do {
            System.out.println("\nPlease choose an option:");
            System.out.println("1. Add a new book");
            System.out.println("2. Display all books");
            System.out.println("3. Sort books by title");
            System.out.println("4. Search for a book by title");
            System.out.println("5. Add a customer order to the queue");
            System.out.println("6. Process the next customer order");
            System.out.println("7. Exit");
            System.out.print("\nEnter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: addBook(scanner); break;
                case 2: displayAllBooks(); break;
                case 3: sortBooksByTitle(); break;
                case 4: searchBookByTitle(scanner); break;
                case 5: addOrderToQueue(scanner); break;
                case 6: processNextOrder(); break;
                case 7:
                    System.out.println("Thank you for using the Bookstore Inventory Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 7);

        scanner.close();
    }

    // --- Add Book ---
    public static void addBook(Scanner scanner) {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        System.out.print("Enter book author: ");
        String author = scanner.nextLine();

        System.out.print("Enter book ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Enter book price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        Book book = new Book(title, author, isbn, price);
        inventory.add(book);

        System.out.println("Book added successfully!");
    }

    // --- Display Books ---
    public static void displayAllBooks() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.println("\n--- All Books in Inventory ---");
        for (Book book : inventory) {
            System.out.println(book);
        }
        System.out.println("-----------------------------");
    }

    // --- Sort Books by Title ---
    public static void sortBooksByTitle() {
        if (inventory.size() < 2) {
            System.out.println("Not enough books to sort.");
            return;
        }

        System.out.println("Sorting books by title...");

        for (int i = 0; i < inventory.size() - 1; i++) {
            for (int j = 0; j < inventory.size() - i - 1; j++) {
                Book b1 = inventory.get(j);
                Book b2 = inventory.get(j + 1);

                if (b1.getTitle().compareToIgnoreCase(b2.getTitle()) > 0) {
                    inventory.set(j, b2);
                    inventory.set(j + 1, b1);
                }
            }
        }

        System.out.println("Books sorted successfully!");
    }

    // --- Search Book ---
    public static void searchBookByTitle(Scanner scanner) {
        System.out.print("Enter the title of the book to search for: ");
        String searchTitle = scanner.nextLine();

        for (Book book : inventory) {
            if (book.getTitle().equalsIgnoreCase(searchTitle)) {
                System.out.println("Book found:");
                System.out.println(book);
                return;
            }
        }

        System.out.println("Book not found.");
    }

    // --- Queue: Add Order ---
    public static void addOrderToQueue(Scanner scanner) {
        System.out.print("Enter the title of the book to order: ");
        String orderTitle = scanner.nextLine();

        orderQueue.add(orderTitle);
        System.out.println("Order for \"" + orderTitle + "\" has been added to the queue.");
    }

    // --- Queue: Process Order ---
    public static void processNextOrder() {
        if (orderQueue.isEmpty()) {
            System.out.println("No orders in the queue.");
            return;
        }

        System.out.println("Processing next order...");
        String processedOrder = orderQueue.poll();
        System.out.println("Processed order for: " + processedOrder);
    }
}
