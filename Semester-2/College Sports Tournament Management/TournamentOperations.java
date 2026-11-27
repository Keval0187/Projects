package operations;

import database.DBConnection;
import datastructure.DataStructure;
import entity.Tournament;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class TournamentOperations {
    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;
    private Scanner sc;
    private DataStructure ds;

    public TournamentOperations() {
        conn = DBConnection.getConnection();
        sc = new Scanner(System.in);
        ds = new DataStructure();
    }

    // =========================================================
    // TOURNAMENT MENU
    // =========================================================

    public void tournamentMenu() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("              TOURNAMENT MANAGEMENT");
            System.out.println("========================================================");
            System.out.println("1. Add Tournament");
            System.out.println("2. View Tournaments");
            System.out.println("3. Search Tournament");
            System.out.println("4. Tournament Profile");
            System.out.println("5. Update Tournament");
            System.out.println("6. Delete Tournament");
            System.out.println("7. Back");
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
                    addTournament();
                    break;
                case 2:
                    viewTournaments();
                    break;
                case 3:
                    searchTournament();
                    break;
                case 4:
                    tournamentProfile();
                    break;
                case 5:
                    updateTournament();
                    break;
                case 6:
                    deleteTournament();
                    break;
                case 7:
                    System.out.println("\nReturning To Main Menu...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 7);
    }

    // =========================================================
    // VALIDATIONS
    // =========================================================

    private int validateSportsID() {
        while (true) {
            System.out.print("Enter Sport ID : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Sport ID : ");
                sc.next();
            }
            int SportsID = sc.nextInt();
            sc.nextLine();

            try {
                ps = conn.prepareStatement("SELECT SportsID FROM sports WHERE SportsID=?");
                ps.setInt(1, SportsID);
                rs = ps.executeQuery();

                if (rs.next()) {
                    return SportsID;
                }
                System.out.println("Sport Not Found.");
            } catch (SQLException e) {
                System.out.println("Database Error : " + e.getMessage());
            }
        }
    }

    private int validateVenueID() {
        while (true) {
            System.out.print("Enter Venue ID : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Venue ID : ");
                sc.next();
            }
            int venueID = sc.nextInt();
            sc.nextLine();

            try {
                ps = conn.prepareStatement("SELECT VenueID FROM venues WHERE VenueID=?");
                ps.setInt(1, venueID);
                rs = ps.executeQuery();

                if (rs.next()) {
                    return venueID;
                }
                System.out.println("Venue Not Found.");
            } catch (SQLException e) {
                System.out.println("Database Error : " + e.getMessage());
            }
        }
    }

    private String validateTournamentName() {
        while (true) {
            System.out.print("Enter Tournament Name : ");
            String name = sc.nextLine().trim();

            if (name.matches("[A-Za-z0-9 .&()-]{3,100}")) {
                return name;
            }
            System.out.println("Invalid Tournament Name.");
        }
    }

    private String validateTournamentType() {
        while (true) {
            System.out.print("Enter Tournament Type : ");
            String type = sc.nextLine().trim();

            if (type.equalsIgnoreCase("Round Robin") ||
                    type.equalsIgnoreCase("Knockout") ||
                    type.equalsIgnoreCase("League")) {
                return type;
            }
            System.out.println("Allowed Types:\nRound Robin\nKnockout\nLeague");
        }
    }

    private String validateStartDate() {
        while (true) {
            System.out.print("Enter Start Date (YYYY-MM-DD) : ");
            String date = sc.nextLine().trim();

            if (date.matches("\\d{4}-\\d{2}-\\d{2}")) {
                return date;
            }
            System.out.println("Invalid Date Format.");
        }
    }

    private String validateEndDate() {
        while (true) {
            System.out.print("Enter End Date (YYYY-MM-DD) : ");
            String date = sc.nextLine().trim();

            if (date.matches("\\d{4}-\\d{2}-\\d{2}")) {
                return date;
            }
            System.out.println("Invalid Date Format.");
        }
    }

    private String validateStatus() {
        while (true) {
            System.out.print("Enter Status (Upcoming/Ongoing/Completed) : ");
            String status = sc.nextLine().trim();

            if (status.equalsIgnoreCase("Upcoming")) return "Upcoming";
            if (status.equalsIgnoreCase("Ongoing")) return "Ongoing";
            if (status.equalsIgnoreCase("Completed")) return "Completed";
            System.out.println("Invalid Status.");
        }
    }

    private boolean isDuplicateTournament(String tournamentName) {
        try {
            ps = conn.prepareStatement("SELECT TournamentID FROM tournaments WHERE TournamentName=?");
            ps.setString(1, tournamentName);
            rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
        return false;
    }

    // =========================================================
    // CRUD METHODS
    // =========================================================

    private void addTournament() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                ADD TOURNAMENT");
            System.out.println("========================================================");

            Tournament tournament = new Tournament();
            int SportsID = validateSportsID();
            int venueID = validateVenueID();
            String tournamentName;

            while (true) {
                tournamentName = validateTournamentName();
                if (isDuplicateTournament(tournamentName)) {
                    System.out.println("Tournament Already Exists.");
                    continue;
                }
                break;
            }

            String tournamentType = validateTournamentType();
            String startDate = validateStartDate();
            String endDate = validateEndDate();
            String status = validateStatus();

            tournament.setSportsID(SportsID);
            tournament.setTournamentName(tournamentName);
            tournament.setTournamentType(tournamentType);
            tournament.setStartDate(startDate);
            tournament.setEndDate(endDate);
            tournament.setStatus(status);

            ps = conn.prepareStatement(
                    "INSERT INTO tournaments (SportsID, VenueID, TournamentName, TournamentType, StartDate, EndDate, Status) VALUES (?,?,?,?,?,?,?)"
            );
            ps.setInt(1, SportsID);
            ps.setInt(2, venueID);
            ps.setString(3, tournamentName);
            ps.setString(4, tournamentType);
            ps.setString(5, startDate);
            ps.setString(6, endDate);
            ps.setString(7, status);

            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("\n========================================================");
                System.out.println("Tournament Added Successfully.");
                System.out.println("========================================================");
            } else {
                System.out.println("Unable To Add Tournament.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void viewTournaments() {
        try {
            ps = conn.prepareStatement(
                    "SELECT t.TournamentID, s.SportName, v.VenueName, t.TournamentName, t.TournamentType, t.StartDate, t.EndDate, t.Status " +
                            "FROM tournaments t INNER JOIN sports s ON t.SportsID=s.SportsID " +
                            "INNER JOIN venues v ON t.VenueID=v.VenueID " +
                            "ORDER BY t.TournamentID"
            );
            rs = ps.executeQuery();
            boolean found = false;

            System.out.println("\n==============================================================================================================================================================================");
            System.out.printf("%-5s %-20s %-22s %-28s %-15s %-12s %-12s %-12s%n", "ID", "Sport", "Venue", "Tournament", "Type", "Start", "End", "Status");
            System.out.println("==============================================================================================================================================================================");

            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-20s %-22s %-28s %-15s %-12s %-12s %-12s%n",
                        rs.getInt("TournamentID"),
                        rs.getString("SportName"),
                        rs.getString("VenueName"),
                        rs.getString("TournamentName"),
                        rs.getString("TournamentType"),
                        rs.getString("StartDate"),
                        rs.getString("EndDate"),
                        rs.getString("Status"));
            }

            if (!found) {
                System.out.println("No Tournament Records Found.");
            }
            System.out.println("==============================================================================================================================================================================");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void searchTournament() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("              SEARCH TOURNAMENT");
            System.out.println("========================================================");
            System.out.println("1. Search By Tournament ID");
            System.out.println("2. Search By Tournament Name");
            System.out.println("3. Search By Sport");
            System.out.println("4. Search By Status");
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
                    searchTournamentByID();
                    break;
                case 2:
                    searchTournamentByField("t.TournamentName", "Enter Tournament Name : ");
                    break;
                case 3:
                    searchTournamentByField("s.SportName", "Enter Sport Name : ");
                    break;
                case 4:
                    searchTournamentByField("t.Status", "Enter Status : ");
                    break;
                case 5:
                    System.out.println("Returning...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 5);
    }

    private void searchTournamentByID() {
        try {
            System.out.print("Enter Tournament ID : ");
            int tournamentID = sc.nextInt();
            sc.nextLine();
            ps = conn.prepareStatement(
                    "SELECT t.*, s.SportName, v.VenueName FROM tournaments t " +
                            "INNER JOIN sports s ON t.SportsID=s.SportsID " +
                            "INNER JOIN venues v ON t.VenueID=v.VenueID " +
                            "WHERE t.TournamentID=?"
            );
            ps.setInt(1, tournamentID);
            rs = ps.executeQuery();

            if (rs.next()) {
                displayTournament(rs);
            } else {
                System.out.println("Tournament Not Found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void searchTournamentByField(String column, String message) {
        try {
            System.out.print(message);
            String value = sc.nextLine();
            ps = conn.prepareStatement(
                    "SELECT t.*, s.SportName, v.VenueName FROM tournaments t " +
                            "INNER JOIN sports s ON t.SportsID=s.SportsID " +
                            "INNER JOIN venues v ON t.VenueID=v.VenueID " +
                            "WHERE " + column + " LIKE ?"
            );

            ps.setString(1, "%" + value + "%");
            rs = ps.executeQuery();
            boolean found = false;

            while (rs.next()) {
                found = true;
                displayTournament(rs);
            }

            if (!found) {
                System.out.println("Tournament Not Found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void displayTournament(ResultSet rs) throws SQLException {
        System.out.println("\n========================================================");
        System.out.println("              TOURNAMENT DETAILS");
        System.out.println("========================================================");
        System.out.println("Tournament ID     : " + rs.getInt("TournamentID"));
        System.out.println("Tournament Name   : " + rs.getString("TournamentName"));
        System.out.println("Sport             : " + rs.getString("SportName"));
        System.out.println("Venue             : " + rs.getString("VenueName"));
        System.out.println("Tournament Type   : " + rs.getString("TournamentType"));
        System.out.println("Start Date        : " + rs.getString("StartDate"));
        System.out.println("End Date          : " + rs.getString("EndDate"));
        System.out.println("Status            : " + rs.getString("Status"));
        System.out.println("Winner Team ID    : " + rs.getString("WinnerTeamID"));
        System.out.println("Runner-Up Team ID : " + rs.getString("RunnerUpTeamID"));
        System.out.println("========================================================");
    }

    private void tournamentProfile() {
        try {
            System.out.println("\n========================================================");
            System.out.println("             TOURNAMENT PROFILE");
            System.out.println("========================================================");
            System.out.print("Enter Tournament ID : ");
            int tournamentID = sc.nextInt();
            sc.nextLine();
            ps = conn.prepareStatement(
                    "SELECT t.*, s.SportName, v.VenueName FROM tournaments t " +
                            "INNER JOIN sports s ON t.SportsID=s.SportsID " +
                            "INNER JOIN venues v ON t.VenueID=v.VenueID " +
                            "WHERE t.TournamentID=?"
            );
            ps.setInt(1, tournamentID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Tournament Not Found.");
                return;
            }

            System.out.println("\n========================================================");
            System.out.println("             TOURNAMENT PROFILE");
            System.out.println("========================================================");
            System.out.println("Tournament ID     : " + rs.getInt("TournamentID"));
            System.out.println("Tournament Name   : " + rs.getString("TournamentName"));
            System.out.println("Sport             : " + rs.getString("SportName"));
            System.out.println("Venue             : " + rs.getString("VenueName"));
            System.out.println("Tournament Type   : " + rs.getString("TournamentType"));
            System.out.println("Start Date        : " + rs.getString("StartDate"));
            System.out.println("End Date          : " + rs.getString("EndDate"));
            System.out.println("Status            : " + rs.getString("Status"));
            System.out.println("Winner Team ID    : " + rs.getString("WinnerTeamID"));
            System.out.println("Runner-Up Team ID : " + rs.getString("RunnerUpTeamID"));
            System.out.println("========================================================");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void updateTournament() {
        try {
            System.out.println("\n========================================================");
            System.out.println("              UPDATE TOURNAMENT");
            System.out.println("========================================================");
            System.out.print("Enter Tournament ID : ");
            int tournamentID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement("SELECT TournamentID FROM tournaments WHERE TournamentID=?");
            ps.setInt(1, tournamentID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Tournament Not Found.");
                return;
            }

            int SportsID = validateSportsID();
            int venueID = validateVenueID();
            String tournamentName;

            while (true) {
                tournamentName = validateTournamentName();
                ps = conn.prepareStatement("SELECT TournamentID FROM tournaments WHERE TournamentName=? AND TournamentID<>?");
                ps.setString(1, tournamentName);
                ps.setInt(2, tournamentID);
                rs = ps.executeQuery();

                if (rs.next()) {
                    System.out.println("Tournament Name Already Exists.");
                    continue;
                }
                break;
            }

            String tournamentType = validateTournamentType();
            String startDate = validateStartDate();
            String endDate = validateEndDate();
            String status = validateStatus();

            ps = conn.prepareStatement(
                    "UPDATE tournaments SET SportsID=?, VenueID=?, TournamentName=?, TournamentType=?, StartDate=?, EndDate=?, Status=? WHERE TournamentID=?"
            );
            ps.setInt(1, SportsID);
            ps.setInt(2, venueID);
            ps.setString(3, tournamentName);
            ps.setString(4, tournamentType);
            ps.setString(5, startDate);
            ps.setString(6, endDate);
            ps.setString(7, status);
            ps.setInt(8, tournamentID);

            if (ps.executeUpdate() > 0) {
                System.out.println("\nTournament Updated Successfully.");
            } else {
                System.out.println("Unable To Update Tournament.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void deleteTournament() {
        try {
            System.out.println("\n========================================================");
            System.out.println("              DELETE TOURNAMENT");
            System.out.println("========================================================");
            System.out.print("Enter Tournament ID : ");
            int tournamentID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement("SELECT TournamentID FROM tournaments WHERE TournamentID=?");
            ps.setInt(1, tournamentID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Tournament Not Found.");
                return;
            }

            System.out.print("Confirm Delete (Y/N) : ");
            String confirm = sc.nextLine();

            if (!confirm.equalsIgnoreCase("Y")) {
                System.out.println("Delete Cancelled.");
                return;
            }

            ps = conn.prepareStatement("DELETE FROM tournaments WHERE TournamentID=?");
            ps.setInt(1, tournamentID);

            if (ps.executeUpdate() > 0) {
                System.out.println("\nTournament Deleted Successfully.");
            } else {
                System.out.println("Unable To Delete Tournament.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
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