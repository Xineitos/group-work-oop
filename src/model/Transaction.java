package model;

import java.io.Serializable;
import java.util.ArrayList;

// Represents a completed stadium shop sale
public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final double GCT_RATE = 0.15;

    private String transactionId;
    private String buyerName;
    private ArrayList<Product> items;
    private ArrayList<Integer> quantities;
    private double payment;

    public Transaction(String transactionId, String buyerName,
                       ArrayList<Product> items, ArrayList<Integer> quantities, double payment) {
        this.transactionId = transactionId;
        this.buyerName = buyerName;
        this.items = items;
        this.quantities = quantities;
        this.payment = payment;
    }

    // Subtotal before GCT
    public double getSubtotal() {
        double subtotal = 0.0;
        for (int i = 0; i < items.size(); i++) {
            subtotal += items.get(i).getPrice() * quantities.get(i);
        }
        return subtotal;
    }

    public double getTotal() {
        return getSubtotal() * (1 + GCT_RATE);
    }

    public double getChange() {
        return payment - getTotal();
    }

    public String getTransactionId() { return transactionId; }
    public String getBuyerName() { return buyerName; }
    public ArrayList<Product> getItems() { return items; }
    public ArrayList<Integer> getQuantities() { return quantities; }
    public double getPayment() { return payment; }

    @Override
    public String toString() {
        return "Transaction[" + transactionId + " | " + buyerName +
               " | Total: $" + String.format("%.2f", getTotal()) +
               " | Change: $" + String.format("%.2f", getChange()) + "]";
    }
}
