package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

public class FootballTeam implements Serializable {
    private static final long serialVersionUID = 1L;

    private String teamId;
    private String name;
    private String parish;
    private String homeGround;
    private String coach; // head coach name
    private boolean registrationStatus; // true = active, false = suspended
    private ArrayList<Player> players;
    private ArrayList<Coach> coaches;

    // Season stats
    private int wins;
    private int draws;
    private int losses;
    private int goalsFor;
    private int goalsAgainst;

    public FootballTeam(String teamId, String name, String parish, String homeGround,
                        String coach, boolean registrationStatus) {
        this.teamId = teamId;
        this.name = name;
        this.parish = parish;
        this.homeGround = homeGround;
        this.coach = coach;
        this.registrationStatus = registrationStatus;
        this.players = new ArrayList<Player>();
        this.coaches = new ArrayList<Coach>();
        this.wins = 0;
        this.draws = 0;
        this.losses = 0;
        this.goalsFor = 0;
        this.goalsAgainst = 0;
    }

    // Points: 3 for win, 1 for draw
    public int getPoints() {
        return (wins * 3) + draws;
    }

    public int getGoalDifference() {
        return goalsFor - goalsAgainst;
    }

    public int getMatchesPlayed() {
        return wins + draws + losses;
    }

    public void addCoach(Coach coach) {
        coaches.add(coach);
    }

    public boolean removeCoach(String coachId) {
        Iterator<Coach> it = coaches.iterator();
        while (it.hasNext()) {
            Coach c = it.next();
            if (c.getId().equals(coachId)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public Coach findCoachById(String coachId) {
        for (Coach c : coaches) {
            if (c.getId().equals(coachId)) return c;
        }
        return null;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    // Uses iterator to safely remove by player ID
    public boolean removePlayer(String playerId) {
        Iterator<Player> it = players.iterator();
        while (it.hasNext()) {
            Player p = it.next();
            if (p.getId().equals(playerId)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public Player findPlayerById(String playerId) {
        for (Player p : players) {
            if (p.getId().equals(playerId)) return p;
        }
        return null;
    }

    public void recordWin(int gf, int ga) {
        wins++;
        goalsFor += gf;
        goalsAgainst += ga;
    }

    public void recordDraw(int gf, int ga) {
        draws++;
        goalsFor += gf;
        goalsAgainst += ga;
    }

    public void recordLoss(int gf, int ga) {
        losses++;
        goalsFor += gf;
        goalsAgainst += ga;
    }

    public String getTeamId() { return teamId; }
    public void setTeamId(String teamId) { this.teamId = teamId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getParish() { return parish; }
    public void setParish(String parish) { this.parish = parish; }

    public String getHomeGround() { return homeGround; }
    public void setHomeGround(String homeGround) { this.homeGround = homeGround; }

    public String getCoach() { return coach; }
    public void setCoach(String coach) { this.coach = coach; }

    public ArrayList<Coach> getCoaches() { return coaches; }

    public boolean isRegistrationStatus() { return registrationStatus; }
    public void setRegistrationStatus(boolean registrationStatus) {
        this.registrationStatus = registrationStatus;
    }

    public ArrayList<Player> getPlayers() { return players; }

    public int getWins() { return wins; }
    public int getDraws() { return draws; }
    public int getLosses() { return losses; }
    public int getGoalsFor() { return goalsFor; }
    public int getGoalsAgainst() { return goalsAgainst; }

    @Override
    public String toString() {
        return "FootballTeam[" + teamId + " | " + name + " | " + parish + " | " + homeGround +
               " | Pts: " + getPoints() + " | W" + wins + " D" + draws + " L" + losses +
               " | GD: " + getGoalDifference() + " | Active: " + registrationStatus + "]";
    }
}
