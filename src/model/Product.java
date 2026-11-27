package model;

import java.io.Serializable;

// Abstract base class for all stadium shop products (price is before GCT)
public abstract class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private String productId;
    private String name;
    private double price;
    private int quantity;

    public Product(String productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public abstract String getCategory();

    public void restock(int amount) { quantity += amount; }

    // Deducts stock after a sale
    public void deduct(int amount) { quantity -= amount; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return "Product[" + productId + " | " + name + " | $" + String.format("%.2f", price) +
               " | Stock: " + quantity + " | " + getCategory() + "]";
    }
}
