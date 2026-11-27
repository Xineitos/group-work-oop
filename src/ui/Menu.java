package ui;

import model.Coach;
import model.Fixture;
import model.FootballLeague;
import model.FootballTeam;
import model.FoodItem;
import model.MatchOfficial;
import model.MatchResult;
import model.Merchandise;
import model.Player;
import model.Product;
import model.Stadium;
import model.StadiumShop;
import model.Ticket;
import model.Transaction;
import exception.CapacityExceededException;
import exception.KPFLException;
import exception.SchedulingConflictException;
import exception.UnregisteredTeamException;
import util.FileManager;
import util.ReportGenerator;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    private FootballLeague league;
    private Scanner scanner;

    public Menu(FootballLeague league) {
        this.league = league;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("Welcome to the " + league.getLeagueName() + " Management System");
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: teamMenu(); break;
                case 2: playerMenu(); break;
                case 3: coachMenu(); break;
                case 4: officialsMenu(); break;
                case 5: fixtureMenu(); break;
                case 6: resultsMenu(); break;
                case 7: stadiumMenu(); break;
                case 8: ticketMenu(); break;
                case 9: shopMenu(); break;
                case 10: reportsMenu(); break;
                case 11: searchMenu(); break;
                case 0:
                    saveAndExit();
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    // -------------------- Main Menu --------------------

    private void printMainMenu() {
        System.out.println("\n========================================");
        System.out.println("         KPFL MANAGEMENT SYSTEM         ");
        System.out.println("========================================");
        System.out.println(" 1. Team Management");
        System.out.println(" 2. Player Management");
        System.out.println(" 3. Coach Management");
        System.out.println(" 4. Match Officials");
        System.out.println(" 5. Fixture Scheduling");
        System.out.println(" 6. Match Results");
        System.out.println(" 7. Stadium Management");
        System.out.println(" 8. Ticket Sales");
        System.out.println(" 9. Stadium Shop");
        System.out.println("10. Reports");
        System.out.println("11. Search");
        System.out.println(" 0. Save & Exit");
        System.out.println("----------------------------------------");
    }

    // -------------------- Team Menu --------------------

    private void teamMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Team Management ---");
            System.out.println("1. Register team");
            System.out.println("2. View all teams");
            System.out.println("3. Update team details");
            System.out.println("4. Suspend team");
            System.out.println("5. Reinstate team");
            System.out.println("0. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1: registerTeam(); break;
                case 2: viewTeams(); break;
                case 3: updateTeam(); break;
                case 4: suspendTeam(); break;
                case 5: reinstateTeam(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void registerTeam() {
        System.out.print("Team name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Parish: ");
        String parish = scanner.nextLine().trim();
        System.out.print("Home ground: ");
        String homeGround = scanner.nextLine().trim();
        System.out.print("Head coach name: ");
        String coach = scanner.nextLine().trim();
        try {
            FootballTeam team = league.registerTeam(name, parish, homeGround, coach);
            System.out.println("Team registered: " + team);
        } catch (KPFLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void updateTeam() {
        System.out.print("Team ID to update: ");
        String id = scanner.nextLine().trim();
        FootballTeam team = league.findTeamById(id);
        if (team == null) { System.out.println("Team not found."); return; }

        System.out.println("Leave blank to keep current value.");
        System.out.print("New name [" + team.getName() + "]: ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) team.setName(name);

        System.out.print("New parish [" + team.getParish() + "]: ");
        String parish = scanner.nextLine().trim();
        if (!parish.isEmpty()) team.setParish(parish);

        System.out.print("New home ground [" + team.getHomeGround() + "]: ");
        String homeGround = scanner.nextLine().trim();
        if (!homeGround.isEmpty()) team.setHomeGround(homeGround);

        System.out.print("New head coach [" + team.getCoach() + "]: ");
        String coach = scanner.nextLine().trim();
        if (!coach.isEmpty()) team.setCoach(coach);

        System.out.println("Team updated: " + team);
    }

    private void viewTeams() {
        ArrayList<FootballTeam> teams = league.getTeams();
        if (teams.isEmpty()) { System.out.println("No teams registered."); return; }
        for (FootballTeam t : teams) {
            System.out.println(t);
        }
    }

    private void suspendTeam() {
        System.out.print("Enter team ID to suspend: ");
        String id = scanner.nextLine().trim();
        try {
            league.suspendTeam(id);
            System.out.println("Team suspended.");
        } catch (KPFLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void reinstateTeam() {
        System.out.print("Enter team ID to reinstate: ");
        String id = scanner.nextLine().trim();
        try {
            league.reinstateTeam(id);
            System.out.println("Team reinstated.");
        } catch (KPFLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // -------------------- Player Menu --------------------

    private void playerMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Player Management ---");
            System.out.println("1. Register player to team");
            System.out.println("2. View players on team");
            System.out.println("3. Update player goals");
            System.out.println("4. Toggle player active status");
            System.out.println("5. Remove player from team");
            System.out.println("0. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1: registerPlayer(); break;
                case 2: viewPlayersOnTeam(); break;
                case 3: updatePlayerGoals(); break;
                case 4: togglePlayerStatus(); break;
                case 5: removePlayer(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void registerPlayer() {
        System.out.print("Team ID: ");
        String teamId = scanner.nextLine().trim();
        System.out.print("Player name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Gender: ");
        String gender = scanner.nextLine().trim();
        int age = readInt("Age: ");
        System.out.print("Position: ");
        String position = scanner.nextLine().trim();
        int jersey = readInt("Jersey number: ");
        int goals = readInt("Goals (current season): ");
        System.out.print("Active (true/false): ");
        boolean active = Boolean.parseBoolean(scanner.nextLine().trim());

        try {
            Player p = league.registerPlayer(teamId, name, gender, age, position, jersey, goals, active);
            System.out.println("Player registered: " + p);
        } catch (KPFLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewPlayersOnTeam() {
        System.out.print("Team ID: ");
        String id = scanner.nextLine().trim();
        FootballTeam team = league.findTeamById(id);
        if (team == null) { System.out.println("Team not found."); return; }
        if (team.getPlayers().isEmpty()) { System.out.println("No players on this team."); return; }
        for (Player p : team.getPlayers()) {
            System.out.println(p);
        }
    }

    private void updatePlayerGoals() {
        System.out.print("Team ID: ");
        String teamId = scanner.nextLine().trim();
        FootballTeam team = league.findTeamById(teamId);
        if (team == null) { System.out.println("Team not found."); return; }

        System.out.print("Player ID: ");
        String playerId = scanner.nextLine().trim();
        Player player = team.findPlayerById(playerId);
        if (player == null) { System.out.println("Player not found."); return; }

        int goals = readInt("New goals total: ");
        player.setGoals(goals);
        System.out.println("Goals updated. " + player);
    }

    private void togglePlayerStatus() {
        System.out.print("Team ID: ");
        String teamId = scanner.nextLine().trim();
        FootballTeam team = league.findTeamById(teamId);
        if (team == null) { System.out.println("Team not found."); return; }

        System.out.print("Player ID: ");
        String playerId = scanner.nextLine().trim();
        Player player = team.findPlayerById(playerId);
        if (player == null) { System.out.println("Player not found."); return; }

        player.setActiveStatus(!player.isActiveStatus());
        System.out.println("Status toggled. Active: " + player.isActiveStatus());
    }

    private void removePlayer() {
        System.out.print("Team ID: ");
        String teamId = scanner.nextLine().trim();
        FootballTeam team = league.findTeamById(teamId);
        if (team == null) { System.out.println("Team not found."); return; }

        System.out.print("Player ID to remove: ");
        String playerId = scanner.nextLine().trim();
        if (team.removePlayer(playerId)) {
            System.out.println("Player removed.");
        } else {
            System.out.println("Player not found on this team.");
        }
    }

    // -------------------- Officials Menu --------------------

    private void officialsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Match Officials ---");
            System.out.println("1. Register official");
            System.out.println("2. View all officials");
            System.out.println("3. Toggle availability");
            System.out.println("0. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1: registerOfficial(); break;
                case 2: viewOfficials(); break;
                case 3: toggleOfficialAvailability(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void registerOfficial() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Gender: ");
        String gender = scanner.nextLine().trim();
        int age = readInt("Age: ");
        System.out.print("Role (e.g. Referee, Linesman): ");
        String role = scanner.nextLine().trim();
        System.out.print("Rank: ");
        String rank = scanner.nextLine().trim();
        MatchOfficial official = league.registerOfficial(name, gender, age, role, rank);
        System.out.println("Official registered: " + official);
    }

    private void viewOfficials() {
        ArrayList<MatchOfficial> officials = league.getOfficials();
        if (officials.isEmpty()) { System.out.println("No officials registered."); return; }
        for (MatchOfficial o : officials) {
            System.out.println(o);
        }
    }

    private void toggleOfficialAvailability() {
        System.out.print("Official ID: ");
        String id = scanner.nextLine().trim();
        MatchOfficial o = league.findOfficialById(id);
        if (o == null) { System.out.println("Official not found."); return; }
        o.setAvailability(!o.isAvailable());
        System.out.println("Availability toggled. Available: " + o.isAvailable());
    }

    // -------------------- Fixture Menu --------------------

    private void fixtureMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Fixture Scheduling ---");
            System.out.println("1. Schedule fixture");
            System.out.println("2. View all fixtures");
            System.out.println("3. Postpone fixture");
            System.out.println("0. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1: scheduleFixture(); break;
                case 2: viewFixtures(); break;
                case 3: postponeFixture(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void scheduleFixture() {
        System.out.print("Home team name: ");
        String home = scanner.nextLine().trim();
        System.out.print("Away team name: ");
        String away = scanner.nextLine().trim();
        System.out.print("Date (YYYY-MM-DD): ");
        String date = scanner.nextLine().trim();
        System.out.print("Time (HH:MM): ");
        String time = scanner.nextLine().trim();
        System.out.print("Venue: ");
        String venue = scanner.nextLine().trim();
        System.out.print("Referee ID (leave blank if none): ");
        String refId = scanner.nextLine().trim();

        try {
            Fixture f = league.scheduleFixture(home, away, date, time, venue, refId);
            System.out.println("Fixture scheduled: " + f);
        } catch (UnregisteredTeamException | SchedulingConflictException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewFixtures() {
        ArrayList<Fixture> fixtures = league.getFixtures();
        if (fixtures.isEmpty()) { System.out.println("No fixtures."); return; }
        for (Fixture f : fixtures) {
            System.out.println(f);
        }
    }

    private void postponeFixture() {
        System.out.print("Fixture ID to postpone: ");
        String id = scanner.nextLine().trim();
        for (Fixture f : league.getFixtures()) {
            if (f.getFixtureId().equals(id)) {
                f.setStatus("POSTPONED");
                System.out.println("Fixture postponed: " + f);
                return;
            }
        }
        System.out.println("Fixture not found.");
    }

    // -------------------- Results Menu --------------------

    private void resultsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Match Results ---");
            System.out.println("1. Record result");
            System.out.println("2. View all results");
            System.out.println("0. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1: recordResult(); break;
                case 2: viewResults(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void recordResult() {
        System.out.print("Fixture ID: ");
        String id = scanner.nextLine().trim();
        int homeScore = readInt("Home score: ");
        int awayScore = readInt("Away score: ");
        try {
            MatchResult result = league.recordResult(id, homeScore, awayScore);
            System.out.println("Result recorded: " + result);
        } catch (KPFLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewResults() {
        ArrayList<MatchResult> results = league.getResults();
        if (results.isEmpty()) { System.out.println("No results recorded."); return; }
        for (MatchResult r : results) {
            System.out.println(r);
        }
    }

    // -------------------- Stadium Menu --------------------

    private void stadiumMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Stadium Management ---");
            System.out.println("1. Add stadium");
            System.out.println("2. View all stadiums");
            System.out.println("0. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1: addStadium(); break;
                case 2: viewStadiums(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void addStadium() {
        System.out.print("Stadium ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Stadium name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Location: ");
        String location = scanner.nextLine().trim();
        int capacity = readInt("Seating capacity: ");
        System.out.print("Field condition (EXCELLENT/GOOD/FAIR/POOR): ");
        String condition = scanner.nextLine().trim();
        double price = readDouble("Base ticket price: ");

        Stadium stadium = new Stadium(id, name, location, capacity, condition, price);
        league.addStadium(stadium);
        System.out.println("Stadium added: " + stadium);
    }

    private void viewStadiums() {
        ArrayList<Stadium> stadiums = league.getStadiums();
        if (stadiums.isEmpty()) { System.out.println("No stadiums."); return; }
        for (Stadium s : stadiums) {
            System.out.println(s);
        }
    }

    // -------------------- Ticket Menu --------------------

    private void ticketMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Ticket Sales ---");
            System.out.println("1. Sell ticket");
            System.out.println("2. View all tickets");
            System.out.println("0. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1: sellTicket(); break;
                case 2: viewTickets(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void sellTicket() {
        System.out.print("Buyer name: ");
        String buyer = scanner.nextLine().trim();
        System.out.print("Seat type (VIP/REGULAR/CONCESSION): ");
        String seatType = scanner.nextLine().trim();
        System.out.print("Match info (e.g. FIX0001): ");
        String matchInfo = scanner.nextLine().trim();
        System.out.print("Stadium name: ");
        String stadiumName = scanner.nextLine().trim();

        try {
            Ticket ticket = league.sellTicket(buyer, seatType, matchInfo, stadiumName);
            System.out.printf("Ticket sold: %s%nFinal price: $%.2f%n", ticket, ticket.getFinalPrice());
        } catch (CapacityExceededException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewTickets() {
        ArrayList<Ticket> tickets = league.getTickets();
        if (tickets.isEmpty()) { System.out.println("No tickets sold."); return; }
        for (Ticket t : tickets) {
            System.out.println(t);
        }
    }

    // -------------------- Shop Menu --------------------

    private void shopMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Stadium Shop ---");
            System.out.println("1. Create shop");
            System.out.println("2. Add product to shop");
            System.out.println("3. View shop inventory");
            System.out.println("4. Process sale");
            System.out.println("5. Restock product");
            System.out.println("6. View transactions");
            System.out.println("0. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1: createShop(); break;
                case 2: addProductToShop(); break;
                case 3: viewShopInventory(); break;
                case 4: processSale(); break;
                case 5: restockProduct(); break;
                case 6: viewTransactions(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void createShop() {
        System.out.print("Shop ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Stadium name: ");
        String stadiumName = scanner.nextLine().trim();
        league.addShop(new StadiumShop(id, stadiumName));
        System.out.println("Shop created for " + stadiumName);
    }

    private StadiumShop selectShop() {
        ArrayList<StadiumShop> shops = league.getShops();
        if (shops.isEmpty()) { System.out.println("No shops created yet."); return null; }
        for (int i = 0; i < shops.size(); i++) {
            System.out.println((i + 1) + ". " + shops.get(i).getStadiumName());
        }
        int idx = readInt("Select shop number: ") - 1;
        if (idx < 0 || idx >= shops.size()) { System.out.println("Invalid selection."); return null; }
        return shops.get(idx);
    }

    private void addProductToShop() {
        StadiumShop shop = selectShop();
        if (shop == null) return;

        System.out.println("1. Merchandise  2. Food & Beverage");
        int type = readInt("Type: ");
        System.out.print("Product ID: ");
        String pid = scanner.nextLine().trim();
        System.out.print("Product name: ");
        String pname = scanner.nextLine().trim();
        double price = readDouble("Price (before GCT): ");
        int qty = readInt("Quantity in stock: ");
        System.out.print("Subtype (e.g. Jersey / Food): ");
        String subtype = scanner.nextLine().trim();

        Product product;
        if (type == 1) {
            product = new Merchandise(pid, pname, price, qty, subtype);
        } else {
            product = new FoodItem(pid, pname, price, qty, subtype);
        }
        shop.addProduct(product);
        System.out.println("Product added: " + product);
    }

    private void viewShopInventory() {
        StadiumShop shop = selectShop();
        if (shop == null) return;
        ArrayList<Product> inventory = shop.getInventory();
        if (inventory.isEmpty()) { System.out.println("No products in shop."); return; }
        for (Product p : inventory) {
            System.out.println(p);
        }
    }

    private void processSale() {
        StadiumShop shop = selectShop();
        if (shop == null) return;

        System.out.print("Buyer name: ");
        String buyer = scanner.nextLine().trim();

        ArrayList<Product> items = new ArrayList<Product>();
        ArrayList<Integer> quantities = new ArrayList<Integer>();

        while (true) {
            System.out.print("Product ID (or 'done' to finish): ");
            String pid = scanner.nextLine().trim();
            if (pid.equalsIgnoreCase("done")) break;

            Product p = shop.findProductById(pid);
            if (p == null) { System.out.println("Product not found."); continue; }

            int qty = readInt("Quantity: ");
            items.add(p);
            quantities.add(qty);
        }

        if (items.isEmpty()) { System.out.println("No items added."); return; }

        double payment = readDouble("Payment amount: ");

        try {
            Transaction t = shop.processSale(buyer, items, quantities, payment);
            System.out.printf("Sale complete! Total: $%.2f | Change: $%.2f%n",
                    t.getTotal(), t.getChange());
        } catch (KPFLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void restockProduct() {
        StadiumShop shop = selectShop();
        if (shop == null) return;
        System.out.print("Product ID: ");
        String pid = scanner.nextLine().trim();
        int amount = readInt("Amount to restock: ");
        try {
            shop.restockProduct(pid, amount);
            System.out.println("Restocked successfully.");
        } catch (KPFLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewTransactions() {
        StadiumShop shop = selectShop();
        if (shop == null) return;
        ArrayList<Transaction> txns = shop.getTransactions();
        if (txns.isEmpty()) { System.out.println("No transactions yet."); return; }
        for (Transaction t : txns) {
            System.out.println(t);
        }
        System.out.printf("Total Revenue: $%.2f%n", shop.getTotalRevenue());
    }

    // -------------------- Reports Menu --------------------

    private void reportsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Reports ---");
            System.out.println("1. League standings");
            System.out.println("2. Top scorers");
            System.out.println("3. Fixtures report");
            System.out.println("4. Results report");
            System.out.println("5. Ticket sales report");
            System.out.println("0. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1: System.out.println(ReportGenerator.generateStandingsReport(league)); break;
                case 2:
                    int n = readInt("Show top N scorers: ");
                    System.out.println(ReportGenerator.generateTopScorersReport(league, n));
                    break;
                case 3: System.out.println(ReportGenerator.generateFixturesReport(league)); break;
                case 4: System.out.println(ReportGenerator.generateResultsReport(league)); break;
                case 5: System.out.println(ReportGenerator.generateTicketSalesReport(league)); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    // -------------------- Coach Menu --------------------

    private void coachMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Coach Management ---");
            System.out.println("1. Add coach to team");
            System.out.println("2. View coaches on team");
            System.out.println("3. Remove coach from team");
            System.out.println("0. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1: addCoach(); break;
                case 2: viewCoaches(); break;
                case 3: removeCoach(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void addCoach() {
        System.out.print("Team ID: ");
        String teamId = scanner.nextLine().trim();
        System.out.print("Coach name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Gender: ");
        String gender = scanner.nextLine().trim();
        int age = readInt("Age: ");
        System.out.print("Qualification: ");
        String qualification = scanner.nextLine().trim();
        System.out.print("Coaching role (e.g. Head Coach, Assistant): ");
        String role = scanner.nextLine().trim();
        try {
            Coach coach = league.registerCoach(teamId, name, gender, age, qualification, role);
            System.out.println("Coach added: " + coach);
        } catch (KPFLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewCoaches() {
        System.out.print("Team ID: ");
        String teamId = scanner.nextLine().trim();
        FootballTeam team = league.findTeamById(teamId);
        if (team == null) { System.out.println("Team not found."); return; }
        if (team.getCoaches().isEmpty()) { System.out.println("No coaches on this team."); return; }
        for (Coach c : team.getCoaches()) {
            System.out.println(c);
        }
    }

    private void removeCoach() {
        System.out.print("Team ID: ");
        String teamId = scanner.nextLine().trim();
        System.out.print("Coach ID to remove: ");
        String coachId = scanner.nextLine().trim();
        try {
            if (league.removeCoachFromTeam(teamId, coachId)) {
                System.out.println("Coach removed.");
            } else {
                System.out.println("Coach not found on this team.");
            }
        } catch (KPFLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // -------------------- Search Menu --------------------

    private void searchMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Search ---");
            System.out.println("1. Search team by name");
            System.out.println("2. Search player by name");
            System.out.println("3. Search official by name");
            System.out.println("0. Back");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1: searchTeam(); break;
                case 2: searchPlayer(); break;
                case 3: searchOfficial(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void searchTeam() {
        System.out.print("Enter team name (partial match): ");
        String query = scanner.nextLine().trim().toLowerCase();
        boolean found = false;
        for (FootballTeam t : league.getTeams()) {
            if (t.getName().toLowerCase().contains(query)) {
                System.out.println(t);
                found = true;
            }
        }
        if (!found) System.out.println("No teams found matching: " + query);
    }

    private void searchPlayer() {
        System.out.print("Enter player name (partial match): ");
        String query = scanner.nextLine().trim().toLowerCase();
        boolean found = false;
        for (FootballTeam t : league.getTeams()) {
            for (Player p : t.getPlayers()) {
                if (p.getName().toLowerCase().contains(query)) {
                    System.out.println(p + " [Team: " + t.getName() + "]");
                    found = true;
                }
            }
        }
        if (!found) System.out.println("No players found matching: " + query);
    }

    private void searchOfficial() {
        System.out.print("Enter official name (partial match): ");
        String query = scanner.nextLine().trim().toLowerCase();
        boolean found = false;
        for (MatchOfficial o : league.getOfficials()) {
            if (o.getName().toLowerCase().contains(query)) {
                System.out.println(o);
                found = true;
            }
        }
        if (!found) System.out.println("No officials found matching: " + query);
    }

    // -------------------- Save & Exit --------------------

    private void saveAndExit() {
        try {
            FileManager.save(league);
            System.out.println("League data saved. Goodbye!");
        } catch (IOException e) {
            System.out.println("Warning: could not save data. " + e.getMessage());
        }
    }

    // -------------------- Input Helpers --------------------

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
