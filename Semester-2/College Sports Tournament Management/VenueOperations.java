package operations;

import database.DBConnection;
import datastructure.DataStructure;
import entity.Venue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class VenueOperations {

    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;
    private Scanner sc;
    private DataStructure ds;

    public VenueOperations() {

        conn = DBConnection.getConnection();
        sc = new Scanner(System.in);
        ds = new DataStructure();

    }

    // =========================================================
    // VENUE MENU
    // =========================================================

    public void venueMenu() {

        int choice;

        do {

            System.out.println("\n========================================================");
            System.out.println("               VENUE MANAGEMENT");
            System.out.println("========================================================");
            System.out.println("1. Add Venue");
            System.out.println("2. View Venues");
            System.out.println("3. Search Venue");
            System.out.println("4. View Venue Profile");
            System.out.println("5. Update Venue");
            System.out.println("6. Delete Venue");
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
                    addVenue();
                    break;

                case 2:
                    viewVenues();
                    break;

                case 3:
                    searchVenue();
                    break;

                case 4:
                    viewVenueProfile();
                    break;

                case 5:
                    updateVenue();
                    break;

                case 6:
                    deleteVenue();
                    break;

                case 7:
                    System.out.println("\nReturning To Main Menu...");
                    break;

                default:
                    System.out.println("\nInvalid Choice.");

            }

        }

        while (choice != 7);

    }

    // =========================================================
    // VALIDATIONS
    // =========================================================

    private String validateVenueName() {

        while (true) {

            System.out.print("Enter Venue Name : ");

            String venueName = sc.nextLine().trim();

            if (venueName.isEmpty()) {

                System.out.println("Venue Name Cannot Be Empty.");
                continue;

            }

            if (!venueName.matches("[A-Za-z0-9 .&()-]+")) {

                System.out.println("Invalid Venue Name.");
                continue;

            }

            return venueName;

        }

    }

    private String validateLocation() {

        while (true) {

            System.out.print("Enter Location : ");

            String location = sc.nextLine().trim();

            if (location.isEmpty()) {

                System.out.println("Location Cannot Be Empty.");
                continue;

            }

            return location;

        }

    }

    private int validateCapacity() {

        while (true) {

            System.out.print("Enter Capacity : ");

            while (!sc.hasNextInt()) {

                System.out.print("Enter Valid Capacity : ");
                sc.next();

            }

            int capacity = sc.nextInt();
            sc.nextLine();

            if (capacity <= 0) {

                System.out.println("Capacity Must Be Greater Than Zero.");
                continue;

            }

            return capacity;

        }

    }

    private String validateStatus() {

        while (true) {

            System.out.print("Enter Status (Available/Unavailable) : ");

            String status = sc.nextLine().trim();

            if (status.equalsIgnoreCase("Available"))
                return "Available";

            if (status.equalsIgnoreCase("Unavailable"))
                return "Unavailable";

            System.out.println("Invalid Status.");

        }

    }

    // =========================================================
    // DUPLICATE CHECK
    // =========================================================

    private boolean isDuplicateVenue(String venueName) {

        try {

            ps = conn.prepareStatement(

                    "SELECT VenueID FROM venues WHERE VenueName=?"

            );

            ps.setString(1, venueName);

            rs = ps.executeQuery();

            return rs.next();

        }

        catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        return false;

    }

    // =========================================================
    // CLOSE RESOURCES
    // =========================================================

    private void closeResources() {

        try {

            if (rs != null)
                rs.close();

            if (ps != null)
                ps.close();

        }

        catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

    }
    // =========================================================
