package operations;

import database.DBConnection;
import datastructure.DataStructure;
import entity.Score;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ScoreOperations {
    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;
    private Scanner sc;
    private DataStructure ds;

    public ScoreOperations() {
        conn = DBConnection.getConnection();
        sc = new Scanner(System.in);
        ds = new DataStructure();
    }

    // =========================================================
    // SCORE MENU
    // =========================================================

    public void scoreMenu() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("                SCORE MANAGEMENT");
            System.out.println("========================================================");
            System.out.println("1. Add Score");
            System.out.println("2. View Scores");
            System.out.println("3. Search Score");
            System.out.println("4. Score Profile");
            System.out.println("5. Update Score");
            System.out.println("6. Delete Score");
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
                    addScore();
                    break;
                case 2:
                    viewScores();
                    break;
                case 3:
                    searchScore();
                    break;
                case 4:
                    viewScoreProfile();
                    break;
                case 5:
                    updateScore();
                    break;
                case 6:
                    deleteScore();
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

    private int validateMatchID() {
        while (true) {
            System.out.print("Enter Match ID : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Match ID : ");
                sc.next();
            }
            int matchID = sc.nextInt();
            sc.nextLine();

            try {
                ps = conn.prepareStatement("SELECT MatchID FROM matches WHERE MatchID=?");
                ps.setInt(1, matchID);
                rs = ps.executeQuery();

                if (rs.next()) {
                    return matchID;
                }
                System.out.println("Match Not Found.");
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

    private int validateScore() {
        while (true) {
            System.out.print("Enter Score : ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Score : ");
                sc.next();
            }
            int score = sc.nextInt();
            sc.nextLine();

            if (score >= 0) {
                return score;
            }
            System.out.println("Score Cannot Be Negative.");
        }
    }

    private double validateDecimal(String message) {
        while (true) {
            System.out.print(message);
            while (!sc.hasNextDouble()) {
                System.out.print("Enter Valid Number : ");
                sc.next();
            }
            double value = sc.nextDouble();
            sc.nextLine();

            if (value >= 0) {
                return value;
            }
            System.out.println("Value Cannot Be Negative.");
        }
    }

    private int validateInteger(String message) {
        while (true) {
            System.out.print(message);
            while (!sc.hasNextInt()) {
                System.out.print("Enter Valid Number : ");
                sc.next();
            }
            int value = sc.nextInt();
            sc.nextLine();

            if (value >= 0) {
                return value;
            }
            System.out.println("Value Cannot Be Negative.");
        }
    }

    private String validateRemarks() {
        System.out.print("Enter Remarks : ");
        return sc.nextLine();
    }

    // =========================================================
    // CRUD METHODS
    // =========================================================

    private void addScore() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                  ADD SCORE");
            System.out.println("========================================================");

            Score score = new Score();
            int matchID = validateMatchID();
            int teamID = validateTeamID();

            ps = conn.prepareStatement("SELECT ScoreID FROM scores WHERE MatchID=? AND TeamID=?");
            ps.setInt(1, matchID);
            ps.setInt(2, teamID);
            rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Score Already Exists For This Team.");
                return;
            }

            score.setMatchID(matchID);
            score.setTeamID(teamID);
            score.setScore(validateScore());
            score.setWickets(validateInteger("Enter Wickets : "));
            score.setOvers(validateDecimal("Enter Overs : "));
            score.setSetsWon(validateInteger("Enter Sets Won : "));
            score.setGoals(validateInteger("Enter Goals : "));
            score.setRaidPoints(validateInteger("Enter Raid Points : "));
            score.setFouls(validateInteger("Enter Fouls : "));
            score.setNetRunRate(validateDecimal("Enter Net Run Rate : "));
            score.setGoalDifference(validateInteger("Enter Goal Difference : "));
            score.setRemarks(validateRemarks());

            ps = conn.prepareStatement(
                    "INSERT INTO scores (MatchID,TeamID,Score,Wickets,Overs,SetsWon,Goals,RaidPoints,Fouls,NetRunRate,GoalDifference,Remarks) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)"
            );
            ps.setInt(1, score.getMatchID());
            ps.setInt(2, score.getTeamID());
            ps.setInt(3, score.getScore());
            ps.setObject(4, score.getWickets());
            ps.setObject(5, score.getOvers());
            ps.setObject(6, score.getSetsWon());
            ps.setObject(7, score.getGoals());
            ps.setObject(8, score.getRaidPoints());
            ps.setObject(9, score.getFouls());
            ps.setObject(10, score.getNetRunRate());
            ps.setObject(11, score.getGoalDifference());
            ps.setString(12, score.getRemarks());

            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("\nScore Added Successfully.");
            } else {
                System.out.println("Unable To Add Score.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void viewScores() {
        try {
            ps = conn.prepareStatement(
                    "SELECT sc.ScoreID, sc.MatchID, tm.TeamName, sc.Score, sc.Wickets, sc.Overs, sc.SetsWon, sc.Goals, sc.RaidPoints, sc.NetRunRate FROM scores sc INNER JOIN teams tm ON sc.TeamID=tm.TeamID ORDER BY sc.ScoreID"
            );
            rs = ps.executeQuery();
            boolean found = false;

            System.out.println("\n================================================================================================================================================");
            System.out.printf("%-5s %-8s %-22s %-8s %-8s %-8s %-8s %-8s %-10s %-10s%n", "ID", "Match", "Team", "Score", "Wkt", "Overs", "Sets", "Goals", "Raid", "NRR");
            System.out.println("================================================================================================================================================");

            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-8d %-22s %-8d %-8s %-8s %-8s %-8s %-10s %-10s%n",
                        rs.getInt("ScoreID"),
                        rs.getInt("MatchID"),
                        rs.getString("TeamName"),
                        rs.getInt("Score"),
                        rs.getString("Wickets"),
                        rs.getString("Overs"),
                        rs.getString("SetsWon"),
                        rs.getString("Goals"),
                        rs.getString("RaidPoints"),
                        rs.getString("NetRunRate"));
            }

            if (!found) {
                System.out.println("No Score Records Found.");
            }
            System.out.println("================================================================================================================================================");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void searchScore() {
        int choice;
        do {
            System.out.println("\n========================================================");
            System.out.println("                 SEARCH SCORE");
            System.out.println("========================================================");
            System.out.println("1. Search By Score ID");
            System.out.println("2. Search By Match ID");
            System.out.println("3. Search By Team");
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
                    searchScoreByID();
                    break;
                case 2:
                    searchScoreByField("sc.MatchID", "Enter Match ID : ");
                    break;
                case 3:
                    searchScoreByField("tm.TeamName", "Enter Team Name : ");
                    break;
                case 4:
                    System.out.println("Returning...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 4);
    }

    private void searchScoreByID() {
        try {
            System.out.print("Enter Score ID : ");
            int scoreID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement("SELECT sc.*, tm.TeamName FROM scores sc INNER JOIN teams tm ON sc.TeamID=tm.TeamID WHERE sc.ScoreID=?");
            ps.setInt(1, scoreID);
            rs = ps.executeQuery();

            if (rs.next()) {
                displayScore(rs);
            } else {
                System.out.println("Score Not Found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void searchScoreByField(String column, String message) {
        try {
            System.out.print(message);
            String value = sc.nextLine();

            ps = conn.prepareStatement("SELECT sc.*, tm.TeamName FROM scores sc INNER JOIN teams tm ON sc.TeamID=tm.TeamID WHERE " + column + " LIKE ?");
            ps.setString(1, "%" + value + "%");
            rs = ps.executeQuery();
            boolean found = false;

            while (rs.next()) {
                found = true;
                displayScore(rs);
            }

            if (!found) {
                System.out.println("Score Not Found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } finally {
            closeResources();
        }
    }

    private void displayScore(ResultSet rs) throws SQLException {
        System.out.println("\n========================================================");
        System.out.println("                 SCORE DETAILS");
        System.out.println("========================================================");
        System.out.println("Score ID          : " + rs.getInt("ScoreID"));
        System.out.println("Match ID          : " + rs.getInt("MatchID"));
        System.out.println("Team              : " + rs.getString("TeamName"));
        System.out.println("Score             : " + rs.getInt("Score"));
        System.out.println("Wickets           : " + rs.getString("Wickets"));
        System.out.println("Overs             : " + rs.getString("Overs"));
        System.out.println("Sets Won          : " + rs.getString("SetsWon"));
        System.out.println("Goals             : " + rs.getString("Goals"));
        System.out.println("Raid Points       : " + rs.getString("RaidPoints"));
        System.out.println("Fouls             : " + rs.getString("Fouls"));
        System.out.println("Net Run Rate      : " + rs.getString("NetRunRate"));
        System.out.println("Goal Difference   : " + rs.getString("GoalDifference"));
        System.out.println("Remarks           : " + rs.getString("Remarks"));
        System.out.println("========================================================");
    }

    private void viewScoreProfile() {
        searchScoreByID();
    }

    private void updateScore() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                 UPDATE SCORE");
            System.out.println("========================================================");
            System.out.print("Enter Score ID : ");
            int scoreID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement("SELECT * FROM scores WHERE ScoreID=?");
            ps.setInt(1, scoreID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Score Not Found.");
                return;
            }

            int matchID = validateMatchID();
            int teamID = validateTeamID();

            Score score = new Score();
            score.setMatchID(matchID);
            score.setTeamID(teamID);
            score.setScore(validateScore());
            score.setWickets(validateInteger("Enter Wickets : "));
            score.setOvers(validateDecimal("Enter Overs : "));
            score.setSetsWon(validateInteger("Enter Sets Won : "));
            score.setGoals(validateInteger("Enter Goals : "));
            score.setRaidPoints(validateInteger("Enter Raid Points : "));
            score.setFouls(validateInteger("Enter Fouls : "));
            score.setNetRunRate(validateDecimal("Enter Net Run Rate : "));
            score.setGoalDifference(validateInteger("Enter Goal Difference : "));
            score.setRemarks(validateRemarks());

            ps = conn.prepareStatement(
                    "UPDATE scores SET MatchID=?,TeamID=?,Score=?,Wickets=?,Overs=?,SetsWon=?,Goals=?,RaidPoints=?,Fouls=?,NetRunRate=?,GoalDifference=?,Remarks=? WHERE ScoreID=?"
            );
            ps.setInt(1, score.getMatchID());
            ps.setInt(2, score.getTeamID());
            ps.setInt(3, score.getScore());
            ps.setObject(4, score.getWickets());
            ps.setObject(5, score.getOvers());
            ps.setObject(6, score.getSetsWon());
            ps.setObject(7, score.getGoals());
            ps.setObject(8, score.getRaidPoints());
            ps.setObject(9, score.getFouls());
            ps.setObject(10, score.getNetRunRate());
            ps.setObject(11, score.getGoalDifference());
            ps.setString(12, score.getRemarks());
            ps.setInt(13, scoreID);

            if (ps.executeUpdate() > 0) {
                PreparedStatement updateMatch = conn.prepareStatement("UPDATE matches SET Status='Completed' WHERE MatchID=?");
                updateMatch.setInt(1, matchID);
                updateMatch.executeUpdate();
                updateMatch.close();

                System.out.println("\nScore Updated Successfully.");
                System.out.println("Match Status Updated To Completed.");
            } else {
                System.out.println("Unable To Update Score.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getLocalizedMessage());
        } finally {
            closeResources();
        }
    }

    private void deleteScore() {
        try {
            System.out.println("\n========================================================");
            System.out.println("                 DELETE SCORE");
            System.out.println("========================================================");
            System.out.print("Enter Score ID : ");
            int scoreID = sc.nextInt();
            sc.nextLine();

            ps = conn.prepareStatement("SELECT ScoreID FROM scores WHERE ScoreID=?");
            ps.setInt(1, scoreID);
            rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Score Not Found.");
                return;
            }

            System.out.print("Confirm Delete (Y/N) : ");
            String confirm = sc.nextLine();

            if (!confirm.equalsIgnoreCase("Y")) {
                System.out.println("Delete Cancelled.");
                return;
            }

            ps = conn.prepareStatement("DELETE FROM scores WHERE ScoreID=?");
            ps.setInt(1, scoreID);

            if (ps.executeUpdate() > 0) {
                System.out.println("\nScore Deleted Successfully.");
            } else {
                System.out.println("Unable To Delete Score.");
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