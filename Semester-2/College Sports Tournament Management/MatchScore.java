package entity;

public class MatchScore {
    private int scoreID;
    private int matchID;
    private int teamAScore;
    private int teamBScore;
    private int teamARuns;
    private int teamAWickets;
    private double teamAOvers;
    private int teamBRuns;
    private int teamBWickets;
    private double teamBOvers;
    private String remarks;

    public MatchScore() {}

    public MatchScore(int scoreID, int matchID, int teamAScore, int teamBScore, int teamARuns, int teamAWickets, double teamAOvers, int teamBRuns, int teamBWickets, double teamBOvers, String remarks) {
        this.scoreID = scoreID;
        this.matchID = matchID;
        this.teamAScore = teamAScore;
        this.teamBScore = teamBScore;
        this.teamARuns = teamARuns;
        this.teamAWickets = teamAWickets;
        this.teamAOvers = teamAOvers;
        this.teamBRuns = teamBRuns;
        this.teamBWickets = teamBWickets;
        this.teamBOvers = teamBOvers;
        this.remarks = remarks;
    }

    public int getScoreID() {
        return scoreID;
    }

    public void setScoreID(int scoreID) {
        this.scoreID = scoreID;
    }

    public int getMatchID() {
        return matchID;
    }

    public void setMatchID(int matchID) {
        this.matchID = matchID;
    }

    public int getTeamAScore() {
        return teamAScore;
    }

    public void setTeamAScore(int teamAScore) {
        this.teamAScore = teamAScore;
    }

    public int getTeamBScore() {
        return teamBScore;
    }

    public void setTeamBScore(int teamBScore) {
        this.teamBScore = teamBScore;
    }

    public int getTeamARuns() {
        return teamARuns;
    }

    public void setTeamARuns(int teamARuns) {
        this.teamARuns = teamARuns;
    }

    public int getTeamAWickets() {
        return teamAWickets;
    }

    public void setTeamAWickets(int teamAWickets) {
        this.teamAWickets = teamAWickets;
    }

    public double getTeamAOvers() {
        return teamAOvers;
    }

    public void setTeamAOvers(double teamAOvers) {
        this.teamAOvers = teamAOvers;
    }

    public int getTeamBRuns() {
        return teamBRuns;
    }

    public void setTeamBRuns(int teamBRuns) {
        this.teamBRuns = teamBRuns;
    }

    public int getTeamBWickets() {
        return teamBWickets;
    }

    public void setTeamBWickets(int teamBWickets) {
        this.teamBWickets = teamBWickets;
    }

    public double getTeamBOvers() {
        return teamBOvers;
    }

    public void setTeamBOvers(double teamBOvers) {
        this.teamBOvers = teamBOvers;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    @Override
    public String toString() {
        return "\n========================================================"
                + "\nScore ID        : " + scoreID
                + "\nMatch ID        : " + matchID
                + "\nTeam A Score    : " + teamAScore
                + "\nTeam B Score    : " + teamBScore
                + "\nTeam A Runs     : " + teamARuns
                + "\nTeam A Wickets  : " + teamAWickets
                + "\nTeam A Overs    : " + teamAOvers
                + "\nTeam B Runs     : " + teamBRuns
                + "\nTeam B Wickets  : " + teamBWickets
                + "\nTeam B Overs    : " + teamBOvers
                + "\nRemarks         : " + remarks
                + "\n========================================================";
    }
}