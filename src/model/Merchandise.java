package model;

import java.io.Serializable;

public class Merchandise extends Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private String type; // e.g. Jersey, Flag, Scarf, Cap

    public Merchandise(String productId, String name, double price, int quantity, String type) {
        super(productId, name, price, quantity);
        this.type = type;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    @Override
    public String getCategory() { return "Merchandise - " + type; }

    @Override
    public String toString() {
        return "Merchandise[" + getProductId() + " | " + getName() + " | Type: " + type +
               " | $" + String.format("%.2f", getPrice()) + " | Stock: " + getQuantity() + "]";
    }
}
