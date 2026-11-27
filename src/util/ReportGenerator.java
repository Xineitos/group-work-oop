package util;

import model.FootballLeague;
import model.FootballTeam;
import model.Fixture;
import model.MatchResult;
import model.Player;
import model.Ticket;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ReportGenerator {

    // Helper to pair a player with their team name for sorting
    private static class Entry {
        Player player;
        String teamName;

        Entry(Player p, String t) {
            player = p;
            teamName = t;
        }
    }

    // League standings table
    public static String generateStandingsReport(FootballLeague league) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== LEAGUE STANDINGS: ").append(league.getLeagueName()).append(" =====\n");
        sb.append(String.format("%-4s %-20s %3s %3s %3s %3s %3s %3s %4s\n",
                "Pos", "Team", "P", "W", "D", "L", "GF", "GA", "Pts"));
        sb.append("-------------------------------------------------------\n");

        ArrayList<FootballTeam> standings = league.getStandings();
        for (int i = 0; i < standings.size(); i++) {
            FootballTeam t = standings.get(i);
            sb.append(String.format("%-4d %-20s %3d %3d %3d %3d %3d %3d %4d\n",
                    i + 1,
                    t.getName(),
                    t.getMatchesPlayed(),
                    t.getWins(),
                    t.getDraws(),
                    t.getLosses(),
                    t.getGoalsFor(),
                    t.getGoalsAgainst(),
                    t.getPoints()));
        }
        return sb.toString();
    }

    // Top scorers across all teams, sorted by goals descending
    public static String generateTopScorersReport(FootballLeague league, int topN) {
        ArrayList<Entry> entries = new ArrayList<Entry>();

        for (FootballTeam team : league.getTeams()) {
            for (Player p : team.getPlayers()) {
                entries.add(new Entry(p, team.getName()));
            }
        }

        Collections.sort(entries, new Comparator<Entry>() {
            public int compare(Entry a, Entry b) {
                return b.player.getGoals() - a.player.getGoals();
            }
        });

        StringBuilder sb = new StringBuilder();
        sb.append("===== TOP ").append(topN).append(" SCORERS =====\n");
        sb.append(String.format("%-4s %-20s %-15s %6s\n", "Rank", "Player", "Team", "Goals"));
        sb.append("---------------------------------------------------\n");

        int limit = Math.min(topN, entries.size());
        for (int i = 0; i < limit; i++) {
            Entry e = entries.get(i);
            sb.append(String.format("%-4d %-20s %-15s %6d\n",
                    i + 1,
                    e.player.getName(),
                    e.teamName,
                    e.player.getGoals()));
        }
        return sb.toString();
    }

    // All scheduled and completed fixtures
    public static String generateFixturesReport(FootballLeague league) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== FIXTURES REPORT =====\n");
        for (Fixture f : league.getFixtures()) {
            sb.append(f.toString()).append("\n");
        }
        if (league.getFixtures().isEmpty()) sb.append("No fixtures scheduled.\n");
        return sb.toString();
    }

    // All recorded match results
    public static String generateResultsReport(FootballLeague league) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== MATCH RESULTS =====\n");
        for (MatchResult r : league.getResults()) {
            sb.append(r.toString()).append("\n");
        }
        if (league.getResults().isEmpty()) sb.append("No results recorded.\n");
        return sb.toString();
    }

    // Ticket sales summary per match
    public static String generateTicketSalesReport(FootballLeague league) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== TICKET SALES REPORT =====\n");
        double totalRevenue = 0.0;
        for (Ticket t : league.getTickets()) {
            sb.append(t.toString()).append("\n");
            totalRevenue += t.getFinalPrice();
        }
        sb.append(String.format("Total Ticket Revenue: $%.2f%n", totalRevenue));
        return sb.toString();
    }
}
