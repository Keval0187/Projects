package operations;

import database.DBConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class RegistrationOperations
{
    private final Scanner sc = new Scanner(System.in);
    private final Connection con;

    public RegistrationOperations(){
        con = DBConnection.getConnection();
    }

    public void registrationMenu()
    {
        while (true) {
            System.out.println("\n==========================================");
            System.out.println("      REGISTRATION MANAGEMENT");
            System.out.println("==========================================");
            System.out.println("1. Add Registration");
            System.out.println("2. View Registrations");
            System.out.println("3. Search Registration");
            System.out.println("4. Update Registration");
            System.out.println("5. Delete Registration");
            System.out.println("0. Back");
            System.out.println("==========================================");
            System.out.print("Enter Choice : ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid Choice.");
                continue;
            }

            switch (choice) {
                case 1:
                    addRegistration();
                    break;

                case 2:
                    viewRegistrations();
                    break;

                case 3:
                    searchRegistration();
                    break;

                case 4:
                    updateRegistration();
                    break;

                case 5:
                    deleteRegistration();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    // =========================================
    // Validation Methods
    // =========================================

    private boolean isTournamentExists(int tournamentId) {
        String sql = "SELECT TournamentID FROM tournaments WHERE TournamentID = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, tournamentId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
        return false;
    }

    private boolean isTeamExists(int teamId) {
        String sql = "SELECT TeamID FROM teams WHERE TeamID = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, teamId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
        return false;
    }

    private boolean isAlreadyRegistered(int tournamentId, int teamId) {
        String sql = "SELECT RegistrationID FROM registrations WHERE TournamentID = ? AND TeamID = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, tournamentId);
            ps.setInt(2, teamId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
        return false;
    }

    private boolean isValidStatus(String status) {
        return status.equalsIgnoreCase("Pending")
                || status.equalsIgnoreCase("Approved")
                || status.equalsIgnoreCase("Rejected");
    }

    private Date getCurrentDate() {
        return new Date(System.currentTimeMillis());
    }

    // ==============================
    // CRUD Methods
    // ==============================

    public void addRegistration() {
        try {
            System.out.println("\n========== ADD registrations ==========");

            int tournamentId;
            while (true) {
                System.out.print("Enter Tournament ID : ");
                tournamentId = Integer.parseInt(sc.nextLine());
                if (isTournamentExists(tournamentId)) {
                    break;
                }
                System.out.println("Tournament ID does not exist.");
            }

            int teamId;
            while (true) {
                System.out.print("Enter Team ID : ");
                teamId = Integer.parseInt(sc.nextLine());
                if (!isTeamExists(teamId)) {
                    System.out.println("Team ID does not exist.");
                    continue;
                }
                if (isAlreadyRegistered(tournamentId, teamId)) {
                    System.out.println("This team is already registered in this tournament.");
                    continue;
                }
                break;
            }

            Date registrationsDate = getCurrentDate();

            String status;
            while (true) {
                System.out.print("Enter Status (Pending/Approved/Rejected) : ");
                status = sc.nextLine().trim();
                if (isValidStatus(status)) {
                    break;
                }
                System.out.println("Invalid Status.");
            }

            String sql = "INSERT INTO registrations\n" +
                    "(TournamentID, TeamID, RegistrationDate, Status)\n" +
                    "VALUES (?,?,?,?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, tournamentId);
                ps.setInt(2, teamId);
                ps.setDate(3, registrationsDate);
                ps.setString(4, status);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    System.out.println("\nregistrations Added Successfully.");
                } else {
                    System.out.println("\nregistrations Failed.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric IDs.");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    public void viewRegistrations() {
        String sql = "SELECT r.RegistrationID, t.TournamentName, tm.TeamName, r.RegistrationDate, r.status " +
                "FROM registrations r " +
                "JOIN tournaments t ON r.TournamentID = t.TournamentID " +
                "JOIN teams tm ON r.TeamID = tm.TeamID" +
                "ORDER BY r.RegistrationID";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;
            System.out.println("\n==================== registrations LIST ====================");

            while (rs.next()) {
                found = true;
                System.out.println("---------------------------------------------");
                System.out.println("registrations ID   : " + rs.getInt("RegistrationID"));
                System.out.println("Tournament Name   : " + rs.getString("TournamentName"));
                System.out.println("Team Name         : " + rs.getString("TeamName"));
                System.out.println("registrations Date : " + rs.getDate("RegistrationDate"));
                System.out.println("Status            : " + rs.getString("status"));
            }

            if (!found) {
                System.out.println("No registrations found.");
            }
            System.out.println("==========================================================");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
    }

    public void searchRegistration(){
        try {
            System.out.print("\nEnter registrations ID : ");
            int registrationsId = Integer.parseInt(sc.nextLine());

            String sql = "SELECT r.RegistrationID, t.TournamentName, tm.TeamName, r.RegistrationDate, r.status " +
                    "FROM registrations r " +
                    "JOIN tournaments t ON r.TournamentID = t.TournamentID " +
                    "JOIN teams tm ON r.TeamID = tm.TeamID" +
                    "WHERE r.RegistrationID = ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, registrationsId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        System.out.println("\n========== registrations DETAILS ==========");
                        System.out.println("registrations ID   : " + rs.getInt("RegistrationID"));
                        System.out.println("Tournament Name   : " + rs.getString("TournamentName"));
                        System.out.println("Team Name         : " + rs.getString("TeamName"));
                        System.out.println("registrations Date : " + rs.getDate("RegistrationDate"));
                        System.out.println("Status            : " + rs.getString("status"));
                        System.out.println("==========================================");
                    } else {
                        System.out.println("registrations not found.");
                    }
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid registrations ID.");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    public void updateRegistration(){
        try {
            System.out.print("\nEnter registrations ID to Update : ");
            int registrationsId = Integer.parseInt(sc.nextLine());

            String checkSql = "SELECT * FROM registrations WHERE RegistrationID = ?";
            try (PreparedStatement checkPs = con.prepareStatement(checkSql)) {
                checkPs.setInt(1, registrationsId);
                try (ResultSet rs = checkPs.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("registrations not found.");
                        return;
                    }
                }
            }

            int tournamentId;
            while (true) {
                System.out.print("Enter New Tournament ID : ");
                tournamentId = Integer.parseInt(sc.nextLine());
                if (isTournamentExists(tournamentId)) {
                    break;
                }
                System.out.println("Tournament ID does not exist.");
            }

            int teamId;
            while (true) {
                System.out.print("Enter New Team ID : ");
                teamId = Integer.parseInt(sc.nextLine());
                if (!isTeamExists(teamId)) {
                    System.out.println("Team ID does not exist.");
                    continue;
                }
                break;
            }

            String status;
            while (true) {
                System.out.print("Enter Status (Pending/Approved/Rejected) : ");
                status = sc.nextLine().trim();
                if (isValidStatus(status)) {
                    break;
                }
                System.out.println("Invalid Status.");
            }

            String sql = "UPDATE registrations SET TournamentID=?, TeamID=?, RegistrationDate=?, status=? WHERE RegistrationID=?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, tournamentId);
                ps.setInt(2, teamId);
                ps.setDate(3, getCurrentDate());
                ps.setString(4, status);
                ps.setInt(5, registrationsId);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    System.out.println("registrations Updated Successfully.");
                } else {
                    System.out.println("registrations Update Failed.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric values.");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    public void deleteRegistration(){
        try {
            System.out.print("\nEnter registrations ID to Delete : ");
            int registrationsId = Integer.parseInt(sc.nextLine());

            String checkSql = "SELECT RegistrationID FROM registrations WHERE RegistrationID = ?";
            try (PreparedStatement checkPs = con.prepareStatement(checkSql)) {
                checkPs.setInt(1, registrationsId);
                try (ResultSet rs = checkPs.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("registrations not found.");
                        return;
                    }
                }
            }

            System.out.print("Are you sure you want to delete this registrations? (Y/N) : ");
            String choice = sc.nextLine().trim();
            if (!choice.equalsIgnoreCase("Y")) {
                System.out.println("Deletion Cancelled.");
                return;
            }

            String sql = "DELETE FROM registrations WHERE RegistrationID = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, registrationsId);
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    System.out.println("registrations Deleted Successfully.");
                } else {
                    System.out.println("registrations Deletion Failed.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid registrations ID.");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}