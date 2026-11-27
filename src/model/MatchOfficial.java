package model;

import java.io.Serializable;

public class MatchOfficial extends Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private String officiatingRole;
    private String rank;
    private boolean availability;

    public MatchOfficial(String id, String name, String gender, int age,
                         String officiatingRole, String rank, boolean availability) {
        super(id, name, gender, age);
        this.officiatingRole = officiatingRole;
        this.rank = rank;
        this.availability = availability;
    }

    public String getOfficiatingRole() { return officiatingRole; }
    public void setOfficiatingRole(String officiatingRole) { this.officiatingRole = officiatingRole; }

    public String getRank() { return rank; }
    public void setRank(String rank) { this.rank = rank; }

    public boolean isAvailable() { return availability; }
    public void setAvailability(boolean availability) { this.availability = availability; }

    @Override
    public String getRole() { return "Match Official"; }

    @Override
    public String toString() {
        return "MatchOfficial[" + getId() + " | " + getName() + " | " + officiatingRole +
               " | Rank: " + rank + " | Available: " + availability + "]";
    }
}
