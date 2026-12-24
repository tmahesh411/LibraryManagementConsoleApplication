public class Book {

    private int bookId;
    private String bookName;
    private String authorName;
    private String publisherName;
    private double price;
    private int availableQuantity;

    public Book() {
    }

    public Book(int bookId, String bookName, String authorName, String publisherName, double price, int availableQuantity) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.publisherName = publisherName;
        this.price = price;
        this.availableQuantity = availableQuantity;
    }

    // getters
    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getPublisherName() {
        return publisherName;
    }

    public double getPrice() {
        return price;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    // setters
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public void setPublisherName(String publisherName) {
        this.publisherName = publisherName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public void setBookDetails(int id, String name, String author, String pub, double p, int qty) {
        bookId = id;
        bookName = name;
        authorName = author;
        publisherName = pub;
        price = p;
        availableQuantity = qty;
    }

    public Book getBookDetails() {
        return this;
    }

    public void displayBookDetails() {
        System.out.println("Book Id: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + authorName);
        System.out.println("Publisher: " + publisherName);
        System.out.println("Price: Rs." + price);
        System.out.println("Available Qty: " + availableQuantity);
    }

    public void updateQuantity(int q) {
        availableQuantity = availableQuantity + q;
    }
}
