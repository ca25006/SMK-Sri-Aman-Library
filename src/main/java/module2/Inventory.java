package module2;

/**
 * CONCEPT: INHERITANCE (Child Class)
 * Uses 'extends Item' to inherit 'itemNo' and 'name' from Item.java.
 */
public class Inventory extends Item {
    // Specific attributes only a book has
    private String author;
    private String isbn;
    private double price;
    private int stock;
    
    // CONCEPT: AGGRESSION (Has-A relationship)
    // Inventory HAS A ShelfLocation to know where the book is stored physically
    private ShelfLocation location; 
    private String searchKey; // For tracking lookups

    public Inventory() {
        super(); // Calls empty constructor of Item.java
    }

    // BRIDGE METHODS: Maps Database names (book_no/title) to Parent variables (itemNo/name)
    public int getBookNo() { return this.itemNo; }
    public void setBookNo(int bookNo) { this.itemNo = bookNo; }

    public String getTitle() { return this.name; }
    public void setTitle(String title) { this.name = title; }

    // Standard Getters and Setters for Book Details
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    // Getters and Setters for Aggregation fields
    public String getAisle() { return location != null ? location.getAisle() : ""; }
    public void setAisle(String aisle) { 
        if (this.location == null) this.location = new ShelfLocation();
        this.location.setAisle(aisle);
    }

    public String getRow() { return location != null ? location.getRow() : ""; }
    public void setRow(String row) { 
        if (this.location == null) this.location = new ShelfLocation();
        this.location.setRow(row);
    }

    public String getSearchKey() { return searchKey; }
    public void setSearchKey(String searchKey) { this.searchKey = searchKey; }
}