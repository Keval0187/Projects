package operations;

import database.DBConnection;
import datastructure.DataStructure;
import entity.Match;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class MatchOperations {
    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;
    private Scanner sc;
    private DataStructure ds;

    public MatchOperations() {
        conn = DBConnection.getConnection();
        sc = new Scanner(System.in);
        ds = new DataStructure();
    }

    // =========================================================
    // MATCH MENU
    // =========================================================

    public void matchMenu() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("                MATCH MANAGEMENT");
            System.out.println("========================================================");
            System.out.println("1. Add Match");
            System.out.println("2. View Matches");
            System.out.println("3. Search Match");
            System.out.println("4. Match Profile");
            System.out.println("5. Update Match");
            System.out.println("6. Delete Match");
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
                    addMatch();
                    break;
                case 2:
                    viewMatches();
                    break;
                case 3:
                    searchMatch();
                    break;
                case 4:
                    viewMatchProfile();
                    break;
                case 5:
                    updateMatch();
                    break;
                case 6:
                    deleteMatch();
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

    private int validateTeamID(String message) {
        while (true) {
            System.out.print(message);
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

    private String validateDate() {
        while (true) {
            System.out.print("Enter Match Date (YYYY-MM-DD) : ");
            String date = sc.nextLine().trim();

            if (date.matches("\\d{4}-\\d{2}-\\d{2}")) {
                return date;
            }
            System.out.println("Invalid Date Format.");
        }
    }

    private String validateTime() {
        while (true) {
            System.out.print("Enter Match Time (HH:MM:SS) : ");
            String time = sc.nextLine().trim();

            if (time.matches("\\d{2}:\\d{2}:\\d{2}")) {
                return time;
            }
            System.out.println("Invalid Time Format.");
        }
    }

    private String validateStatus() {
        while (true) {
            System.out.print("Enter Status (Scheduled/Live/Completed) : ");
            String status = sc.nextLine().trim();

            if (status.equalsIgnoreCase("Scheduled")) return "Scheduled";
            if (status.equalsIgnoreCase("Live")) return "Live";
            if (status.equalsIgnoreCase("Completed")) return "Completed";
            System.out.println("Invalid Status.");
        }
    }

    private String validateStatusForUpdate() {
        while (true) {
            System.out.print("Enter Status (Scheduled/Live/Completed) : ");
            String status = sc.nextLine().trim();

            if (status.equalsIgnoreCase("Scheduled")) return "Scheduled";
            if (status.equalsIgnoreCase("Live")) return "Live";
            if (status.equalsIgnoreCase("Completed")) return "Completed";
            System.out.println("Invalid Status.");
        }
    }

    private String validateMatchType() {
        while (true) {
            System.out.print("Enter Match Type (League/Knockout/Round Robin/Semi Final/Final) : ");
            String type = sc.nextLine().trim();

            if (type.equalsIgnoreCase("League")) return "League";
            if (type.equalsIgnoreCase("Knockout")) return "Knockout";
            if (type.equalsIgnoreCase("Round Robin")) return "Round Robin";
            if (type.equalsIgnoreCase("Semi Final")) return "Semi Final";
            if (type.equalsIgnoreCase("Final")) return "Final";
            System.out.println("Invalid Match Type.");
        }
    }

    private String validateRound() {
        while (true) {
            System.out.print("Enter Round : ");
            String round = sc.nextLine().trim();

            if (!round.isEmpty()) {
                return round;
            }
            System.out.println("Round Cannot Be Empty.");
        }
    }

    // =========================================================
    // CRUD METHODS
    // =========================================================

    private void addMatch() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                  ADD MATCH");
            System.out.println("========================================================");

            Match match = new Match();
            int tournamentID = validateTournamentID();
            int venueID = validateVenueID();
            int team1ID = validateTeamID("Enter Team 1 ID : ");
            int team2ID;

            while (true) {
                team2ID = validateTeamID("Enter Team 2 ID : ");
                if (team1ID == team2ID) {
                    System.out.println("Both Teams Cannot Be Same.");
                    continue;
                }
                break;
            }

            match.setTournamentID(tournamentID);
            match.setVenueID(venueID);
            match.setTeam1ID(team1ID);
            match.setTeam2ID(team2ID);
            match.setMatchDate(validateDate());
            match.setMatchTime(validateTime());
            match.setStatus(validateStatus());
            match.setWinnerTeamID(null);
            match.setMatchType(validateMatchType());
            match.setRound(validateRound());

            ps = conn.prepareStatement(
                    "INSERT INTO matches (TournamentID,VenueID,Team1ID,Team2ID,MatchDate,MatchTime,Status,WinnerTeamID,MatchType,Round) VALUES (?,?,?,?,?,?,?,?,?,?)"
            );
            ps.setInt(1, match.getTournamentID());
            ps.setInt(2, match.getVenueID());
            ps.setInt(3, match.getTeam1ID());
            ps.setInt(4, match.getTeam2ID());
            ps.setString(5, match.getMatchDate());
            ps.setString(6, match.getMatchTime());
            ps.setString(7, match.getStatus());
            ps.setNull(8, java.sql.Types.INTEGER);
            ps.setString(9, match.getMatchType());
            ps.setString(10, match.getRound());

            int result = ps.executeUpdate();
            if (result > 0) {
                ds.pushMatch(match);
                System.out.println("\nMatch Added Successfully.");
            } else {
                System.out.println("Unable To Add Match.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void viewMatches() {
        try {
            ds.getMatchHistory().clear();
            ps = conn.prepareStatement(
                    "SELECT m.MatchID, t.TournamentName, v.VenueName, t1.TeamName AS Team1, t2.TeamName AS Team2, m.MatchDate, m.MatchTime, m.MatchType, m.Round, m.Status " +
                            "FROM matches m INNER JOIN tournaments t ON m.TournamentID=t.TournamentID INNER JOIN venues v ON m.VenueID=v.VenueID " +
                            "INNER JOIN teams t1 ON m.Team1ID=t1.TeamID INNER JOIN teams t2 ON m.Team2ID=t2.TeamID ORDER BY m.MatchID"
            );
            rs = ps.executeQuery();
            boolean found = false;

            System.out.println("\n==============================================================================================================================================================================");
            System.out.printf("%-5s %-22s %-18s %-20s %-20s %-12s %-10s %-15s %-15s %-12s%n", "ID", "Tournament", "Venue", "Team 1", "Team 2", "Date", "Time", "Type", "Round", "Status");
            System.out.println("==============================================================================================================================================================================");

            while (rs.next()) {
                found = true;
                Match match = new Match();
                match.setMatchID(rs.getInt("MatchID"));
                ds.pushMatch(match);

                System.out.printf("%-5d %-22s %-18s %-20s %-20s %-12s %-10s %-15s %-15s %-12s%n",
                        rs.getInt("MatchID"),
                        rs.getString("TournamentName"),
                        rs.getString("VenueName"),
                        rs.getString("Team1"),
                        rs.getString("Team2"),
                        rs.getString("MatchDate"),
                        rs.getString("MatchTime"),
                        rs.getString("MatchType"),
                        rs.getString("Round"),
                        rs.getString("Status"));
            }

            if (!found) {
                System.out.println("No Match Records Found.");
            }
            System.out.println("==============================================================================================================================================================================");
            System.out.println("Total Matches : " + ds.totalMatches());
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void searchMatch() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("                  SEARCH MATCH");
            System.out.println("========================================================");
            System.out.println("1. Search By Match ID");
            System.out.println("2. Search By Tournament");
            System.out.println("3. Search By Team");
            System.out.println("4. Search By Venue");
            System.out.println("5. Search By Status");
            System.out.println("6. Back");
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
                    searchMatchByID();
                    break;
                case 2:
                    searchMatchByField("t.TournamentName", "Enter Tournament Name : ");
                    break;
                case 3:
                    searchMatchByField("t1.TeamName", "Enter Team Name : ");
                    break;
                case 4:
                    searchMatchByField("v.VenueName", "Enter Venue Name : ");
                    break;
                case 5:
                    searchMatchByField("m.Status", "Enter Status : ");
                    break;
                case 6:
                    System.out.println("Returning...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 6);
    }

    private void searchMatchByID() {
        try {
            System.out.print("Enter Match ID : ");
            int matchID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement(
                    "SELECT m.MatchID, t.TournamentName, v.VenueName, t1.TeamName AS Team1, t2.TeamName AS Team2, m.MatchDate, m.MatchTime, m.MatchType, m.Round, m.Status " +
                            "FROM matches m INNER JOIN tournaments t ON m.TournamentID=t.TournamentID INNER JOIN venues v ON m.VenueID=v.VenueID " +
                            "INNER JOIN teams t1 ON m.Team1ID=t1.TeamID INNER JOIN teams t2 ON m.Team2ID=t2.TeamID WHERE m.MatchID=?"
            );
            ps.setInt(1, matchID);
            rs = ps.executeQuery();

            if (rs.next()) {
                displayMatch(rs);
            } else {
                System.out.println("Match Not Found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void searchMatchByField(String column, String message) {
        try {
            System.out.print(message);
            String value = sc.nextLine();

            ps = conn.prepareStatement(
                    "SELECT m.MatchID, t.TournamentName, v.VenueName, t1.TeamName AS Team1, t2.TeamName AS Team2, m.MatchDate, m.MatchTime, m.MatchType, m.Round, m.Status " +
                            "FROM matches m INNER JOIN tournaments t ON m.TournamentID=t.TournamentID INNER JOIN venues v ON m.VenueID=v.VenueID " +
                            "INNER JOIN teams t1 ON m.Team1ID=t1.TeamID INNER JOIN teams t2 ON m.Team2ID=t2.TeamID WHERE " + column + " LIKE ? ORDER BY m.MatchDate"
            );
            ps.setString(1, "%" + value + "%");
            rs = ps.executeQuery();
            boolean found = false;

            while (rs.next()) {
                found = true;
                displayMatch(rs);
            }

            if (!found) {
                System.out.println("Match Not Found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void displayMatch(ResultSet rs) throws SQLException {
        System.out.println("\n========================================================");
        System.out.println("                  MATCH DETAILS");
        System.out.println("========================================================");
        System.out.println("Match ID      : " + rs.getInt("MatchID"));
        System.out.println("Tournament    : " + rs.getString("TournamentName"));
        System.out.println("Venue         : " + rs.getString("VenueName"));
        System.out.println("Team 1        : " + rs.getString("Team1"));
        System.out.println("Team 2        : " + rs.getString("Team2"));
        System.out.println("Match Date    : " + rs.getString("MatchDate"));
        System.out.println("Match Time    : " + rs.getString("MatchTime"));
        System.out.println("Match Type    : " + rs.getString("MatchType"));
        System.out.println("Round         : " + rs.getString("Round"));
        System.out.println("Status        : " + rs.getString("Status"));
        System.out.println("========================================================");
    }

    private void viewMatchProfile() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                  MATCH PROFILE");
            System.out.println("========================================================");
            System.out.print("Enter Match ID : ");
            int matchID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement(
                    "SELECT m.MatchID, t.TournamentName, s.SportName, v.VenueName, tm1.TeamName AS Team1, tm2.TeamName AS Team2, wt.TeamName AS WinnerTeam, m.MatchDate, m.MatchTime, m.MatchType, m.Round, m.Status " +
                            "FROM matches m INNER JOIN tournaments t ON m.TournamentID=t.TournamentID INNER JOIN sports s ON t.SportID=s.SportsID INNER JOIN venues v ON m.VenueID=v.VenueID " +
                            "INNER JOIN teams tm1 ON m.Team1ID=tm1.TeamID INNER JOIN teams tm2 ON m.Team2ID=tm2.TeamID LEFT JOIN teams wt ON m.WinnerTeamID=wt.TeamID WHERE m.MatchID=?"
            );
            ps.setInt(1, matchID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Match Not Found.");
                return;
            }

            System.out.println("\n========================================================");
            System.out.println("                 MATCH INFORMATION");
            System.out.println("========================================================");
            System.out.println("Match ID        : " + rs.getInt("MatchID"));
            System.out.println("Tournament      : " + rs.getString("TournamentName"));
            System.out.println("Sport           : " + rs.getString("SportName"));
            System.out.println("Venue           : " + rs.getString("VenueName"));
            System.out.println("Team 1          : " + rs.getString("Team1"));
            System.out.println("Team 2          : " + rs.getString("Team2"));

            String winner = rs.getString("WinnerTeam");
            if (winner == null) {
                winner = "Not Decided";
            }

            System.out.println("Winner          : " + winner);
            System.out.println("Match Date      : " + rs.getString("MatchDate"));
            System.out.println("Match Time      : " + rs.getString("MatchTime"));
            System.out.println("Match Type      : " + rs.getString("MatchType"));
            System.out.println("Round           : " + rs.getString("Round"));
            System.out.println("Status          : " + rs.getString("Status"));
            System.out.println("========================================================");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void updateMatch() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                  UPDATE MATCH");
            System.out.println("========================================================");
            System.out.print("Enter Match ID : ");
            int matchID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement("SELECT * FROM matches WHERE MatchID=?");
            ps.setInt(1, matchID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Match Not Found.");
                return;
            }

            int tournamentID = validateTournamentID();
            int venueID = validateVenueID();
            int team1ID = validateTeamID("Enter Team 1 ID : ");
            int team2ID;

            while (true) {
                team2ID = validateTeamID("Enter Team 2 ID : ");
                if (team1ID == team2ID) {
                    System.out.println("Both Teams Cannot Be Same.");
                    continue;
                }
                break;
            }

            String matchDate = validateDate();
            String matchTime = validateTime();
            String status = validateStatusForUpdate();
            int winnerTeamID = 0;

            if (status.equalsIgnoreCase("Completed")) {
                while (true) {
                    winnerTeamID = validateTeamID("Enter Winner Team ID : ");
                    if (winnerTeamID == team1ID || winnerTeamID == team2ID) {
                        break;
                    }
                    System.out.println("Winner Must Be Team 1 Or Team 2.");
                }
            }

            String matchType = validateMatchType();
            String round = validateRound();

            ps = conn.prepareStatement(
                    "UPDATE matches SET TournamentID=?,VenueID=?,Team1ID=?,Team2ID=?,MatchDate=?,MatchTime=?,Status=?,WinnerTeamID=?,MatchType=?,Round=? WHERE MatchID=?"
            );
            ps.setInt(1, tournamentID);
            ps.setInt(2, venueID);
            ps.setInt(3, team1ID);
            ps.setInt(4, team2ID);
            ps.setString(5, matchDate);
            ps.setString(6, matchTime);
            ps.setString(7, status);

            if (winnerTeamID == 0) {
                ps.setNull(8, java.sql.Types.INTEGER);
            } else {
                ps.setInt(8, winnerTeamID);
            }

            ps.setString(9, matchType);
            ps.setString(10, round);
            ps.setInt(11, matchID);

            if (ps.executeUpdate() > 0) {
                System.out.println("\nMatch Updated Successfully.");
            } else {
                System.out.println("Unable To Update Match.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void deleteMatch() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                  DELETE MATCH");
            System.out.println("========================================================");
            System.out.print("Enter Match ID : ");
            int matchID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement("SELECT MatchID FROM matches WHERE MatchID=?");
            ps.setInt(1, matchID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Match Not Found.");
                return;
            }

            System.out.print("Confirm Delete (Y/N) : ");
            String confirm = sc.nextLine();

            if (!confirm.equalsIgnoreCase("Y")) {
                System.out.println("Delete Cancelled.");
                return;
            }

            ps = conn.prepareStatement("DELETE FROM matches WHERE MatchID=?");
            ps.setInt(1, matchID);

            if (ps.executeUpdate() > 0) {
                System.out.println("\nMatch Deleted Successfully.");
            } else {
                System.out.println("Unable To Delete Match.");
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