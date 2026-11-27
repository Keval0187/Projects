package entity;

public class Match {

    private int matchID;
    private int tournamentID;
    private int venueID;
    private int team1ID;
    private int team2ID;
    private String matchDate;
    private String matchTime;
    private String status;
    private Integer winnerTeamID;
    private String matchType;
    private String round;

    public Match() {
    }

    public Match(int matchID,
                 int tournamentID,
                 int venueID,
                 int team1ID,
                 int team2ID,
                 String matchDate,
                 String matchTime,
                 String status,
                 Integer winnerTeamID,
                 String matchType,
                 String round) {

        this.matchID = matchID;
        this.tournamentID = tournamentID;
        this.venueID = venueID;
        this.team1ID = team1ID;
        this.team2ID = team2ID;
        this.matchDate = matchDate;
        this.matchTime = matchTime;
        this.status = status;
        this.winnerTeamID = winnerTeamID;
        this.matchType = matchType;
        this.round = round;
    }

    // =====================================================
    // GETTERS & SETTERS
    // =====================================================

    public int getMatchID() {
        return matchID;
    }

    public void setMatchID(int matchID) {
        this.matchID = matchID;
    }

    public int getTournamentID() {
        return tournamentID;
    }

    public void setTournamentID(int tournamentID) {
        this.tournamentID = tournamentID;
    }

    public int getVenueID() {
        return venueID;
    }

    public void setVenueID(int venueID) {
        this.venueID = venueID;
    }

    public int getTeam1ID() {
        return team1ID;
    }

    public void setTeam1ID(int team1ID) {
        this.team1ID = team1ID;
    }

    public int getTeam2ID() {
        return team2ID;
    }

    public void setTeam2ID(int team2ID) {
        this.team2ID = team2ID;
    }

    public String getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(String matchDate) {
        this.matchDate = matchDate;
    }

    public String getMatchTime() {
        return matchTime;
    }

    public void setMatchTime(String matchTime) {
        this.matchTime = matchTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getWinnerTeamID() {
        return winnerTeamID;
    }

    public void setWinnerTeamID(Integer winnerTeamID) {
        this.winnerTeamID = winnerTeamID;
    }

    public String getMatchType() {
        return matchType;
    }

    public void setMatchType(String matchType) {
        this.matchType = matchType;
    }

    public String getRound() {
        return round;
    }

    public void setRound(String round) {
        this.round = round;
    }

    @Override
    public String toString() {

        return "\n========================================================"
                + "\nMatch ID        : " + matchID
                + "\nTournament ID   : " + tournamentID
                + "\nVenue ID        : " + venueID
                + "\nTeam 1 ID       : " + team1ID
                + "\nTeam 2 ID       : " + team2ID
                + "\nMatch Date      : " + matchDate
                + "\nMatch Time      : " + matchTime
                + "\nStatus          : " + status
                + "\nWinner Team ID  : " + winnerTeamID
                + "\nMatch Type      : " + matchType
                + "\nRound           : " + round
                + "\n========================================================";
    }
}