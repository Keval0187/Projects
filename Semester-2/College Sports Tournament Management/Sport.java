package entity;

public class Sport {
    private int SportsID;
    private String sportName;
    private String category;
    private int playersPerTeam;
    private int minimumTeams;
    private int maximumTeams;
    private String tournamentType;
    private String status;

    public Sport() {}

    public Sport(int SportsID, String sportName, String category, int playersPerTeam, int minimumTeams, int maximumTeams, String tournamentType, String status) {
        this.SportsID = SportsID;
        this.sportName = sportName;
        this.category = category;
        this.playersPerTeam = playersPerTeam;
        this.minimumTeams = minimumTeams;
        this.maximumTeams = maximumTeams;
        this.tournamentType = tournamentType;
        this.status = status;
    }

    public int getSportsID()
    {
        return SportsID;
    }
    public void setSportsID(int SportsID)
    {
        this.SportsID = SportsID;
    }

    public String getSportName()
    {
        return sportName;
    }
    public void setSportName(String sportName)
    {
        this.sportName = sportName;
    }

    public String getCategory()
    {
        return category;
    }
    public void setCategory(String category)
    {
        this.category = category;
    }

    public int getPlayersPerTeam()
    {
        return playersPerTeam;
    }
    public void setPlayersPerTeam(int playersPerTeam)
    {
        this.playersPerTeam = playersPerTeam;
    }

    public int getMinimumTeams()
    {
        return minimumTeams;
    }
    public void setMinimumTeams(int minimumTeams)
    {
        this.minimumTeams = minimumTeams;
    }
    public int getMaximumTeams()
    {
        return maximumTeams;
    }
    public void setMaximumTeams(int maximumTeams)
    {
        this.maximumTeams = maximumTeams;
    }

    public String getTournamentType()
    {
        return tournamentType;
    }
    public void setTournamentType(String tournamentType)
    {
        this.tournamentType = tournamentType;
    }

    public String getStatus()
    {
        return status;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }
    @Override
    public String toString() {
        return "\n========================================================"
                + "\nSport ID          : " + SportsID
                + "\nSport Name        : " + sportName
                + "\nCategory          : " + category
                + "\nPlayers Per Team  : " + playersPerTeam
                + "\nMinimum Teams     : " + minimumTeams
                + "\nMaximum Teams     : " + maximumTeams
                + "\nTournament Type   : " + tournamentType
                + "\nStatus            : " + status
                + "\n========================================================";
    }
}