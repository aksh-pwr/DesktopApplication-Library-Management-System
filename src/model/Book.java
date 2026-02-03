package model;

public class Book {
    private int id;
    private String isbn;
    private String title;
    private String author;
    private int quantity;
    private int available;

    public Book(String isbn, String title, String author, int quantity) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
        this.available = quantity;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getQuantity() { return quantity; }
    public int getAvailable() { return available; }
    public void setAvailable(int available) { this.available = available; }
}
