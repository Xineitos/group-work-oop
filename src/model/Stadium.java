package model;

import java.io.Serializable;

public class Stadium implements Serializable {
    private static final long serialVersionUID = 1L;

    private String stadiumId;
    private String stadiumName;
    private String location;
    private int seatingCapacity;
    private String fieldCondition; // EXCELLENT, GOOD, FAIR, POOR
    private double ticketPrice; // base price before GCT

    public Stadium(String stadiumId, String stadiumName, String location,
                   int seatingCapacity, String fieldCondition, double ticketPrice) {
        this.stadiumId = stadiumId;
        this.stadiumName = stadiumName;
        this.location = location;
        this.seatingCapacity = seatingCapacity;
        this.fieldCondition = fieldCondition;
        this.ticketPrice = ticketPrice;
    }

    public String getStadiumId() { return stadiumId; }
    public void setStadiumId(String stadiumId) { this.stadiumId = stadiumId; }

    public String getStadiumName() { return stadiumName; }
    public void setStadiumName(String stadiumName) { this.stadiumName = stadiumName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public int getSeatingCapacity() { return seatingCapacity; }
    public void setSeatingCapacity(int seatingCapacity) { this.seatingCapacity = seatingCapacity; }

    public String getFieldCondition() { return fieldCondition; }
    public void setFieldCondition(String fieldCondition) { this.fieldCondition = fieldCondition; }

    public double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }

    @Override
    public String toString() {
        return "Stadium[" + stadiumId + " | " + stadiumName + " | " + location +
               " | Capacity: " + seatingCapacity + " | Condition: " + fieldCondition +
               " | Base Ticket: $" + String.format("%.2f", ticketPrice) + "]";
    }
}
