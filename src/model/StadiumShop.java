package model;

import exception.InsufficientPaymentException;
import exception.KPFLException;

import java.io.Serializable;
import java.util.ArrayList;

public class StadiumShop implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final double GCT_RATE = 0.15;

    private String shopId;
    private String stadiumName;
    private ArrayList<Product> inventory;
    private ArrayList<Transaction> transactions;
    private int nextTransactionNumber;

    public StadiumShop(String shopId, String stadiumName) {
        this.shopId = shopId;
        this.stadiumName = stadiumName;
        this.inventory = new ArrayList<Product>();
        this.transactions = new ArrayList<Transaction>();
        this.nextTransactionNumber = 1;
    }

    public void addProduct(Product product) {
        inventory.add(product);
    }

    public Product findProductById(String productId) {
        for (Product p : inventory) {
            if (p.getProductId().equals(productId)) return p;
        }
        return null;
    }

    // Validates stock and payment, then records the sale
    public Transaction processSale(String buyerName, ArrayList<Product> items,
                                   ArrayList<Integer> quantities, double payment)
            throws KPFLException {

        // Check stock for each item
        for (int i = 0; i < items.size(); i++) {
            Product p = items.get(i);
            int qty = quantities.get(i);
            if (p.getQuantity() < qty) {
                throw new KPFLException("Insufficient stock for: " + p.getName() +
                                        " (available: " + p.getQuantity() + ", requested: " + qty + ")");
            }
        }

        // Calculate total with GCT
        double subtotal = 0.0;
        for (int i = 0; i < items.size(); i++) {
            subtotal += items.get(i).getPrice() * quantities.get(i);
        }
        double total = subtotal * (1 + GCT_RATE);

        if (payment < total) {
            throw new InsufficientPaymentException("Payment $" + String.format("%.2f", payment) +
                                                   " is less than total $" + String.format("%.2f", total));
        }

        // Deduct stock
        for (int i = 0; i < items.size(); i++) {
            items.get(i).deduct(quantities.get(i));
        }

        String transactionId = "TXN" + String.format("%04d", nextTransactionNumber++);
        Transaction t = new Transaction(transactionId, buyerName, items, quantities, payment);
        transactions.add(t);
        return t;
    }

    public void restockProduct(String productId, int amount) throws KPFLException {
        Product p = findProductById(productId);
        if (p == null) throw new KPFLException("Product not found: " + productId);
        p.restock(amount);
    }

    public ArrayList<Product> getInventory() { return inventory; }
    public ArrayList<Transaction> getTransactions() { return transactions; }
    public String getShopId() { return shopId; }
    public String getStadiumName() { return stadiumName; }

    public double getTotalRevenue() {
        double total = 0.0;
        for (Transaction t : transactions) {
            total += t.getTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        return "StadiumShop[" + shopId + " | " + stadiumName +
               " | Products: " + inventory.size() +
               " | Transactions: " + transactions.size() + "]";
    }
}
