package main;

import java.util.Scanner;

import operations.UserOperations;
import operations.SportOperations;
import operations.VenueOperations;
import operations.TeamOperations;
import operations.PlayerOperations;
import operations.TournamentOperations;
import operations.RegistrationOperations;
import operations.MatchOperations;
import operations.ScoreOperations;
import operations.LeaderboardOperations;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserOperations user = new UserOperations();
        SportOperations sport = new SportOperations();
        VenueOperations venue = new VenueOperations();
        TeamOperations team = new TeamOperations();
        PlayerOperations player = new PlayerOperations();
        TournamentOperations tournament = new TournamentOperations();
        RegistrationOperations registrations = new RegistrationOperations();
        MatchOperations match = new MatchOperations();
        ScoreOperations score = new ScoreOperations();
        LeaderboardOperations leaderboard = new LeaderboardOperations();

        while (true) {

            System.out.println("\n====================================================");
            System.out.println("        COLLEGE SPORTS TOURNAMENT HUB");
            System.out.println("====================================================");
            System.out.println("1. User Management");
            System.out.println("2. Sport Management");
            System.out.println("3. Venue Management");
            System.out.println("4. Team Management");
            System.out.println("5. Player Management");
            System.out.println("6. Tournament Management");
            System.out.println("7. Tournament registrations");
            System.out.println("8. Match Management");
            System.out.println("9. Score Management");
            System.out.println("10. Leaderboard");
            System.out.println("0. Exit");
            System.out.println("====================================================");
            System.out.print("Enter Choice : ");

            while (!sc.hasNextInt()) {

                System.out.print("Invalid Choice. Enter Again : ");
                sc.next();

            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    user.userMenu();
                    break;

                case 2:
                    sport.sportMenu();
                    break;

                case 3:
                    venue.venueMenu();
                    break;

                case 4:
                    team.teamMenu();
                    break;

                case 5:
                    player.playerMenu();
                    break;

                case 6:
                    // ⚠️ Method name check below
                    tournament.tournamentMenu();
                    break;

                case 7:
                    registrations.registrationMenu();
                    break;

                case 8:
                    match.matchMenu();
                    break;

                case 9:
                    score.scoreMenu();
                    break;

                case 10:
                    leaderboard.leaderboardMenu();
                    break;

                case 0:

                    System.out.println("\n====================================================");
                    System.out.println("Thank You For Using");
                    System.out.println("College Sports Tournament Hub");
                    System.out.println("====================================================");

                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice.");

            }

        }

    }

}