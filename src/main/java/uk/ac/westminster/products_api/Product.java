package uk.ac.westminster.products_api;

public abstract class Product {

    private Long id;
    private String name;
    private double price;

    public Product() {}

    public Product(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        setPrice(price);   // same rule as the setter: a price can never be negative
    }

    // No body - Product can't answer this, so every subclass MUST
    public abstract String getSummary();

    // Jackson needs a public getter for each private field to include it in the JSON
    public Long getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    // Setters: used by the repository to assign ids, and by Jackson to build a Product from a POST body
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }
}
