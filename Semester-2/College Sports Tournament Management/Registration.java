package entity;

public class Registration  {
    private int registrationsID;
    private int tournamentID;
    private int teamID;
    private String registrationsDate;
    private String registrationsStatus;

    public Registration() {}

    public Registration(int registrationsID, int tournamentID, int teamID, String registrationsDate, String registrationsStatus) {
        this.registrationsID = registrationsID;
        this.tournamentID = tournamentID;
        this.teamID = teamID;
        this.registrationsDate = registrationsDate;
        this.registrationsStatus = registrationsStatus;
    }

    public int getregistrationsID() {
        return registrationsID;
    }

    public void setregistrationsID(int registrationsID) {
        this.registrationsID = registrationsID;
    }

    public int getTournamentID() {
        return tournamentID;
    }

    public void setTournamentID(int tournamentID) {
        this.tournamentID = tournamentID;
    }

    public int getTeamID() {
        return teamID;
    }

    public void setTeamID(int teamID) {
        this.teamID = teamID;
    }

    public String getregistrationsDate() {
        return registrationsDate;
    }

    public void setregistrationsDate(String registrationsDate) {
        this.registrationsDate = registrationsDate;
    }

    public String getregistrationsStatus() {
        return registrationsStatus;
    }

    public void setregistrationsStatus(String registrationsStatus) {
        this.registrationsStatus = registrationsStatus;
    }

    @Override
    public String toString() {
        return "\n========================================================"
                + "\nregistrations ID     : " + registrationsID
                + "\nTournament ID       : " + tournamentID
                + "\nTeam ID             : " + teamID
                + "\nregistrations Date   : " + registrationsDate
                + "\nregistrations Status : " + registrationsStatus
                + "\n========================================================";
    }
}