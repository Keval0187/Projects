package operations;

import database.DBConnection;
import datastructure.DataStructure;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class LeaderboardOperations {
    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;
    private Scanner sc;
    private DataStructure ds;

    public LeaderboardOperations() {
        conn = DBConnection.getConnection();
        sc = new Scanner(System.in);
        ds = new DataStructure();
    }

    // =========================================================
    // LEADERBOARD MENU
    // =========================================================

    public void leaderboardMenu() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("             LEADERBOARD MANAGEMENT");
            System.out.println("========================================================");
            System.out.println("1. Generate Leaderboard");
            System.out.println("2. View Leaderboard");
            System.out.println("3. Search Team Standing");
            System.out.println("4. Reset Leaderboard");
            System.out.println("5. Back");
            System.out.println("========================================================");
            System.out.print("Enter Choice : ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid Choice : ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    generateLeaderboard();
                    break;
                case 2:
                    viewLeaderboard();
                    break;
                case 3:
                    searchTeamStanding();
                    break;
                case 4:
                    resetLeaderboard();
                    break;
                case 5:
                    System.out.println("Returning To Main Menu...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 5);
    }

    // =========================================================
    // VALIDATIONS
    // =========================================================

    private int validateTournamentID() {
        while (true) {
            System.out.print("Enter Tournament ID : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Tournament ID : ");
                sc.next();
            }
            int tournamentID = sc.nextInt();
            sc.nextLine();

            try {
                ps = conn.prepareStatement("SELECT TournamentID FROM tournaments WHERE TournamentID=?");
                ps.setInt(1, tournamentID);
                rs = ps.executeQuery();

                if (rs.next()) {
                    return tournamentID;
                }
                System.out.println("Tournament Not Found.");
            } catch (SQLException e) {
                System.out.println("Database Error : " + e.getMessage());
            }
        }
    }

    private int validateTeamID() {
        while (true) {
            System.out.print("Enter Team ID : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Team ID : ");
                sc.next();
            }
            int teamID = sc.nextInt();
            sc.nextLine();

            try {
                ps = conn.prepareStatement("SELECT TeamID FROM teamss WHERE TeamID=?");
                ps.setInt(1, teamID);
                rs = ps.executeQuery();

                if (rs.next()) {
                    return teamID;
                }
                System.out.println("Team Not Found.");
            } catch (SQLException e) {
                System.out.println("Database Error : " + e.getMessage());
            }
        }
    }

    // =========================================================
    // CRUD METHODS
    // =========================================================

    private void generateLeaderboard() {
        try {
            System.out.println("\n========================================================");
            System.out.println("            GENERATE LEADERBOARD");
            System.out.println("========================================================");

            int tournamentID = validateTournamentID();

            ps = conn.prepareStatement("DELETE FROM leaderboard WHERE TournamentID=?");
            ps.setInt(1, tournamentID);
            ps.executeUpdate();

            ps = conn.prepareStatement("SELECT TeamID FROM registrations\n" +
                    "WHERE TournamentID=? AND Status='Approved'");
            ps.setInt(1, tournamentID);
            rs = ps.executeQuery();
            int total = 0;

            while (rs.next()) {
                int teamID = rs.getInt("TeamID");
                PreparedStatement insert = conn.prepareStatement(
                        "INSERT INTO leaderboard (TournamentID, TeamID, MatchesPlayed, Wins, Losses, Draws, Points, NetRunRate, GoalDifference, Position) VALUES (?,?,?,?,?,?,?,?,?,?)"
                );

                insert.setInt(1, tournamentID);
                insert.setInt(2, teamID);
                insert.setInt(3, 0);
                insert.setInt(4, 0);
                insert.setInt(5, 0);
                insert.setInt(6, 0);
                insert.setInt(7, 0);
                insert.setDouble(8, 0.00);
                insert.setInt(9, 0);
                insert.setNull(10, java.sql.Types.INTEGER);

                insert.executeUpdate();
                insert.close();
                total++;
            }

            System.out.println("\nLeaderboard Generated Successfully.");
            System.out.println("Teams Added : " + total);
            updateLeaderboardRanks(tournamentID);
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void viewLeaderboard() {
        try {
            int tournamentID = validateTournamentID();

            ps = conn.prepareStatement(
                    "SELECT l.Position, tm.TeamName, l.MatchesPlayed, l.Wins, l.Losses, l.Draws, l.Points, l.NetRunRate, l.GoalDifference " +
                            "FROM leaderboard l INNER JOIN teams tm ON l.TeamID = tm.TeamID WHERE l.TournamentID=? ORDER BY l.Position"
            );
            ps.setInt(1, tournamentID);
            rs = ps.executeQuery();
            boolean found = false;

            System.out.println("\n========================================================================================================================");
            System.out.printf("%-5s %-30s %-5s %-5s %-5s %-5s %-7s %-8s %-8s%n", "Pos", "Team", "P", "W", "L", "D", "Points", "NRR", "GD");
            System.out.println("========================================================================================================================");

            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-30s %-5d %-5d %-5d %-5d %-7d %-8.2f %-8d%n",
                        rs.getInt("Position"),
                        rs.getString("TeamName"),
                        rs.getInt("MatchesPlayed"),
                        rs.getInt("Wins"),
                        rs.getInt("Losses"),
                        rs.getInt("Draws"),
                        rs.getInt("Points"),
                        rs.getDouble("NetRunRate"),
                        rs.getInt("GoalDifference"));
            }

            if (!found) {
                System.out.println("No Leaderboard Data Found.");
            }
            System.out.println("========================================================================================================================");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void searchTeamStanding() {
        try {
            int tournamentID = validateTournamentID();
            System.out.print("Enter Team Name : ");
            String team = sc.nextLine();

            ps = conn.prepareStatement(
                    "SELECT l.Position, tm.TeamName, l.MatchesPlayed, l.Wins, l.Losses, l.Draws, l.Points, l.NetRunRate, l.GoalDifference " +
                            "FROM leaderboard l INNER JOIN teams tm ON l.TeamID = tm.TeamID WHERE l.TournamentID=? AND tm.TeamName LIKE ?"
            );
            ps.setInt(1, tournamentID);
            ps.setString(2, "%" + team + "%");
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Team Not Found In Leaderboard.");
                return;
            }

            System.out.println("\n========================================================");
            System.out.println("               TEAM STANDING");
            System.out.println("========================================================");
            System.out.println("Position          : " + rs.getInt("Position"));
            System.out.println("Team              : " + rs.getString("TeamName"));
            System.out.println("Matches Played    : " + rs.getInt("MatchesPlayed"));
            System.out.println("Wins              : " + rs.getInt("Wins"));
            System.out.println("Losses            : " + rs.getInt("Losses"));
            System.out.println("Draws             : " + rs.getInt("Draws"));
            System.out.println("Points            : " + rs.getInt("Points"));
            System.out.println("Net Run Rate      : " + rs.getDouble("NetRunRate"));
            System.out.println("Goal Difference   : " + rs.getInt("GoalDifference"));
            System.out.println("========================================================");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void resetLeaderboard() {
        try {
            System.out.println("\n========================================================");
            System.out.println("               RESET LEADERBOARD");
            System.out.println("========================================================");

            int tournamentID = validateTournamentID();
            System.out.print("Are You Sure? (Y/N) : ");
            String confirm = sc.nextLine();

            if (!confirm.equalsIgnoreCase("Y")) {
                System.out.println("Reset Cancelled.");
                return;
            }

            ps = conn.prepareStatement("DELETE FROM leaderboard WHERE TournamentID=?");
            ps.setInt(1, tournamentID);
            int rows = ps.executeUpdate();

            System.out.println("\nLeaderboard Reset Successfully.");
            System.out.println("Rows Deleted : " + rows);
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void updateLeaderboardRanks(int tournamentID) {
        try {
            PreparedStatement select = conn.prepareStatement(
                    "SELECT LeaderboardID FROM leaderboard WHERE TournamentID=? ORDER BY Points DESC, NetRunRate DESC, GoalDifference DESC, Wins DESC"
            );
            select.setInt(1, tournamentID);
            ResultSet result = select.executeQuery();
            int position = 1;

            while (result.next()) {
                PreparedStatement update = conn.prepareStatement("UPDATE leaderboard SET Position=? WHERE LeaderboardID=?");
                update.setInt(1, position++);
                update.setInt(2, result.getInt("LeaderboardID"));
                update.executeUpdate();
                update.close();
            }

            result.close();
            select.close();
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
    }

    private void closeResources() {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
    }
}