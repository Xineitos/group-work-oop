import model.FootballLeague;
import ui.Menu;
import util.FileManager;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        FootballLeague league;

        if (FileManager.saveFileExists()) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Saved data found. Load it? (yes/no): ");
            String answer = sc.nextLine().trim();
            if (answer.equalsIgnoreCase("yes")) {
                try {
                    league = FileManager.load();
                    System.out.println("League data loaded successfully.");
                } catch (IOException | ClassNotFoundException e) {
                    System.out.println("Could not load saved data: " + e.getMessage());
                    System.out.println("Starting fresh.");
                    league = new FootballLeague("Kingston Premier Football League");
                }
            } else {
                league = new FootballLeague("Kingston Premier Football League");
            }
        } else {
            league = new FootballLeague("Kingston Premier Football League");
        }

        Menu menu = new Menu(league);
        menu.run();
    }
}
