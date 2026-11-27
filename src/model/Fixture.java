package model;

import java.io.Serializable;

public class Fixture implements Serializable {
    private static final long serialVersionUID = 1L;

    private String fixtureId;
    private String homeTeamName;
    private String awayTeamName;
    private String date;         // stored as "YYYY-MM-DD"
    private String time;         // stored as "HH:MM"
    private String venue;
    private String refereeId;
    private String status;       // SCHEDULED, COMPLETED, POSTPONED

    public Fixture(String fixtureId, String homeTeamName, String awayTeamName,
                   String date, String time, String venue,
                   String refereeId, String status) {
        this.fixtureId = fixtureId;
        this.homeTeamName = homeTeamName;
        this.awayTeamName = awayTeamName;
        this.date = date;
        this.time = time;
        this.venue = venue;
        this.refereeId = refereeId;
        this.status = status;
    }

    public String getFixtureId() { return fixtureId; }
    public void setFixtureId(String fixtureId) { this.fixtureId = fixtureId; }

    public String getHomeTeamName() { return homeTeamName; }
    public void setHomeTeamName(String homeTeamName) { this.homeTeamName = homeTeamName; }

    public String getAwayTeamName() { return awayTeamName; }
    public void setAwayTeamName(String awayTeamName) { this.awayTeamName = awayTeamName; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public String getRefereeId() { return refereeId; }
    public void setRefereeId(String refereeId) { this.refereeId = refereeId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Fixture[" + fixtureId + " | " + homeTeamName + " vs " + awayTeamName +
               " | " + date + " " + time + " @ " + venue + " | " + status + "]";
    }
}