// ADD VENUE
// =========================================================

    private void addVenue() {

        try {

            System.out.println("\n========================================================");
            System.out.println("                  ADD NEW VENUE");
            System.out.println("========================================================");

            Venue venue = new Venue();

            String venueName;

            while (true) {

                venueName = validateVenueName();

                if (isDuplicateVenue(venueName)) {

                    System.out.println("Venue Already Exists.");
                    continue;

                }

                break;

            }

            venue.setVenueName(venueName);
            venue.setLocation(validateLocation());
            venue.setCapacity(validateCapacity());
            venue.setStatus(validateStatus());

            ps = conn.prepareStatement(
                    "INSERT INTO venues (VenueName, Location, Capacity, Status) VALUES (?,?,?,?)"
            );

            ps.setString(1, venue.getVenueName());
            ps.setString(2, venue.getLocation());
            ps.setInt(3, venue.getCapacity());
            ps.setString(4, venue.getStatus());

            int result = ps.executeUpdate();

            if (result > 0) {

                ds.addVenue(venue);

                System.out.println("\n========================================================");
                System.out.println("Venue Added Successfully.");
                System.out.println("========================================================");

            } else {

                System.out.println("Unable To Add Venue.");

            }

        }

        catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        finally {

            closeResources();

        }

    }

// =========================================================
// VIEW VENUES
// =========================================================

    private void viewVenues() {

        try {

            ds.getVenueMap().clear();

            ps = conn.prepareStatement(
                    "SELECT VenueID, VenueName, Location, Capacity, Status " +
                            "FROM venues ORDER BY VenueID"
            );

            rs = ps.executeQuery();

            boolean found = false;

            System.out.println("\n=================================================================================================");
            System.out.printf("%-8s %-45s %-35s %-12s %-20s%n",
                    "ID", "Venue Name", "Location", "Capacity", "Status");
            System.out.println("=================================================================================================");

            while (rs.next()) {

                found = true;

                Venue venue = new Venue();

                venue.setVenueID(rs.getInt("VenueID"));
                venue.setVenueName(rs.getString("VenueName"));
                venue.setLocation(rs.getString("Location"));
                venue.setCapacity(rs.getInt("Capacity"));
                venue.setStatus(rs.getString("Status"));

                ds.addVenue(venue);

                System.out.printf("%-8d %-45s %-35s %-12d %-20s%n",
                        rs.getInt("VenueID"),
                        rs.getString("VenueName"),
                        rs.getString("Location"),
                        rs.getInt("Capacity"),
                        rs.getString("Status"));

            }

            if (!found) {

                System.out.println("No Venue Records Found.");

            }

            System.out.println("=================================================================================================");
            System.out.println("Total Venues : " + ds.totalVenues());

        }

        catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        finally {

            closeResources();

        }

    }
    // =========================================================
// SEARCH MENU
// =========================================================

    private void searchVenue() {

        int choice;

        do {

            System.out.println("\n========================================================");
            System.out.println("                SEARCH VENUE");
            System.out.println("========================================================");
            System.out.println("1. Search By Venue ID");
            System.out.println("2. Search By Venue Name");
            System.out.println("3. Search By Location");
            System.out.println("4. Back");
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
                    searchVenueByID();
                    break;

                case 2:
                    searchVenueByField("VenueName", "Enter Venue Name : ");
                    break;

                case 3:
                    searchVenueByField("Location", "Enter Location : ");
                    break;

                case 4:
                    System.out.println("Returning...");
                    break;

                default:
                    System.out.println("Invalid Choice.");

            }

        }

        while (choice != 4);

    }

// =========================================================
// SEARCH BY ID
// =========================================================

    private void searchVenueByID() {

        try {

            System.out.print("Enter Venue ID : ");

            int venueID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement(

                    "SELECT * FROM venues WHERE VenueID=?"

            );

            ps.setInt(1, venueID);

            rs = ps.executeQuery();

            if (rs.next()) {

                displayVenue(rs);

            } else {

                System.out.println("Venue Not Found.");

            }

        }

        catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        finally {

            closeResources();

        }

    }

