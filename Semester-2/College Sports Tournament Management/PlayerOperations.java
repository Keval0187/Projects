package operations;

import database.DBConnection;
import datastructure.DataStructure;
import entity.Player;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class PlayerOperations {
    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;
    private Scanner sc;
    private DataStructure ds;

    public PlayerOperations() {
        conn = DBConnection.getConnection();
        sc = new Scanner(System.in);
        ds = new DataStructure();
    }

    // =========================================================
    // PLAYER MENU
    // =========================================================

    public void playerMenu() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("               PLAYER MANAGEMENT");
            System.out.println("========================================================");
            System.out.println("1. Add Player");
            System.out.println("2. View Players");
            System.out.println("3. Search Player");
            System.out.println("4. View Player Profile");
            System.out.println("5. Update Player");
            System.out.println("6. Delete Player");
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
                    addPlayer();
                    break;
                case 2:
                    viewPlayers();
                    break;
                case 3:
                    searchPlayer();
                    break;
                case 4:
                    viewPlayerProfile();
                    break;
                case 5:
                    updatePlayer();
                    break;
                case 6:
                    deletePlayer();
                    break;
                case 7:
                    System.out.println("\nReturning To Main Menu...");
                    break;
                default:
                    System.out.println("\nInvalid Choice.");
            }
        } while (choice != 7);
    }

    // =========================================================
    // VALIDATIONS
    // =========================================================

    private String validatePlayerName() {
        while (true) {
            System.out.print("Enter Player Name : ");
            String playerName = sc.nextLine().trim();

            if (playerName.isEmpty()) {
                System.out.println("Player Name Cannot Be Empty.");
                continue;
            }
            if (!playerName.matches("[A-Za-z ]+")) {
                System.out.println("Only Alphabets And Spaces Allowed.");
                continue;
            }
            return playerName;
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
                } else {
                    System.out.println("Team ID Not Found.");
                }
            } catch (SQLException e) {
                System.out.println("Database Error : " + e.getMessage());
            }
        }
    }

    private int validateAge() {
        while (true) {
            System.out.print("Enter Age : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Age : ");
                sc.next();
            }
            int age = sc.nextInt();
            sc.nextLine();

            if (age < 17 || age > 23) {
                System.out.println("Age Must Be Between 17 And 23.");
                continue;
            }
            return age;
        }
    }

    private String validateGender() {
        while (true) {
            System.out.println("\n1. Male");
            System.out.println("2. Female");
            System.out.print("Choose Gender : ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    return "Male";
                case "2":
                    return "Female";
                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    private int validateJerseyNumber() {
        while (true) {
            System.out.print("Enter Jersey Number : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Jersey Number : ");
                sc.next();
            }
            int jersey = sc.nextInt();
            sc.nextLine();

            if (jersey < 1 || jersey > 999) {
                System.out.println("Jersey Number Must Be Between 1 And 999.");
                continue;
            }
            return jersey;
        }
    }

    private String validatePosition() {
        while (true) {
            System.out.print("Enter Position : ");
            String position = sc.nextLine().trim();

            if (position.isEmpty()) {
                System.out.println("Position Cannot Be Empty.");
                continue;
            }
            return position;
        }
    }

    private String validateContact() {
        while (true) {
            System.out.print("Enter Contact Number : ");
            String contact = sc.nextLine().trim();

            if (!contact.matches("[6-9][0-9]{9}")) {
                System.out.println("Invalid Contact Number.");
                continue;
            }
            return contact;
        }
    }

    private String validateEmail() {
        while (true) {
            System.out.print("Enter Email : ");
            String email = sc.nextLine().trim();

            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                System.out.println("Invalid Email.");
                continue;
            }
            return email;
        }
    }

    // =========================================================
    // DUPLICATE CHECK
    // =========================================================

    private boolean isDuplicateField(String query, String value) {
        try {
            ps = conn.prepareStatement(query);
            ps.setString(1, value);
            rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    private boolean isDuplicateContact(String contact) {
        return isDuplicateField("SELECT Contact FROM players WHERE Contact=?", contact);
    }

    private boolean isDuplicateEmail(String email) {
        return isDuplicateField("SELECT Email FROM players WHERE Email=?", email);
    }

    // =========================================================
    // OPERATIONAL METHODS
    // =========================================================

    private void addPlayer() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                  ADD NEW PLAYER");
            System.out.println("========================================================");

            Player p = new Player();
            p.setTeamID(validateTeamID());
            p.setPlayerName(validatePlayerName());
            p.setAge(validateAge());
            p.setGender(validateGender());
            p.setJerseyNumber(validateJerseyNumber());
            p.setPosition(validatePosition());

            String contact;
            while (true) {
                contact = validateContact();
                if (isDuplicateContact(contact)) {
                    System.out.println("Contact Number Already Exists.");
                    continue;
                }
                break;
            }
            p.setContact(contact);

            String email;
            while (true) {
                email = validateEmail();
                if (isDuplicateEmail(email)) {
                    System.out.println("Email Already Exists.");
                    continue;
                }
                break;
            }
            p.setEmail(email);

            System.out.print("Enter Department : ");
            String department = sc.nextLine().trim();
            if (department.isEmpty()) {
                department = "IT";
            }
            String status = "Active";

            ps = conn.prepareStatement(
                    "INSERT INTO players (TeamID, PlayerName, Age, Gender, JerseyNumber, Position, Contact, Email, Department, Status) VALUES (?,?,?,?,?,?,?,?,?,?)"
            );
            ps.setInt(1, p.getTeamID());
            ps.setString(2, p.getPlayerName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getGender());
            ps.setInt(5, p.getJerseyNumber());
            ps.setString(6, p.getPosition());
            ps.setString(7, p.getContact());
            ps.setString(8, p.getEmail());
            ps.setString(9, department);
            ps.setString(10, status);

            int result = ps.executeUpdate();
            if (result > 0) {
                ds.addPlayer(p);
                System.out.println("\n==================================");
                System.out.println("Player Added Successfully.");
                System.out.println("==================================");
            } else {
                System.out.println("Unable To Add Player.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void viewPlayers() {
        try {
            ds.getPlayerList().clear();
            ps = conn.prepareStatement(
                    "SELECT p.PlayerID, p.PlayerName, t.TeamName, s.SportName, p.Age, p.Gender, p.JerseyNumber, p.Position, p.Contact, p.Email FROM players p INNER JOIN teams t ON p.TeamID = t.TeamID INNER JOIN sports s ON t.SportID = s.SportsID ORDER BY p.PlayerID"
            );
            rs = ps.executeQuery();
            boolean found = false;

            System.out.println("\n==============================================================================================================================================================================");
            System.out.printf("%-5s %-22s %-20s %-18s %-5s %-8s %-8s %-20s %-15s %-30s%n", "ID","Player Name","Team","Sport","Age","Gender","Jersey","Position","Contact","Email");
            System.out.println("==============================================================================================================================================================================");

            while (rs.next()) {
                found = true;
                Player p = new Player();
                p.setPlayerID(rs.getInt("PlayerID"));
                p.setPlayerName(rs.getString("PlayerName"));
                p.setAge(rs.getInt("Age"));
                p.setGender(rs.getString("Gender"));
                p.setJerseyNumber(rs.getInt("JerseyNumber"));
                p.setPosition(rs.getString("Position"));
                p.setContact(rs.getString("Contact"));
                p.setEmail(rs.getString("Email"));
                ds.addPlayer(p);

                System.out.printf("%-5d %-22s %-20s %-18s %-5d %-8s %-8d %-20s %-15s %-30s%n",
                        rs.getInt("PlayerID"),
                        rs.getString("PlayerName"),
                        rs.getString("TeamName"),
                        rs.getString("SportName"),
                        rs.getInt("Age"),
                        rs.getString("Gender"),
                        rs.getInt("JerseyNumber"),
                        rs.getString("Position"),
                        rs.getString("Contact"),
                        rs.getString("Email"));
            }

            if (!found) {
                System.out.println("No Player Records Found.");
            }
            System.out.println("==============================================================================================================================================================================");
            System.out.println("Total Players : " + ds.Totalplayers());
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void searchPlayer() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("                SEARCH PLAYER");
            System.out.println("========================================================");
            System.out.println("1. Search By ID");
            System.out.println("2. Search By Name");
            System.out.println("3. Search By Team");
            System.out.println("4. Search By Sport");
            System.out.println("5. Search By Jersey Number");
            System.out.println("6. Search By Contact");
            System.out.println("7. Search By Email");
            System.out.println("8. Back");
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
                    searchPlayerByID();
                    break;
                case 2:
                    searchPlayerByField("p.PlayerName","Enter Player Name : ");
                    break;
                case 3:
                    searchPlayerByField("t.TeamName","Enter Team Name : ");
                    break;
                case 4:
                    searchPlayerByField("s.SportName","Enter Sport Name : ");
                    break;
                case 5:
                    searchPlayerByField("p.JerseyNumber","Enter Jersey Number : ");
                    break;
                case 6:
                    searchPlayerByField("p.Contact","Enter Contact : ");
                    break;
                case 7:
                    searchPlayerByField("p.Email","Enter Email : ");
                    break;
                case 8:
                    System.out.println("Returning...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 8);
    }

    private void searchPlayerByID() {
        try {
            System.out.print("Enter Player ID : ");
            int playerID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement(
                    "SELECT p.PlayerID,p.PlayerName,t.TeamName,s.SportName,p.Age,p.Gender,p.JerseyNumber,p.Position,p.Contact,p.Email FROM players p INNER JOIN teams t ON p.TeamID=t.TeamID INNER JOIN sports s ON t.SportID=s.SportsID WHERE p.PlayerID=?"
            );
            ps.setInt(1, playerID);
            rs = ps.executeQuery();

            if (rs.next()) {
                displayPlayer(rs);
            } else {
                System.out.println("Player Not Found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
    }

    private void searchPlayerByField(String column, String message) {
        try {
            System.out.print(message);
            String value = sc.nextLine();

            ps = conn.prepareStatement(
                    "SELECT p.PlayerID,p.PlayerName,t.TeamName,s.SportName,p.Age,p.Gender,p.JerseyNumber,p.Position,p.Contact,p.Email FROM players p INNER JOIN teams t ON p.TeamID=t.TeamID INNER JOIN sports s ON t.SportID=s.SportsID WHERE " + column + " LIKE ?"
            );
            ps.setString(1, "%" + value + "%");
            rs = ps.executeQuery();
            boolean found = false;

            while (rs.next()) {
                found = true;
                displayPlayer(rs);
            }
            if (!found) {
                System.out.println("Player Not Found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
    }

    private void viewPlayerProfile() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                 PLAYER PROFILE");
            System.out.println("========================================================");
            System.out.print("Enter Player ID : ");
            int playerID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement(
                    "SELECT p.PlayerID,p.PlayerName,p.Age,p.Gender,p.JerseyNumber,p.Position,p.Contact,p.Email,t.TeamID,t.TeamName,t.CoachName,t.Department,s.SportName,s.TournamentType FROM players p INNER JOIN teams t ON p.TeamID=t.TeamID INNER JOIN sports s ON t.SportID=s.SportsID WHERE p.PlayerID=?"
            );
            ps.setInt(1, playerID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Player Not Found.");
                return;
            }
            int teamID = rs.getInt("TeamID");

            System.out.println("\n========================================================");
            System.out.println("                 PLAYER DETAILS");
            System.out.println("========================================================");
            System.out.println("Player ID       : " + rs.getInt("PlayerID"));
            System.out.println("Player Name     : " + rs.getString("PlayerName"));
            System.out.println("Age             : " + rs.getInt("Age"));
            System.out.println("Gender          : " + rs.getString("Gender"));
            System.out.println("Jersey Number   : " + rs.getInt("JerseyNumber"));
            System.out.println("Position        : " + rs.getString("Position"));
            System.out.println("Contact         : " + rs.getString("Contact"));
            System.out.println("Email           : " + rs.getString("Email"));

            System.out.println("\n---------------- TEAM DETAILS ----------------");
            System.out.println("Team Name       : " + rs.getString("TeamName"));
            System.out.println("Coach Name      : " + rs.getString("CoachName"));
            System.out.println("Department      : " + rs.getString("Department"));

            System.out.println("\n--------------- SPORT DETAILS ----------------");
            System.out.println("Sport           : " + rs.getString("SportName"));
            System.out.println("Tournament Type : " + rs.getString("TournamentType"));

            rs.close();
            ps.close();

            System.out.println("\n-------------- TOURNAMENTS --------------");
            ps = conn.prepareStatement(
                    "SELECT TournamentName FROM tournaments WHERE SportsID = (SELECT SportsID FROM teamss WHERE TeamID=?)"
            );
            ps.setInt(1, teamID);
            rs = ps.executeQuery();
            int count = 0;

            while (rs.next()) {
                count++;
                System.out.println(count + ". " + rs.getString("TournamentName"));
            }
            if (count == 0) {
                System.out.println("No Tournament Found.");
            }
            rs.close();
            ps.close();

            System.out.println("\n------------ MATCH STATISTICS ------------");
            ps = conn.prepareStatement("SELECT COUNT(*) TotalMatches FROM matches WHERE TeamAID=? OR TeamBID=?");
            ps.setInt(1, teamID);
            ps.setInt(2, teamID);
            rs = ps.executeQuery();
            int totalMatches = 0;

            if (rs.next()) {
                totalMatches = rs.getInt("TotalMatches");
            }
            rs.close();
            ps.close();

            ps = conn.prepareStatement("SELECT COUNT(*) Won FROM matches WHERE WinnerTeamID=?");
            ps.setInt(1, teamID);
            rs = ps.executeQuery();
            int won = 0;

            if (rs.next()) {
                won = rs.getInt("Won");
            }

            System.out.println("Matches Played : " + totalMatches);
            System.out.println("Matches Won    : " + won);
            System.out.println("Matches Lost   : " + (totalMatches - won));
            System.out.println("========================================================");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void updatePlayer() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                 UPDATE PLAYER");
            System.out.println("========================================================");
            System.out.print("Enter Player ID To Update : ");
            int playerID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement("SELECT * FROM players WHERE PlayerID=?");
            ps.setInt(1, playerID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Player Not Found.");
                return;
            }

            int teamID = validateTeamID();
            String name = validatePlayerName();
            int age = validateAge();
            String gender = validateGender();
            int jersey = validateJerseyNumber();
            String position = validatePosition();

            String contact;
            while (true) {
                contact = validateContact();
                if (isDuplicateField("SELECT PlayerID FROM players WHERE Contact=? AND PlayerID<>?", contact)) {
                    System.out.println("Contact Already Exists.");
                    continue;
                }
                break;
            }

            String email;
            while (true) {
                email = validateEmail();
                if (isDuplicateField("SELECT PlayerID FROM players WHERE Email=? AND PlayerID<>?", email)) {
                    System.out.println("Email Already Exists.");
                    continue;
                }
                break;
            }

            ps = conn.prepareStatement(
                    "UPDATE players SET TeamID=?, PlayerName=?, Age=?, Gender=?, JerseyNumber=?, Position=?, Contact=?, Email=? WHERE PlayerID=?"
            );
            ps.setInt(1, teamID);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, gender);
            ps.setInt(5, jersey);
            ps.setString(6, position);
            ps.setString(7, contact);
            ps.setString(8, email);
            ps.setInt(9, playerID);

            if (ps.executeUpdate() > 0) {
                System.out.println("\nPlayer Updated Successfully.");
            } else {
                System.out.println("Unable To Update Player.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void deletePlayer() {
        try {
            System.out.print("\nEnter Player ID : ");
            int playerID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement("SELECT PlayerName FROM players WHERE PlayerID=?");
            ps.setInt(1, playerID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Player Not Found.");
                return;
            }

            System.out.println("Player : " + rs.getString("PlayerName"));
            System.out.print("Confirm Delete (Y/N) : ");

            if (!sc.nextLine().equalsIgnoreCase("Y")) {
                System.out.println("Delete Cancelled.");
                return;
            }

            ps = conn.prepareStatement("DELETE FROM players WHERE PlayerID=?");
            ps.setInt(1, playerID);

            if (ps.executeUpdate() > 0) {
                System.out.println("\nPlayer Deleted Successfully.");
            } else {
                System.out.println("Unable To Delete Player.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void displayPlayer(ResultSet rs) throws SQLException {
        System.out.println("\n========================================================");
        System.out.println("Player ID      : " + rs.getInt("PlayerID"));
        System.out.println("Player Name    : " + rs.getString("PlayerName"));
        System.out.println("Team           : " + rs.getString("TeamName"));
        System.out.println("Sport          : " + rs.getString("SportName"));
        System.out.println("Age            : " + rs.getInt("Age"));
        System.out.println("Gender         : " + rs.getString("Gender"));
        System.out.println("Jersey Number  : " + rs.getInt("JerseyNumber"));
        System.out.println("Position       : " + rs.getString("Position"));
        System.out.println("Contact        : " + rs.getString("Contact"));
        System.out.println("Email          : " + rs.getString("Email"));
        System.out.println("========================================================");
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
