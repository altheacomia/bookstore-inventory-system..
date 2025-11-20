public class Book {
    private String title;
    private String author;
    private String isbn;
    private double price;

    public Book(String title, String author, String isbn, double price) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Title: " + title +
                ", Author: " + author +
                ", ISBN: " + isbn +
                ", Price: $" + price;
    }
    public static void main(String[] args) {
        // Example test code
        Book b = new Book("Test Book", "John Doe", "123456789", 19.99);
        System.out.println("Created book:");
        System.out.println(b);
    }
    // -----------------------------------------
}
