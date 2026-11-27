package model;

import java.io.Serializable;

public class MatchResult implements Serializable {
    private static final long serialVersionUID = 1L;

    private String homeTeamName;
    private int homeScore;
    private String awayTeamName;
    private int awayScore;

    public MatchResult(String homeTeamName, int homeScore, String awayTeamName, int awayScore) {
        this.homeTeamName = homeTeamName;
        this.homeScore = homeScore;
        this.awayTeamName = awayTeamName;
        this.awayScore = awayScore;
    }

    // Returns the winning team name, or "Draw" if scores are equal
    public String getWinner() {
        if (homeScore > awayScore) return homeTeamName;
        if (awayScore > homeScore) return awayTeamName;
        return "Draw";
    }

    public String getHomeTeamName() { return homeTeamName; }
    public int getHomeScore() { return homeScore; }
    public String getAwayTeamName() { return awayTeamName; }
    public int getAwayScore() { return awayScore; }

    @Override
    public String toString() {
        return homeTeamName + " " + homeScore + " - " + awayScore + " " + awayTeamName +
               " (Winner: " + getWinner() + ")";
    }
}