// =========================================================
// SEARCH BY FIELD
// =========================================================

    private void searchVenueByField(String field, String message) {

        try {

            System.out.print(message);
            String value = sc.nextLine().trim();

            // Empty Input Validation
            if (value.isEmpty()) {
                System.out.println(field + " cannot be empty.");
                return;
            }

            String query = "SELECT * FROM venues WHERE " + field + " LIKE ? ORDER BY VenueID";

            ps = conn.prepareStatement(query);
            ps.setString(1, "%" + value + "%");

            rs = ps.executeQuery();

            boolean found = false;

            System.out.println("\n======================================================================================================");
            System.out.printf("%-8s %-40s %-30s %-12s %-20s%n",
                    "ID", "Venue Name", "Location", "Capacity", "Status");
            System.out.println("======================================================================================================");

            while (rs.next()) {

                found = true;

                System.out.printf("%-8d %-40s %-30s %-12d %-20s%n",
                        rs.getInt("VenueID"),
                        rs.getString("VenueName"),
                        rs.getString("Location"),
                        rs.getInt("Capacity"),
                        rs.getString("Status"));
            }

            if (!found) {
                System.out.println("No Venue Found.");
            }

            System.out.println("======================================================================================================");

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
// =========================================================
// DISPLAY VENUE
// =========================================================

    private void displayVenue(ResultSet rs) throws SQLException {

        System.out.println("\n========================================================");
        System.out.println("                 VENUE DETAILS");
        System.out.println("========================================================");

        System.out.println("Venue ID      : " + rs.getInt("VenueID"));
        System.out.println("Venue Name    : " + rs.getString("VenueName"));
        System.out.println("Location      : " + rs.getString("Location"));
        System.out.println("Capacity      : " + rs.getInt("Capacity"));
        System.out.println("Status        : " + rs.getString("Status"));

        System.out.println("========================================================");

    }
    // =========================================================
// VIEW VENUE PROFILE
// =========================================================

    private void viewVenueProfile() {

        try {

            System.out.println("\n========================================================");
            System.out.println("                  VENUE PROFILE");
            System.out.println("========================================================");

            System.out.print("Enter Venue ID : ");

            int venueID = sc.nextInt();
            sc.nextLine();

            // ==========================
            // Venue Details
            // ==========================

            ps = conn.prepareStatement(

                    "SELECT * FROM venues WHERE VenueID=?"

            );

            ps.setInt(1, venueID);

            rs = ps.executeQuery();

            if (!rs.next()) {

                System.out.println("Venue Not Found.");
                return;

            }

            System.out.println("\n========================================================");
            System.out.println("                 VENUE DETAILS");
            System.out.println("========================================================");

            System.out.println("Venue ID      : " + rs.getInt("VenueID"));
            System.out.println("Venue Name    : " + rs.getString("VenueName"));
            System.out.println("Location      : " + rs.getString("Location"));
            System.out.println("Capacity      : " + rs.getInt("Capacity"));
            System.out.println("Status        : " + rs.getString("Status"));

            rs.close();
            ps.close();

            // ==========================
            // Matches At This Venue
            // ==========================

            System.out.println("\n---------------- MATCHES ----------------");

            ps = conn.prepareStatement(

                    "SELECT MatchID, MatchDate, MatchStatus " +
                            "FROM matches " +
                            "WHERE VenueID=? " +
                            "ORDER BY MatchDate"

            );

            ps.setInt(1, venueID);

            rs = ps.executeQuery();

            int count = 0;

            while (rs.next()) {

                count++;

                System.out.println(
                        count + ". Match ID : "
                                + rs.getInt("MatchID")
                                + " | Date : "
                                + rs.getDate("MatchDate")
                                + " | Status : "
                                + rs.getString("MatchStatus")
                );

            }

            if (count == 0) {

                System.out.println("No Matches Found.");

            }

            rs.close();
            ps.close();

            // ==========================
            // Tournament List
            // ==========================

            System.out.println("\n------------- TOURNAMENTS -------------");

            ps = conn.prepareStatement(

                    "SELECT DISTINCT t.TournamentName " +
                            "FROM tournaments t " +
                            "INNER JOIN matches m " +
                            "ON t.TournamentID=m.TournamentID " +
                            "WHERE m.VenueID=?"

            );

            ps.setInt(1, venueID);

            rs = ps.executeQuery();

            count = 0;

            while (rs.next()) {

                count++;

                System.out.println(count + ". " + rs.getString("TournamentName"));

            }

            if (count == 0) {

                System.out.println("No Tournament Conducted.");

            }

            System.out.println("\n========================================================");

        }

        catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        finally {

            closeResources();

        }

    }
    // =========================================================
// UPDATE VENUE
// =========================================================

    private void updateVenue() {

        try {

            System.out.println("\n========================================================");
            System.out.println("                 UPDATE VENUE");
            System.out.println("========================================================");

            System.out.print("Enter Venue ID : ");

            int venueID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement(
                    "SELECT * FROM venues WHERE VenueID=?"
            );

            ps.setInt(1, venueID);

            rs = ps.executeQuery();

            if (!rs.next()) {

                System.out.println("Venue Not Found.");
                return;

            }

            System.out.println("\nCurrent Venue Details");
            System.out.println("---------------------------------------");
            System.out.println("Venue Name : " + rs.getString("VenueName"));
            System.out.println("Location   : " + rs.getString("Location"));
            System.out.println("Capacity   : " + rs.getInt("Capacity"));
            System.out.println("Status     : " + rs.getString("Status"));
            System.out.println("---------------------------------------");

            String venueName;

            while (true) {

                venueName = validateVenueName();

                PreparedStatement temp = conn.prepareStatement(
                        "SELECT VenueID FROM venues WHERE VenueName=? AND VenueID<>?"
                );

                temp.setString(1, venueName);
                temp.setInt(2, venueID);

                ResultSet tempRs = temp.executeQuery();

                if (tempRs.next()) {

                    System.out.println("Venue Name Already Exists.");

                } else {

                    tempRs.close();
                    temp.close();
                    break;

                }

                tempRs.close();
                temp.close();

            }

            String location = validateLocation();
            int capacity = validateCapacity();
            String status = validateStatus();

            ps = conn.prepareStatement(

                    "UPDATE venues SET VenueName=?, Location=?, Capacity=?, Status=? WHERE VenueID=?"

            );

            ps.setString(1, venueName);
            ps.setString(2, location);
            ps.setInt(3, capacity);
            ps.setString(4, status);
            ps.setInt(5, venueID);

            if (ps.executeUpdate() > 0) {

                System.out.println("\nVenue Updated Successfully.");

            } else {

                System.out.println("Unable To Update Venue.");

            }

        }

        catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        finally {

            closeResources();

        }

    }

// =========================================================
// DELETE VENUE
// =========================================================

    private void deleteVenue() {

        try {

            System.out.println("\n========================================================");
            System.out.println("                 DELETE VENUE");
            System.out.println("========================================================");

            System.out.print("Enter Venue ID : ");

            int venueID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement(
                    "SELECT * FROM venues WHERE VenueID=?"
            );

            ps.setInt(1, venueID);

            rs = ps.executeQuery();

            if (!rs.next()) {

                System.out.println("Venue Not Found.");
                return;

            }

            System.out.println("\nVenue : " + rs.getString("VenueName"));

            rs.close();
            ps.close();

            ps = conn.prepareStatement(
                    "SELECT MatchID FROM matches WHERE VenueID=? LIMIT 1"
            );

            ps.setInt(1, venueID);

            rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("This Venue Is Used In Matches.");
                System.out.println("Delete Related Matches First.");
                return;

            }

            rs.close();
            ps.close();

            System.out.print("Confirm Delete (Y/N) : ");

            String confirm = sc.nextLine();

            if (!confirm.equalsIgnoreCase("Y")) {

                System.out.println("Delete Cancelled.");
                return;

            }

            ps = conn.prepareStatement(
                    "DELETE FROM venues WHERE VenueID=?"
            );

            ps.setInt(1, venueID);

            if (ps.executeUpdate() > 0) {

                System.out.println("\nVenue Deleted Successfully.");

            } else {

                System.out.println("Unable To Delete Venue.");

            }

        }

        catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        finally {

            closeResources();

        }

    }

}
