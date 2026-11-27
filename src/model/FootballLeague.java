package model;

import exception.InvalidAgeException;
import exception.SchedulingConflictException;
import exception.CapacityExceededException;
import exception.UnregisteredTeamException;
import exception.InvalidScoreException;
import exception.KPFLException;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class FootballLeague implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final int MINIMUM_PLAYER_AGE = 16;

    private String leagueName;
    private ArrayList<FootballTeam> teams;
    private ArrayList<Fixture> fixtures;
    private ArrayList<MatchResult> results;
    private ArrayList<MatchOfficial> officials;
    private ArrayList<Stadium> stadiums;
    private ArrayList<Ticket> tickets;
    private ArrayList<StadiumShop> shops;

    private int nextTeamNumber;
    private int nextFixtureNumber;
    private int nextOfficialNumber;
    private int nextTicketNumber;
    private int nextCoachNumber;

    public FootballLeague(String leagueName) {
        this.leagueName = leagueName;
        this.teams = new ArrayList<FootballTeam>();
        this.fixtures = new ArrayList<Fixture>();
        this.results = new ArrayList<MatchResult>();
        this.officials = new ArrayList<MatchOfficial>();
        this.stadiums = new ArrayList<Stadium>();
        this.tickets = new ArrayList<Ticket>();
        this.shops = new ArrayList<StadiumShop>();
        this.nextTeamNumber = 1;
        this.nextFixtureNumber = 1;
        this.nextOfficialNumber = 1;
        this.nextTicketNumber = 1;
        this.nextCoachNumber = 1;
    }

    // -------------------- Teams --------------------

    public FootballTeam registerTeam(String name, String parish, String homeGround, String coach)
            throws KPFLException {
        for (FootballTeam t : teams) {
            if (t.getName().equalsIgnoreCase(name)) {
                throw new KPFLException("Team already registered: " + name);
            }
        }
        String id = "TEAM" + String.format("%03d", nextTeamNumber++);
        FootballTeam team = new FootballTeam(id, name, parish, homeGround, coach, true);
        teams.add(team);
        return team;
    }

    public FootballTeam findTeamByName(String name) {
        for (FootballTeam t : teams) {
            if (t.getName().equalsIgnoreCase(name)) return t;
        }
        return null;
    }

    public FootballTeam findTeamById(String id) {
        for (FootballTeam t : teams) {
            if (t.getTeamId().equalsIgnoreCase(id)) return t;
        }
        return null;
    }

    public void suspendTeam(String teamId) throws KPFLException {
        FootballTeam team = findTeamById(teamId);
        if (team == null) throw new KPFLException("Team not found: " + teamId);
        team.setRegistrationStatus(false);
    }

    public void reinstateTeam(String teamId) throws KPFLException {
        FootballTeam team = findTeamById(teamId);
        if (team == null) throw new KPFLException("Team not found: " + teamId);
        team.setRegistrationStatus(true);
    }

    // -------------------- Players --------------------

    public Player registerPlayer(String teamId, String name, String gender, int age,
                                 String position, int jerseyNumber, int goals, boolean active)
            throws KPFLException {
        if (age < MINIMUM_PLAYER_AGE) {
            throw new InvalidAgeException("Player must be at least " + MINIMUM_PLAYER_AGE +
                                          " years old. Provided age: " + age);
        }
        FootballTeam team = findTeamById(teamId);
        if (team == null) throw new KPFLException("Team not found: " + teamId);

        String playerId = "PLR" + String.format("%04d", getNextPlayerNumber());
        Player player = new Player(playerId, name, gender, age, position, jerseyNumber, goals, active);
        team.addPlayer(player);
        return player;
    }

    // Counts all players across all teams to generate a unique ID
    private int getNextPlayerNumber() {
        int count = 0;
        for (FootballTeam t : teams) {
            count += t.getPlayers().size();
        }
        return count + 1;
    }

    // -------------------- Coaches --------------------

    public Coach registerCoach(String teamId, String name, String gender, int age,
                               String qualification, String coachingRole)
            throws KPFLException {
        FootballTeam team = findTeamById(teamId);
        if (team == null) throw new KPFLException("Team not found: " + teamId);
        String coachId = "COA" + String.format("%03d", nextCoachNumber++);
        Coach coach = new Coach(coachId, name, gender, age, qualification, coachingRole, team.getName());
        team.addCoach(coach);
        return coach;
    }

    public boolean removeCoachFromTeam(String teamId, String coachId) throws KPFLException {
        FootballTeam team = findTeamById(teamId);
        if (team == null) throw new KPFLException("Team not found: " + teamId);
        return team.removeCoach(coachId);
    }

    // -------------------- Officials --------------------

    public MatchOfficial registerOfficial(String name, String gender, int age,
                                          String officiatingRole, String rank) {
        String id = "REF" + String.format("%03d", nextOfficialNumber++);
        MatchOfficial official = new MatchOfficial(id, name, gender, age, officiatingRole, rank, true);
        officials.add(official);
        return official;
    }

    public MatchOfficial findOfficialById(String id) {
        for (MatchOfficial o : officials) {
            if (o.getId().equals(id)) return o;
        }
        return null;
    }

    // -------------------- Stadiums --------------------

    public void addStadium(Stadium stadium) {
        stadiums.add(stadium);
    }

    public Stadium findStadiumByName(String name) {
        for (Stadium s : stadiums) {
            if (s.getStadiumName().equalsIgnoreCase(name)) return s;
        }
        return null;
    }

    // -------------------- Fixtures --------------------

    public Fixture scheduleFixture(String homeTeamName, String awayTeamName,
                                   String date, String time, String venue, String refereeId)
            throws UnregisteredTeamException, SchedulingConflictException {

        FootballTeam home = findTeamByName(homeTeamName);
        FootballTeam away = findTeamByName(awayTeamName);

        if (home == null || !home.isRegistrationStatus()) {
            throw new UnregisteredTeamException("Home team is not registered/active: " + homeTeamName);
        }
        if (away == null || !away.isRegistrationStatus()) {
            throw new UnregisteredTeamException("Away team is not registered/active: " + awayTeamName);
        }

        // Check for scheduling conflicts: same team or same referee at same date+time
        for (Fixture f : fixtures) {
            if (f.getStatus().equals("POSTPONED")) continue;
            if (f.getDate().equals(date) && f.getTime().equals(time)) {
                if (f.getHomeTeamName().equalsIgnoreCase(homeTeamName) ||
                    f.getAwayTeamName().equalsIgnoreCase(homeTeamName) ||
                    f.getHomeTeamName().equalsIgnoreCase(awayTeamName) ||
                    f.getAwayTeamName().equalsIgnoreCase(awayTeamName)) {
                    throw new SchedulingConflictException("Team already has a fixture on " + date + " at " + time);
                }
                if (!refereeId.isEmpty() && f.getRefereeId().equals(refereeId)) {
                    throw new SchedulingConflictException("Referee " + refereeId +
                                                          " is already assigned at " + date + " " + time);
                }
            }
        }

        String fixtureId = "FIX" + String.format("%04d", nextFixtureNumber++);
        Fixture fixture = new Fixture(fixtureId, homeTeamName, awayTeamName,
                                      date, time, venue, refereeId, "SCHEDULED");
        fixtures.add(fixture);
        return fixture;
    }

    // -------------------- Match Results --------------------

    public MatchResult recordResult(String fixtureId, int homeScore, int awayScore)
            throws KPFLException {

        if (homeScore < 0 || awayScore < 0) {
            throw new InvalidScoreException("Scores cannot be negative.");
        }

        Fixture fixture = null;
        for (Fixture f : fixtures) {
            if (f.getFixtureId().equals(fixtureId)) {
                fixture = f;
                break;
            }
        }
        if (fixture == null) throw new KPFLException("Fixture not found: " + fixtureId);
        if (fixture.getStatus().equals("COMPLETED")) {
            throw new KPFLException("Fixture already completed: " + fixtureId);
        }

        FootballTeam home = findTeamByName(fixture.getHomeTeamName());
        FootballTeam away = findTeamByName(fixture.getAwayTeamName());

        if (homeScore > awayScore) {
            home.recordWin(homeScore, awayScore);
            away.recordLoss(awayScore, homeScore);
        } else if (awayScore > homeScore) {
            away.recordWin(awayScore, homeScore);
            home.recordLoss(homeScore, awayScore);
        } else {
            home.recordDraw(homeScore, awayScore);
            away.recordDraw(awayScore, homeScore);
        }

        fixture.setStatus("COMPLETED");

        MatchResult result = new MatchResult(fixture.getHomeTeamName(), homeScore,
                                             fixture.getAwayTeamName(), awayScore);
        results.add(result);
        return result;
    }

    // -------------------- Standings --------------------

    // Sorted: points desc -> goal diff desc -> goals for desc -> name A-Z
    public ArrayList<FootballTeam> getStandings() {
        ArrayList<FootballTeam> sorted = new ArrayList<FootballTeam>(teams);
        Collections.sort(sorted, new Comparator<FootballTeam>() {
            public int compare(FootballTeam a, FootballTeam b) {
                if (b.getPoints() != a.getPoints()) return b.getPoints() - a.getPoints();
                if (b.getGoalDifference() != a.getGoalDifference()) {
                    return b.getGoalDifference() - a.getGoalDifference();
                }
                if (b.getGoalsFor() != a.getGoalsFor()) return b.getGoalsFor() - a.getGoalsFor();
                return a.getName().compareTo(b.getName());
            }
        });
        return sorted;
    }

    // -------------------- Tickets --------------------

    // Sells one ticket per call; check capacity before selling
    public Ticket sellTicket(String buyerName, String seatType,
                             String matchInfo, String stadiumName)
            throws CapacityExceededException {

        Stadium stadium = findStadiumByName(stadiumName);
        if (stadium != null) {
            int soldForMatch = 0;
            for (Ticket t : tickets) {
                if (t.getMatchInfo().equals(matchInfo)) soldForMatch++;
            }
            if (soldForMatch + 1 > stadium.getSeatingCapacity()) {
                throw new CapacityExceededException("Stadium is at full capacity (" +
                        stadium.getSeatingCapacity() + ") for match: " + matchInfo);
            }
        }

        String ticketId = "TKT" + String.format("%05d", nextTicketNumber++);
        double basePrice = (stadium != null) ? stadium.getTicketPrice() : 50.0;
        Ticket ticket = new Ticket(ticketId, seatType, buyerName, matchInfo, basePrice);
        tickets.add(ticket);
        return ticket;
    }

    // -------------------- Getters --------------------

    // -------------------- Shops --------------------

    public void addShop(StadiumShop shop) {
        shops.add(shop);
    }

    public ArrayList<StadiumShop> getShops() { return shops; }

    public StadiumShop findShopById(String shopId) {
        for (StadiumShop s : shops) {
            if (s.getShopId().equals(shopId)) return s;
        }
        return null;
    }

    // -------------------- Getters --------------------

    public String getLeagueName() { return leagueName; }
    public ArrayList<FootballTeam> getTeams() { return teams; }
    public ArrayList<Fixture> getFixtures() { return fixtures; }
    public ArrayList<MatchResult> getResults() { return results; }
    public ArrayList<MatchOfficial> getOfficials() { return officials; }
    public ArrayList<Stadium> getStadiums() { return stadiums; }
    public ArrayList<Ticket> getTickets() { return tickets; }

    @Override
    public String toString() {
        return "FootballLeague[" + leagueName + " | Teams: " + teams.size() +
               " | Fixtures: " + fixtures.size() + " | Results: " + results.size() + "]";
    }
}
