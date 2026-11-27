package model;

import java.io.Serializable;

// GCT is applied at 15%; seatType determines multiplier: VIP=2x, REGULAR=1x, CONCESSION=0.5x
public class Ticket implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final double GCT_RATE = 0.15;

    private String ticketId;
    private String seatType; // VIP, REGULAR, CONCESSION
    private String buyerName;
    private String matchInfo;
    private double basePrice;

    public Ticket(String ticketId, String seatType, String buyerName,
                  String matchInfo, double basePrice) {
        this.ticketId = ticketId;
        this.seatType = seatType;
        this.buyerName = buyerName;
        this.matchInfo = matchInfo;
        this.basePrice = basePrice;
    }

    // Returns final price after seat multiplier and 15% GCT
    public double getFinalPrice() {
        double multiplier = 1.0;
        if (seatType.equalsIgnoreCase("VIP")) {
            multiplier = 2.0;
        } else if (seatType.equalsIgnoreCase("CONCESSION")) {
            multiplier = 0.5;
        }
        return basePrice * multiplier * (1 + GCT_RATE);
    }

    public String getTicketId() { return ticketId; }
    public void setTicketId(String ticketId) { this.ticketId = ticketId; }

    public String getSeatType() { return seatType; }
    public void setSeatType(String seatType) { this.seatType = seatType; }

    public String getBuyerName() { return buyerName; }
    public void setBuyerName(String buyerName) { this.buyerName = buyerName; }

    public String getMatchInfo() { return matchInfo; }
    public void setMatchInfo(String matchInfo) { this.matchInfo = matchInfo; }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

    @Override
    public String toString() {
        return "Ticket[" + ticketId + " | " + seatType + " | " + buyerName +
               " | " + matchInfo + " | Final Price: $" + String.format("%.2f", getFinalPrice()) + "]";
    }
}
