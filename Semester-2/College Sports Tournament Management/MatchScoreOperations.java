package operations;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class MatchScoreOperations {
    private final Scanner sc = new Scanner(System.in);
    private final Connection con;

    public MatchScoreOperations() {
        con = DBConnection.getConnection();
    }

    public void matchScoreMenu() {
        while (true) {
            System.out.println("\n======================================");
            System.out.println("      MATCH SCORE MANAGEMENT");
            System.out.println("======================================");
            System.out.println("1. Add Match Score");
            System.out.println("2. View All Match Scores");
            System.out.println("3. Search Match Score");
            System.out.println("4. Update Match Score");
            System.out.println("5. Delete Match Score");
            System.out.println("0. Back");
            System.out.println("======================================");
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
                    addMatchScore();
                    break;
                case 2:
                    viewMatchScores();
                    break;
                case 3:
                    searchMatchScore();
                    break;
                case 4:
                    updateMatchScore();
                    break;
                case 5:
                    deleteMatchScore();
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

    private boolean isMatchExists(int matchId) {
        String sql = "SELECT MatchID FROM matches WHERE MatchID = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, matchId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
        return false;
    }

    private boolean isScoreAlreadyAdded(int matchId) {
        String sql = "SELECT ScoreID FROM match_scores WHERE MatchID = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, matchId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
        return false;
    }

    private boolean isWinnerTeamValid(int matchId, int winnerTeamId) {
        String sql = "SELECT * FROM matches\n" +
                "WHERE MatchID=?\n" +
                "AND (Team1ID=? OR Team2ID=?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, matchId);
            ps.setInt(2, winnerTeamId);
            ps.setInt(3, winnerTeamId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
        return false;
    }

    // ==========================
    // CRUD METHODS
    // ==========================

    public void addMatchScore() {
        try {
            System.out.println("\n========== ADD MATCH SCORE ==========");
            int matchId;

            while (true) {
                System.out.print("Enter Match ID : ");
                matchId = Integer.parseInt(sc.nextLine());
                if (!isMatchExists(matchId)) {
                    System.out.println("Match does not exist.");
                    continue;
                }
                if (isScoreAlreadyAdded(matchId)) {
                    System.out.println("Score already added for this match.");
                    return;
                }
                break;
            }

            System.out.print("Enter Team 1 Score : ");
            int team1Score = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Team 2 Score : ");
            int team2Score = Integer.parseInt(sc.nextLine());

            int winnerTeamId;
            while (true) {
                System.out.print("Enter Winner Team ID : ");
                winnerTeamId = Integer.parseInt(sc.nextLine());
                if (isWinnerTeamValid(matchId, winnerTeamId)) {
                    break;
                }
                System.out.println("Winner Team is not part of this match.");
            }

            System.out.print("Enter Remarks : ");
            String Remarks = sc.nextLine();

            String sql = "INSERT INTO match_scores (MatchID, Team1Score, team2_score, WinnerTeamID, Remarks) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, matchId);
                ps.setInt(2, team1Score);
                ps.setInt(3, team2Score);
                ps.setInt(4, winnerTeamId);
                ps.setString(5, Remarks);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    String updateMatch = "UPDATE matches SET Status='Completed' WHERE MatchID=?";
                    try (PreparedStatement ps2 = con.prepareStatement(updateMatch)) {
                        ps2.setInt(1, matchId);
                        ps2.executeUpdate();
                    }
                    System.out.println("Match Score Added Successfully.");
                } else {
                    System.out.println("Failed to Add Match Score.");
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

    public void viewMatchScores() {
        String sql = "SELECT ms.ScoreID, ms.MatchID, t.TeamName AS winner_team, ms.Team1Score, ms.team2_score, ms.Remarks "
                + "FROM match_scores ms LEFT JOIN teams t ON ms.WinnerTeamID = t.team_id ORDER BY ms.ScoreID";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;
            System.out.println("\n================ TOP MATCH SCORES ================");

            while (rs.next()) {
                found = true;
                System.out.println("----------------------------------------------");
                System.out.println("Score ID       : " + rs.getInt("ScoreID"));
                System.out.println("Match ID       : " + rs.getInt("MatchID"));
                System.out.println("Team 1 Score   : " + rs.getString("Team1Score"));
                System.out.println("Team 2 Score   : " + rs.getString("team2_score"));
                System.out.println("Winner Team    : " + rs.getString("winner_team"));
                System.out.println("Remarks        : " + rs.getString("Remarks"));
            }

            if (!found) {
                System.out.println("No Match Scores Found.");
            }
            System.out.println("=================================================");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        }
    }

    public void searchMatchScore() {
        try {
            System.out.print("\nEnter Score ID : ");
            int scoreId = Integer.parseInt(sc.nextLine());

            String sql = "SELECT ms.ScoreID, ms.MatchID, ms.Team1Score, ms.team2_score, t.TeamName AS winner_team, ms.Remarks "
                    + "FROM match_scores ms LEFT JOIN teams t ON ms.WinnerTeamID = t.team_id WHERE ms.ScoreID = ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, scoreId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        System.out.println("\n========== MATCH SCORE DETAILS ==========");
                        System.out.println("Score ID      : " + rs.getInt("ScoreID"));
                        System.out.println("Match ID      : " + rs.getInt("MatchID"));
                        System.out.println("Team 1 Score  : " + rs.getString("Team1Score"));
                        System.out.println("Team 2 Score  : " + rs.getString("team2_score"));
                        System.out.println("Winner Team   : " + rs.getString("winner_team"));
                        System.out.println("Remarks       : " + rs.getString("Remarks"));
                        System.out.println("=========================================");
                    } else {
                        System.out.println("Match Score not found.");
                    }
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Score ID.");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    public void updateMatchScore() {
        try {
            System.out.print("\nEnter Score ID to Update : ");
            int scoreId = Integer.parseInt(sc.nextLine());

            String checkSql = "SELECT * FROM match_scores WHERE ScoreID = ?";
            try (PreparedStatement checkPs = con.prepareStatement(checkSql)) {
                checkPs.setInt(1, scoreId);
                try (ResultSet rs = checkPs.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("Match Score not found.");
                        return;
                    }
                }
            }

            int matchId;
            while (true) {
                System.out.print("Enter Match ID : ");
                matchId = Integer.parseInt(sc.nextLine());
                if (isMatchExists(matchId)) {
                    break;
                }
                System.out.println("Match does not exist.");
            }

            System.out.print("Enter Team 1 Score : ");
            int team1Score = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Team 2 Score : ");
            int team2Score = Integer.parseInt(sc.nextLine());

            int winnerTeamId;
            while (true) {
                System.out.print("Enter Winner Team ID : ");
                winnerTeamId = Integer.parseInt(sc.nextLine());
                if (isWinnerTeamValid(matchId, winnerTeamId)) {
                    break;
                }
                System.out.println("Winner Team is not part of this match.");
            }

            System.out.print("Enter Remarks : ");
            String Remarks = sc.nextLine();

            String sql = "UPDATE match_scores SET MatchID=?, Team1Score=?, team2_score=?, WinnerTeamID=?, Remarks=? WHERE ScoreID=?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, matchId);
                ps.setInt(2, team1Score);
                ps.setInt(3, team2Score);
                ps.setInt(4, winnerTeamId);
                ps.setString(5, Remarks);
                ps.setInt(6, scoreId);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    String updateMatch = "UPDATE matches SET Status='Completed' WHERE MatchID=?";
                    try (PreparedStatement ps2 = con.prepareStatement(updateMatch)) {
                        ps2.setInt(1, matchId);
                        ps2.executeUpdate();
                    }
                    System.out.println("Match Score Updated Successfully.");
                } else {
                    System.out.println("Match Score Update Failed.");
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

    public void deleteMatchScore() {
        try {
            System.out.print("\nEnter Score ID to Delete : ");
            int scoreId = Integer.parseInt(sc.nextLine());

            String checkSql = "SELECT ScoreID, MatchID FROM match_scores WHERE ScoreID = ?";
            int matchId = 0;
            try (PreparedStatement checkPs = con.prepareStatement(checkSql)) {
                checkPs.setInt(1, scoreId);
                try (ResultSet rs = checkPs.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("Match Score not found.");
                        return;
                    }
                    matchId = rs.getInt("MatchID");
                }
            }

            System.out.print("Are you sure you want to delete this Match Score? (Y/N) : ");
            String choice = sc.nextLine().trim();
            if (!choice.equalsIgnoreCase("Y")) {
                System.out.println("Deletion Cancelled.");
                return;
            }

            String sql = "DELETE FROM match_scores WHERE ScoreID = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, scoreId);
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    String updateMatch = "UPDATE matches SET Status='Scheduled' WHERE MatchID=?";
                    try (PreparedStatement ps2 = con.prepareStatement(updateMatch)) {
                        ps2.setInt(1, matchId);
                        ps2.executeUpdate();
                    }
                    System.out.println("Match Score Deleted Successfully.");
                } else {
                    System.out.println("Failed to Delete Match Score.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Score ID.");
        } catch (SQLException e) {
            System.out.println("Database Error : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}