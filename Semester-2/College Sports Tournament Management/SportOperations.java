package operations;

import database.DBConnection;
import datastructure.DataStructure;
import entity.Sport;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SportOperations {
    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;
    private Scanner sc;
    private DataStructure ds;

    public SportOperations()
    {
        conn = DBConnection.getConnection();
        sc = new Scanner(System.in);
        ds = new DataStructure();
    }


    public void sportMenu() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("              SPORT MANAGEMENT");
            System.out.println("========================================================");
            System.out.println("1. Add Sport");
            System.out.println("2. View sports");
            System.out.println("3. Search Sport");
            System.out.println("4. Update Sport");
            System.out.println("5. Delete Sport");
            System.out.println("6. Back");
            System.out.println("========================================================");
            System.out.print("Enter Choice : ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid Choice. Enter Again : ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addSport();
                    break;
                case 2:
                    viewsports();
                    break;
                case 3:
                    searchSport();
                    break;
                case 4:
                    updateSport();
                    break;
                case 5:
                    deleteSport();
                    break;
                case 6:
                    System.out.println("Returning To Main Menu...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 6);
    }

    private String validateSportName() {
        String sportName;
        while (true) {
            System.out.print("Enter Sport Name : ");
            sportName = sc.nextLine().trim();

            if (sportName.isEmpty()) {
                System.out.println("Sport Name Cannot Be Empty.");
                continue;
            }
            if (!sportName.matches("[A-Za-z ]+")) {
                System.out.println("Only Alphabets And Spaces Are Allowed.");
                continue;
            }
            return sportName;
        }
    }

    private String validateTournamentType() {
        while (true) {
            System.out.println("\nTournament Types");
            System.out.println("1. League");
            System.out.println("2. Knockout");
            System.out.println("3. Round Robin");
            System.out.print("Choose Tournament Type : ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    return "League";
                case "2":
                    return "Knockout";
                case "3":
                    return "Round Robin";
                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    private int validatePlayersPerTeam() {
        while (true) {
            System.out.print("Enter Players Per Team : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Number : ");
                sc.next();
            }
            int players = sc.nextInt();
            sc.nextLine();

            if (players < 1 || players > 30) {
                System.out.println("Players Must Be Between 1 And 30.");
                continue;
            }
            return players;
        }
    }

    private int validateMinimumTeams() {
        while (true) {
            System.out.print("Enter Minimum Teams : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Number : ");
                sc.next();
            }
            int minimum = sc.nextInt();
            sc.nextLine();

            if (minimum < 2) {
                System.out.println("Minimum Teams Must Be At Least 2.");
                continue;
            }
            return minimum;
        }
    }

    private int validateMaximumTeams(int minimumTeams) {
        while (true) {
            System.out.print("Enter Maximum Teams : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Number : ");
                sc.next();
            }
            int maximum = sc.nextInt();
            sc.nextLine();

            if (maximum < minimumTeams) {
                System.out.println("Maximum Teams Cannot Be Less Than Minimum Teams.");
                continue;
            }
            return maximum;
        }
    }

    private String validateCategory() {

        while (true) {

            System.out.print("Enter Category (Indoor/Outdoor) : ");

            String category = sc.nextLine().trim();

            if (category.equalsIgnoreCase("Indoor"))
                return "Indoor";

            if (category.equalsIgnoreCase("Outdoor"))
                return "Outdoor";

            System.out.println("Invalid Category.");
        }
    }

    private String validateStatus() {
        while (true) {
            System.out.print("Enter Status (Active/Inactive) : ");
            String status = sc.nextLine();

            if (status.equalsIgnoreCase("Active")) {
                return "Active";
            }
            if (status.equalsIgnoreCase("Inactive")) {
                return "Inactive";
            }
            System.out.println("Invalid Status.");
        }
    }

    private boolean isDuplicateSport(String sportName) {
        try {
            String query = "SELECT SportName FROM sports WHERE SportName=?";
            ps = conn.prepareStatement(query);
            ps.setString(1, sportName);
            rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    private void addSport() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                ADD NEW SPORT");
            System.out.println("========================================================");

            Sport sport = new Sport();
            String sportName;

            while (true) {
                sportName = validateSportName();
                if (isDuplicateSport(sportName)) {
                    System.out.println("Sport Already Exists.");
                    continue;
                }
                break;
            }
            sport.setSportName(sportName);
            sport.setCategory(validateCategory());
            sport.setTournamentType(validateTournamentType());
            sport.setPlayersPerTeam(validatePlayersPerTeam());

            int minimumTeams = validateMinimumTeams();
            sport.setMinimumTeams(minimumTeams);
            sport.setMaximumTeams(validateMaximumTeams(minimumTeams));
            sport.setStatus(validateStatus());

            String query = "INSERT INTO sports\n" +
                    "(SportName, Category, TournamentType, PlayersPerTeam, MinimumTeams, MaximumTeams, Status)\n" +
                    "VALUES (?,?,?,?,?,?,?)";
            ps = conn.prepareStatement(query);
            ps.setString(1, sport.getSportName());
            ps.setString(2, sport.getCategory());
            ps.setString(3, sport.getTournamentType());
            ps.setInt(4, sport.getPlayersPerTeam());
            ps.setInt(5, sport.getMinimumTeams());
            ps.setInt(6, sport.getMaximumTeams());
            ps.setString(7, sport.getStatus());

            int result = ps.executeUpdate();
            if (result > 0) {
                ds.addSport(sport);
                System.out.println("\n========================================================");
                System.out.println("Sport Added Successfully.");
                System.out.println("========================================================");
            } else {
                System.out.println("Unable To Add Sport.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void viewsports() {
        try {
            ds.getSportList().clear();
            String query = "SELECT * FROM sports ORDER BY SportsID";
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();

            while (rs.next()) {
                Sport sport = new Sport();
                sport.setSportsID(rs.getInt("SportsID"));
                sport.setSportName(rs.getString("SportName"));
                sport.setTournamentType(rs.getString("TournamentType"));
                sport.setPlayersPerTeam(rs.getInt("PlayersPerTeam"));
                sport.setMinimumTeams(rs.getInt("MinimumTeams"));
                sport.setMaximumTeams(rs.getInt("MaximumTeams"));
                sport.setStatus(rs.getString("Status"));
                ds.addSport(sport);
            }

            if (ds.getSportList().isEmpty()) {
                System.out.println("\n========================================================");
                System.out.println("No Sport Records Found.");
                System.out.println("========================================================");
                return;
            }

            System.out.println("\n==============================================================================================================================");
            System.out.printf("%-8s %-20s %-20s %-15s %-15s %-15s %-12s%n", "ID", "Sport Name", "Tournament", "Players", "Min Teams", "Max Teams", "Status");
            System.out.println("==============================================================================================================================");

            for (Sport sport : ds.getSportList()) {
                System.out.printf("%-8d %-20s %-20s %-15d %-15d %-15d %-12s%n",
                        sport.getSportsID(),
                        sport.getSportName(),
                        sport.getTournamentType(),
                        sport.getPlayersPerTeam(),
                        sport.getMinimumTeams(),
                        sport.getMaximumTeams(),
                        sport.getStatus());
            }
            System.out.println("==============================================================================================================================");
            System.out.println("Total sports : " + ds.totalsports());
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void searchSport() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("                SEARCH SPORT");
            System.out.println("========================================================");
            System.out.println("1. Search By Sport ID");
            System.out.println("2. Search By Sport Name");
            System.out.println("3. Back");
            System.out.println("========================================================");
            System.out.print("Enter Choice : ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid Choice. Enter Again : ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    searchSportByID();
                    break;
                case 2:
                    searchSportByName();
                    break;
                case 3:
                    System.out.println("Returning...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 3);
    }

    private void searchSportByID() {
        try {
            System.out.print("Enter Sport ID : ");
            int SportsID = sc.nextInt();
            sc.nextLine();

            String query = "SELECT * FROM sports WHERE SportsID=?";
            ps = conn.prepareStatement(query);
            ps.setInt(1, SportsID);
            rs = ps.executeQuery();

            if (rs.next()) {
                Sport sport = new Sport();
                sport.setSportsID(rs.getInt("SportsID"));
                sport.setSportName(rs.getString("SportName"));
                sport.setTournamentType(rs.getString("TournamentType"));
                sport.setPlayersPerTeam(rs.getInt("PlayersPerTeam"));
                sport.setMinimumTeams(rs.getInt("MinimumTeams"));
                sport.setMaximumTeams(rs.getInt("MaximumTeams"));
                sport.setStatus(rs.getString("Status"));
                System.out.println(sport);
            } else {
                System.out.println("Sport Not Found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
    }

    private void searchSportByName() {
        try {
            System.out.print("Enter Sport Name : ");
            String sportName = sc.nextLine();

            String query = "SELECT * FROM sports WHERE SportName LIKE ?";
            ps = conn.prepareStatement(query);
            ps.setString(1, "%" + sportName + "%");
            rs = ps.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                Sport sport = new Sport();
                sport.setSportsID(rs.getInt("SportsID"));
                sport.setSportName(rs.getString("SportName"));
                sport.setTournamentType(rs.getString("TournamentType"));
                sport.setPlayersPerTeam(rs.getInt("PlayersPerTeam"));
                sport.setMinimumTeams(rs.getInt("MinimumTeams"));
                sport.setMaximumTeams(rs.getInt("MaximumTeams"));
                sport.setStatus(rs.getString("Status"));
                System.out.println(sport);
            }

            if (!found) {
                System.out.println("Sport Not Found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void updateSport() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                UPDATE SPORT");
            System.out.println("========================================================");
            System.out.print("Enter Sport ID : ");
            int SportsID = sc.nextInt();
            sc.nextLine();

            String checkQuery = "SELECT * FROM sports WHERE SportsID=?";
            ps = conn.prepareStatement(checkQuery);
            ps.setInt(1, SportsID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Sport Not Found.");
                return;
            }

            System.out.println("\nCurrent Sport Details");
            System.out.println("--------------------------------------------------------");
            System.out.println("Sport Name       : " + rs.getString("SportName"));
            System.out.println("Tournament Type  : " + rs.getString("TournamentType"));
            System.out.println("Players Per Team : " + rs.getInt("PlayersPerTeam"));
            System.out.println("Minimum Teams    : " + rs.getInt("MinimumTeams"));
            System.out.println("Maximum Teams    : " + rs.getInt("MaximumTeams"));
            System.out.println("Status           : " + rs.getString("Status"));
            System.out.println("--------------------------------------------------------");

            Sport sport = new Sport();
            sport.setSportsID(SportsID);
            String sportName;

            while (true) {
                sportName = validateSportName();
                String query = "SELECT SportsID FROM sports WHERE SportName=? AND SportsID<>?";
                PreparedStatement temp = conn.prepareStatement(query);
                temp.setString(1, sportName);
                temp.setInt(2, SportsID);
                ResultSet result = temp.executeQuery();

                if (result.next()) {
                    System.out.println("Sport Already Exists.");
                } else {
                    result.close();
                    temp.close();
                    break;
                }
                result.close();
                temp.close();
            }

            sport.setSportName(sportName);
            sport.setTournamentType(validateTournamentType());
            sport.setPlayersPerTeam(validatePlayersPerTeam());

            int minimumTeams = validateMinimumTeams();
            sport.setMinimumTeams(minimumTeams);
            sport.setMaximumTeams(validateMaximumTeams(minimumTeams));
            sport.setStatus(validateStatus());

            String updateQuery = "UPDATE sports SET SportName=?, TournamentType=?, PlayersPerTeam=?, MinimumTeams=?, MaximumTeams=?, Status=? WHERE SportsID=?";
            ps = conn.prepareStatement(updateQuery);
            ps.setString(1, sport.getSportName());
            ps.setString(2, sport.getTournamentType());
            ps.setInt(3, sport.getPlayersPerTeam());
            ps.setInt(4, sport.getMinimumTeams());
            ps.setInt(5, sport.getMaximumTeams());
            ps.setString(6, sport.getStatus());
            ps.setInt(7, SportsID);

            int update = ps.executeUpdate();
            if (update > 0) {
                System.out.println("\n========================================================");
                System.out.println("Sport Updated Successfully.");
                System.out.println("========================================================");
            } else {
                System.out.println("Unable To Update Sport.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void deleteSport() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                 DELETE SPORT");
            System.out.println("========================================================");
            System.out.print("Enter Sport ID : ");
            int SportsID = sc.nextInt();
            sc.nextLine();

            String checkQuery = "SELECT * FROM sports WHERE SportsID=?";
            ps = conn.prepareStatement(checkQuery);
            ps.setInt(1, SportsID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Sport Not Found.");
                return;
            }

            System.out.println("\nCurrent Sport Details");
            System.out.println("--------------------------------------------------------");
            System.out.println("Sport ID          : " + rs.getInt("SportsID"));
            System.out.println("Sport Name        : " + rs.getString("SportName"));
            System.out.println("Tournament Type   : " + rs.getString("TournamentType"));
            System.out.println("Players Per Team  : " + rs.getInt("PlayersPerTeam"));
            System.out.println("Minimum Teams     : " + rs.getInt("MinimumTeams"));
            System.out.println("Maximum Teams     : " + rs.getInt("MaximumTeams"));
            System.out.println("Status            : " + rs.getString("Status"));
            System.out.println("--------------------------------------------------------");
            System.out.print("\nAre You Sure You Want To Delete This Sport? (Y/N) : ");
            String confirm = sc.nextLine();

            if (!confirm.equalsIgnoreCase("Y")) {
                System.out.println("Delete Operation Cancelled.");
                return;
            }

            String deleteQuery = "DELETE FROM sports WHERE SportsID=?";
            ps = conn.prepareStatement(deleteQuery);
            ps.setInt(1, SportsID);

            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("\n========================================================");
                System.out.println("Sport Deleted Successfully.");
                System.out.println("========================================================");
            } else {
                System.out.println("Unable To Delete Sport.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}