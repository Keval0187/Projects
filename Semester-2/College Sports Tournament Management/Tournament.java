package entity;

public class Tournament {

    private int tournamentID;
    private int SportsID;
    private int venueID;

    private String tournamentName;
    private String tournamentType;
    private String startDate;
    private String endDate;
    private String status;

    private Integer winnerTeamID;
    private Integer runnerUpTeamID;

    public Tournament() {
    }

    public Tournament(int tournamentID,
                      int SportsID,
                      int venueID,
                      String tournamentName,
                      String tournamentType,
                      String startDate,
                      String endDate,
                      String status,
                      Integer winnerTeamID,
                      Integer runnerUpTeamID) {

        this.tournamentID = tournamentID;
        this.SportsID = SportsID;
        this.venueID = venueID;
        this.tournamentName = tournamentName;
        this.tournamentType = tournamentType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.winnerTeamID = winnerTeamID;
        this.runnerUpTeamID = runnerUpTeamID;
    }

    public int getTournamentID() {
        return tournamentID;
    }

    public void setTournamentID(int tournamentID) {
        this.tournamentID = tournamentID;
    }

    public int getSportsID() {
        return SportsID;
    }

    public void setSportsID(int SportsID) {
        this.SportsID = SportsID;
    }

    public int getVenueID() {
        return venueID;
    }

    public void setVenueID(int venueID) {
        this.venueID = venueID;
    }

    public String getTournamentName() {
        return tournamentName;
    }

    public void setTournamentName(String tournamentName) {
        this.tournamentName = tournamentName;
    }

    public String getTournamentType() {
        return tournamentType;
    }

    public void setTournamentType(String tournamentType) {
        this.tournamentType = tournamentType;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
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

    public Integer getRunnerUpTeamID() {
        return runnerUpTeamID;
    }

    public void setRunnerUpTeamID(Integer runnerUpTeamID) {
        this.runnerUpTeamID = runnerUpTeamID;
    }

    @Override
    public String toString() {

        return "\n========================================================"
                + "\nTournament ID   : " + tournamentID
                + "\nSport ID        : " + SportsID
                + "\nVenue ID        : " + venueID
                + "\nTournament Name : " + tournamentName
                + "\nTournament Type : " + tournamentType
                + "\nStart Date      : " + startDate
                + "\nEnd Date        : " + endDate
                + "\nStatus          : " + status
                + "\nWinner Team ID  : " + winnerTeamID
                + "\nRunner-Up Team  : " + runnerUpTeamID
                + "\n========================================================";
    }

}