package model;

import java.io.Serializable;

public class FoodItem extends Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private String type; // Food or Beverage

    public FoodItem(String productId, String name, double price, int quantity, String type) {
        super(productId, name, price, quantity);
        this.type = type;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    @Override
    public String getCategory() { return "Food & Beverage - " + type; }

    @Override
    public String toString() {
        return "FoodItem[" + getProductId() + " | " + getName() + " | Type: " + type +
               " | $" + String.format("%.2f", getPrice()) + " | Stock: " + getQuantity() + "]";
    }
}
