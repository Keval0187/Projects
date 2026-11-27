package entity;

public class Team {

    private int teamID;
    private String teamName;
    private int SportsID;
    private String coachName;
    private String captainName;
    private String collegeName;
    private int Totalplayers;
    private String status;
    private int captainID;
    private String department;

    public Team() {
    }

    public Team(int captainID, String department, int teamID, String teamName,
                int SportsID, String coachName, String captainName,
                String collegeName, int Totalplayers, String status) {

        this.captainID = captainID;
        this.department = department;
        this.teamID = teamID;
        this.teamName = teamName;
        this.SportsID = SportsID;
        this.coachName = coachName;
        this.captainName = captainName;
        this.collegeName = collegeName;
        this.Totalplayers = Totalplayers;
        this.status = status;
    }

    public int getTeamID() {
        return teamID;
    }

    public void setTeamID(int teamID) {
        this.teamID = teamID;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getSportsID() {
        return SportsID;
    }

    public void setSportsID(int SportsID) {
        this.SportsID = SportsID;
    }

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
    }

    public String getCaptainName() {
        return captainName;
    }

    public void setCaptainName(String captainName) {
        this.captainName = captainName;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public int getTotalplayers() {
        return Totalplayers;
    }

    public void setTotalplayers(int Totalplayers) {
        this.Totalplayers = Totalplayers;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public int getCaptainID() {
        return captainID;
    }

    public void setCaptainID(int captainID) {
        this.captainID = captainID;
    }
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {

        return "\n========================================================"
                + "\nTeam ID          : " + teamID
                + "\nTeam Name        : " + teamName
                + "\nSport ID         : " + SportsID
                + "\nCaptain ID       : " + captainID
                + "\nCaptain Name     : " + captainName
                + "\nCoach Name       : " + coachName
                + "\nDepartment       : " + department
                + "\nCollege Name     : " + collegeName
                + "\nTotal Players    : " + Totalplayers
                + "\nStatus           : " + status
                + "\n========================================================";
    }
}