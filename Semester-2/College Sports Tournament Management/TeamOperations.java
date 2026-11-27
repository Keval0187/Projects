package operations;

import database.DBConnection;
import datastructure.DataStructure;
import entity.Team;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class TeamOperations {
    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;
    private Scanner sc;
    private DataStructure ds;

    public TeamOperations() {
        conn = DBConnection.getConnection();
        sc = new Scanner(System.in);
        ds = new DataStructure();
    }

    public void teamMenu() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("               TEAM MANAGEMENT");
            System.out.println("========================================================");
            System.out.println("1. Add Team");
            System.out.println("2. View Teams");
            System.out.println("3. Search Team");
            System.out.println("4. View Team Profile");
            System.out.println("5. UPDATE teamss");
            System.out.println("6. Delete Team");
            System.out.println("7. Back");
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
                    addTeam();
                    break;
                case 2:
                    viewTeams();
                    break;
                case 3:
                    searchTeam();
                    break;
                case 4:
                    viewTeamProfile();
                    break;
                case 5:
                    updateTeam();
                    break;
                case 6:
                    deleteTeam();
                    break;
                case 7:
                    System.out.println("\nReturning To Main Menu...");
                    break;
                default:
                    System.out.println("\nInvalid Choice.");
            }
        } while (choice != 7);
    }

    private String validateTeamName() {
        String teamName;
        while (true) {
            System.out.print("Enter Team Name : ");
            teamName = sc.nextLine().trim();

            if (teamName.isEmpty()) {
                System.out.println("Team Name Cannot Be Empty.");
                continue;
            }
            if (!teamName.matches("[A-Za-z0-9 ]+")) {
                System.out.println("Only Alphabets, Numbers And Spaces Are Allowed.");
                continue;
            }
            return teamName;
        }
    }

    private String validateCoachName() {
        String coachName;
        while (true) {
            System.out.print("Enter Coach Name : ");
            coachName = sc.nextLine().trim();

            if (coachName.isEmpty()) {
                System.out.println("Coach Name Cannot Be Empty.");
                continue;
            }
            if (!coachName.matches("[A-Za-z ]+")) {
                System.out.println("Only Alphabets Are Allowed.");
                continue;
            }
            return coachName;
        }
    }

    private int validateCaptainID() {
        while (true) {
            System.out.print("Enter Captain ID : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Player ID : ");
                sc.next();
            }
            int captainID = sc.nextInt();
            sc.nextLine();

            if (captainID <= 0) {
                System.out.println("Invalid Captain ID.");
                continue;
            }
            return captainID;
        }
    }

    private String validateDepartment() {
        String department;
        while (true) {
            System.out.print("Enter Department : ");
            department = sc.nextLine().trim();

            if (department.isEmpty()) {
                System.out.println("Department Cannot Be Empty.");
                continue;
            }
            return department;
        }
    }

    private int validateTotalplayers() {
        while (true) {
            System.out.print("Enter Total Players : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Number : ");
                sc.next();
            }
            int Totalplayers = sc.nextInt();
            sc.nextLine();

            if (Totalplayers < 1 || Totalplayers > 30) {
                System.out.println("Players Must Be Between 1 And 30.");
                continue;
            }
            return Totalplayers;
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
                String query = "SELECT SportsID FROM sports WHERE SportsID=?";
                ps = conn.prepareStatement(query);
                ps.setInt(1, SportsID);
                rs = ps.executeQuery();

                if (rs.next()) {
                    return SportsID;
                }
                System.out.println("Sport ID Not Found.");
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private boolean isDuplicateTeam(String teamName) {
        try {
            String query = "SELECT TeamName FROM teams WHERE TeamName=?";
            ps = conn.prepareStatement(query);
            ps.setString(1, teamName);
            rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    private void addTeam() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                 ADD NEW TEAM");
            System.out.println("========================================================");

            Team team = new Team();
            String teamName;

            while (true) {
                teamName = validateTeamName();
                if (isDuplicateTeam(teamName)) {
                    System.out.println("Team Already Exists.");
                    continue;
                }
                break;
            }

            team.setTeamName(teamName);
            team.setSportsID(validateSportsID());
            team.setCaptainID(validateCaptainID());
            team.setCoachName(validateCoachName());
            team.setDepartment(validateDepartment());
            team.setTotalplayers(validateTotalplayers());
            team.setStatus(validateStatus());

            String query = "INSERT INTO teams (SportsID, TeamName, CaptainID, CoachName, Department, Totalplayers, Status) VALUES (?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(query);
            ps.setInt(1, team.getSportsID());
            ps.setString(2, team.getTeamName());
            ps.setInt(3, team.getCaptainID());
            ps.setString(4, team.getCoachName());
            ps.setString(5, team.getDepartment());
            ps.setInt(6, team.getTotalplayers());
            ps.setString(7, team.getStatus());

            int result = ps.executeUpdate();
            if (result > 0) {
                ds.addTeam(team);
                System.out.println("\n========================================================");
                System.out.println("Team Added Successfully.");
                System.out.println("========================================================");
            } else {
                System.out.println("Unable To Add Team.");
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

    private void viewTeams() {
        try {
            ds.getTeamList().clear();
            String query =
                    "SELECT t.TeamID, t.TeamName, s.SportName, " +
                            "t.CaptainName, t.CoachName, t.Department, " +
                            "t.TotalPlayers, t.Status " +
                            "FROM teams t " +
                            "INNER JOIN sports s ON t.SportID = s.SportsID " +
                            "ORDER BY t.TeamID";
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();

            System.out.println("\n========================================================================================================================================");
            System.out.printf("%-8s %-20s %-15s %-20s %-20s %-15s %-10s %-10s%n", "ID", "Team", "Sport", "Captain", "Coach", "Department", "Players", "Status");
            System.out.println("========================================================================================================================================");

            boolean found = false;
            while (rs.next()) {

                found = true;

                Team team = new Team();
                team.setTeamID(rs.getInt("TeamID"));
                team.setTeamName(rs.getString("TeamName"));

                ds.addTeam(team);

                System.out.printf("%-8d %-20s %-15s %-20s %-20s %-15s %-10d %-10s%n",
                        rs.getInt("TeamID"),
                        rs.getString("TeamName"),
                        rs.getString("SportName"),
                        rs.getString("CaptainName"),
                        rs.getString("CoachName"),
                        rs.getString("Department"),
                        rs.getInt("TotalPlayers"),
                        rs.getString("Status"));

            }

            if (!found) {
                System.out.println("No Team Records Found.");
            }
            System.out.println("========================================================================================================================================");
            System.out.println("Total Teams : " + ds.totalTeams());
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

    private void searchTeam() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("                 SEARCH TEAM");
            System.out.println("========================================================");
            System.out.println("1. Search By Team ID");
            System.out.println("2. Search By Team Name");
            System.out.println("3. Search By Coach Name");
            System.out.println("4. Search By Sport");
            System.out.println("5. Back");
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
                    searchTeamByID();
                    break;
                case 2:
                    searchTeamByName();
                    break;
                case 3:
                    searchTeamByCoach();
                    break;
                case 4:
                    searchTeamBySport();
                    break;
                case 5:
                    System.out.println("Returning...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 5);
    }

    private void searchTeamByID() {
        try {
            System.out.print("Enter Team ID : ");
            int teamID = sc.nextInt();
            sc.nextLine();

            String query = "SELECT t.TeamID,t.TeamName,s.SportName,p.PlayerName AS CaptainName,t.CoachName,t.Department,t.Totalplayers,t.Status "
                    + "FROM teams t JOIN sports s ON t.SportID=s.SportsID LEFT JOIN players p ON t.CaptainID=p.PlayerID WHERE t.TeamID=?";
            ps = conn.prepareStatement(query);
            ps.setInt(1, teamID);
            rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n================ TEAM DETAILS ================");
                System.out.println("Team ID      : " + rs.getInt("TeamID"));
                System.out.println("Team Name    : " + rs.getString("TeamName"));
                System.out.println("Sport        : " + rs.getString("SportName"));
                System.out.println("Captain      : " + rs.getString("CaptainName"));
                System.out.println("Coach        : " + rs.getString("CoachName"));
                System.out.println("Department   : " + rs.getString("Department"));
                System.out.println("Players      : " + rs.getInt("Totalplayers"));
                System.out.println("Status       : " + rs.getString("Status"));
            } else {
                System.out.println("Team Not Found.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void searchTeamByName() {
        searchTeamByField("t.TeamName", "Enter Team Name : ");
    }

    private void searchTeamByCoach() {
        searchTeamByField("t.CoachName", "Enter Coach Name : ");
    }

    private void searchTeamBySport() {
        searchTeamByField("s.SportName", "Enter Sport Name : ");
    }

    private void searchTeamByField(String column, String message) {
        try {
            System.out.print(message);
            String value = sc.nextLine();

            String query = "SELECT t.TeamID,t.TeamName,s.SportName,p.PlayerName AS CaptainName,t.CoachName,t.Department,t.Totalplayers,t.Status "
                    + "FROM teams t JOIN sports s ON t.SportID=s.SportsID LEFT JOIN players p ON t.CaptainID=p.PlayerID WHERE " + column + " LIKE ?";
            ps = conn.prepareStatement(query);
            ps.setString(1, "%" + value + "%");
            rs = ps.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("\n----------------------------------------");
                System.out.println("Team ID    : " + rs.getInt("TeamID"));
                System.out.println("Team Name  : " + rs.getString("TeamName"));
                System.out.println("Sport      : " + rs.getString("SportName"));
                System.out.println("Captain    : " + rs.getString("CaptainName"));
                System.out.println("Coach      : " + rs.getString("CoachName"));
                System.out.println("Department : " + rs.getString("Department"));
                System.out.println("Players    : " + rs.getInt("Totalplayers"));
                System.out.println("Status     : " + rs.getString("Status"));
            }

            if (!found) {
                System.out.println("No Team Found.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void viewTeamProfile() {
        try {
            System.out.println("\n========================================================");
            System.out.println("               TEAM PROFILE");
            System.out.println("========================================================");
            System.out.print("Enter Team ID : ");
            int teamID = sc.nextInt();
            sc.nextLine();

            String query = "SELECT t.TeamID, t.TeamName, s.SportName, p.PlayerName AS CaptainName, t.CoachName, t.Department, t.Totalplayers, t.Status "
                    + "FROM teams t JOIN sports s ON t.SportID=s.SportsID LEFT JOIN players p ON t.CaptainID=p.PlayerID WHERE t.TeamID=?";
            ps = conn.prepareStatement(query);
            ps.setInt(1, teamID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Team Not Found.");
                return;
            }

            System.out.println("\n========================================================");
            System.out.println("TEAM DETAILS");
            System.out.println("========================================================");
            System.out.println("Team ID        : " + rs.getInt("TeamID"));
            System.out.println("Team Name      : " + rs.getString("TeamName"));
            System.out.println("Sport          : " + rs.getString("SportName"));
            System.out.println("Captain        : " + rs.getString("CaptainName"));
            System.out.println("Coach          : " + rs.getString("CoachName"));
            System.out.println("Department     : " + rs.getString("Department"));
            System.out.println("Total Players  : " + rs.getInt("Totalplayers"));
            System.out.println("Status         : " + rs.getString("Status"));

            rs.close();
            ps.close();

            System.out.println("\n--------------- PLAYER LIST ----------------");
            query = "SELECT PlayerID, PlayerName, Position FROM players WHERE TeamID=? ORDER BY PlayerName";
            ps = conn.prepareStatement(query);
            ps.setInt(1, teamID);
            rs = ps.executeQuery();

            int count = 1;
            while (rs.next()) {
                System.out.println(count + ". " + rs.getString("PlayerName") + " (" + rs.getString("Position") + ")");
                count++;
            }

            rs.close();
            ps.close();

            System.out.println("\n--------------- TOURNAMENTS ----------------");
            query = "SELECT t.TournamentName FROM tournaments t JOIN tournamentregistrations tr ON t.TournamentID = tr.TournamentID WHERE tr.TeamID=?";
            ps = conn.prepareStatement(query);
            ps.setInt(1, teamID);
            rs = ps.executeQuery();

            count = 1;
            while (rs.next()) {
                System.out.println(count + ". " + rs.getString("TournamentName"));
                count++;
            }

            if (count == 1) {
                System.out.println("No Tournament Registered.");
            }
            System.out.println("\n========================================================");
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

    private void updateTeam() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                UPDATE teams");
            System.out.println("========================================================");
            System.out.print("Enter Team ID : ");
            int teamID = sc.nextInt();
            sc.nextLine();

            String checkQuery = "SELECT * FROM teams WHERE TeamID=?";
            ps = conn.prepareStatement(checkQuery);
            ps.setInt(1, teamID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Team Not Found.");
                return;
            }

            System.out.println("\nCurrent Team Details");
            System.out.println("--------------------------------------------");
            System.out.println("Team Name : " + rs.getString("TeamName"));
            System.out.println("Coach     : " + rs.getString("CoachName"));
            System.out.println("Department: " + rs.getString("Department"));
            System.out.println("--------------------------------------------");

            Team team = new Team();
            team.setTeamID(teamID);
            String teamName;

            while (true) {
                teamName = validateTeamName();
                String query = "SELECT TeamID FROM teams WHERE TeamName=? AND TeamID<>?";
                PreparedStatement temp = conn.prepareStatement(query);
                temp.setString(1, teamName);
                temp.setInt(2, teamID);
                ResultSet result = temp.executeQuery();

                if (result.next()) {
                    System.out.println("Team Already Exists.");
                } else {
                    result.close();
                    temp.close();
                    break;
                }
                result.close();
                temp.close();
            }

            team.setTeamName(teamName);
            team.setSportsID(validateSportsID());
            team.setCaptainID(validateCaptainID());
            team.setCoachName(validateCoachName());
            team.setDepartment(validateDepartment());
            team.setTotalplayers(validateTotalplayers());
            team.setStatus(validateStatus());

            String updateQuery = "UPDATE teams SET SportsID=?, TeamName=?, CaptainID=?, CoachName=?, Department=?, Totalplayers=?, Status=? WHERE TeamID=?";
            ps = conn.prepareStatement(updateQuery);
            ps.setInt(1, team.getSportsID());
            ps.setString(2, team.getTeamName());
            ps.setInt(3, team.getCaptainID());
            ps.setString(4, team.getCoachName());
            ps.setString(5, team.getDepartment());
            ps.setInt(6, team.getTotalplayers());
            ps.setString(7, team.getStatus());
            ps.setInt(8, teamID);

            int update = ps.executeUpdate();
            if (update > 0) {
                System.out.println("\n========================================================");
                System.out.println("Team Updated Successfully.");
                System.out.println("========================================================");
            } else {
                System.out.println("Unable To UPDATE teams.");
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

    private void deleteTeam() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                 DELETE TEAM");
            System.out.println("========================================================");
            System.out.print("Enter Team ID : ");
            int teamID = sc.nextInt();
            sc.nextLine();

            String checkQuery = "SELECT * FROM teams WHERE TeamID=?";
            ps = conn.prepareStatement(checkQuery);
            ps.setInt(1, teamID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Team Not Found.");
                return;
            }

            System.out.println("\nCurrent Team Details");
            System.out.println("--------------------------------------------------------");
            System.out.println("Team ID          : " + rs.getInt("TeamID"));
            System.out.println("Team Name        : " + rs.getString("TeamName"));
            System.out.println("Coach            : " + rs.getString("CoachName"));
            System.out.println("Department       : " + rs.getString("Department"));
            System.out.println("Status           : " + rs.getString("Status"));
            System.out.println("--------------------------------------------------------");
            System.out.print("\nAre You Sure You Want To Delete This Team? (Y/N) : ");
            String confirm = sc.nextLine();

            if (!confirm.equalsIgnoreCase("Y")) {
                System.out.println("Delete Operation Cancelled.");
                return;
            }

            String deleteQuery = "DELETE FROM teamss WHERE TeamID=?";
            ps = conn.prepareStatement(deleteQuery);
            ps.setInt(1, teamID);

            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("\n========================================================");
                System.out.println("Team Deleted Successfully.");
                System.out.println("========================================================");
            } else {
                System.out.println("Unable To Delete Team.");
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