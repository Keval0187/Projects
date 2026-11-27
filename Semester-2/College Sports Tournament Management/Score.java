package entity;

public class Score {

    private int scoreID;
    private int matchID;
    private int teamID;

    private int score;
    private Integer wickets;
    private Double overs;
    private Integer setsWon;
    private Integer goals;
    private Integer raidPoints;
    private Integer fouls;
    private Double netRunRate;
    private Integer goalDifference;
    private String remarks;

    public Score() {
    }

    public Score(int scoreID, int matchID, int teamID, int score,
                 Integer wickets, Double overs, Integer setsWon,
                 Integer goals, Integer raidPoints, Integer fouls,
                 Double netRunRate, Integer goalDifference,
                 String remarks) {

        this.scoreID = scoreID;
        this.matchID = matchID;
        this.teamID = teamID;
        this.score = score;
        this.wickets = wickets;
        this.overs = overs;
        this.setsWon = setsWon;
        this.goals = goals;
        this.raidPoints = raidPoints;
        this.fouls = fouls;
        this.netRunRate = netRunRate;
        this.goalDifference = goalDifference;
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

    public int getTeamID() {
        return teamID;
    }

    public void setTeamID(int teamID) {
        this.teamID = teamID;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public Integer getWickets() {
        return wickets;
    }

    public void setWickets(Integer wickets) {
        this.wickets = wickets;
    }

    public Double getOvers() {
        return overs;
    }

    public void setOvers(Double overs) {
        this.overs = overs;
    }

    public Integer getSetsWon() {
        return setsWon;
    }

    public void setSetsWon(Integer setsWon) {
        this.setsWon = setsWon;
    }

    public Integer getGoals() {
        return goals;
    }

    public void setGoals(Integer goals) {
        this.goals = goals;
    }

    public Integer getRaidPoints() {
        return raidPoints;
    }

    public void setRaidPoints(Integer raidPoints) {
        this.raidPoints = raidPoints;
    }

    public Integer getFouls() {
        return fouls;
    }

    public void setFouls(Integer fouls) {
        this.fouls = fouls;
    }

    public Double getNetRunRate() {
        return netRunRate;
    }

    public void setNetRunRate(Double netRunRate) {
        this.netRunRate = netRunRate;
    }

    public Integer getGoalDifference() {
        return goalDifference;
    }

    public void setGoalDifference(Integer goalDifference) {
        this.goalDifference = goalDifference;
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
                + "\nScore ID         : " + scoreID
                + "\nMatch ID         : " + matchID
                + "\nTeam ID          : " + teamID
                + "\nScore            : " + score
                + "\nWickets          : " + wickets
                + "\nOvers            : " + overs
                + "\nSets Won         : " + setsWon
                + "\nGoals            : " + goals
                + "\nRaid Points      : " + raidPoints
                + "\nFouls            : " + fouls
                + "\nNet Run Rate     : " + netRunRate
                + "\nGoal Difference  : " + goalDifference
                + "\nRemarks          : " + remarks
                + "\n========================================================";
    }
}