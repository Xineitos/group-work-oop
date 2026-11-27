package model;

import java.io.Serializable;

public class Player extends Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private String position;
    private int jerseyNumber;
    private int goals;
    private boolean activeStatus;

    public Player(String id, String name, String gender, int age,
                  String position, int jerseyNumber, int goals, boolean activeStatus) {
        super(id, name, gender, age);
        this.position = position;
        this.jerseyNumber = jerseyNumber;
        this.goals = goals;
        this.activeStatus = activeStatus;
    }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public int getJerseyNumber() { return jerseyNumber; }
    public void setJerseyNumber(int jerseyNumber) { this.jerseyNumber = jerseyNumber; }

    public int getGoals() { return goals; }
    public void setGoals(int goals) { this.goals = goals; }

    public boolean isActiveStatus() { return activeStatus; }
    public void setActiveStatus(boolean activeStatus) { this.activeStatus = activeStatus; }

    @Override
    public String getRole() { return "Player"; }

    @Override
    public String toString() {
        return "Player[" + getId() + " | " + getName() + " | " + position +
               " | #" + jerseyNumber + " | Goals: " + goals + " | Active: " + activeStatus + "]";
    }
}
