package entity;

public class Leaderboard implements Comparable<Leaderboard> {
    private int leaderboardID;
    private int tournamentID;
    private int teamID;
    private int matchesPlayed;
    private int matchesWon;
    private int matchesLost;
    private int matchesDraw;
    private int points;
    private int rank;

    public Leaderboard() {}

    public Leaderboard(int leaderboardID, int tournamentID, int teamID, int matchesPlayed, int matchesWon, int matchesLost, int matchesDraw, int points, int rank) {
        this.leaderboardID = leaderboardID;
        this.tournamentID = tournamentID;
        this.teamID = teamID;
        this.matchesPlayed = matchesPlayed;
        this.matchesWon = matchesWon;
        this.matchesLost = matchesLost;
        this.matchesDraw = matchesDraw;
        this.points = points;
        this.rank = rank;
    }

    public int getLeaderboardID() {
        return leaderboardID;
    }

    public void setLeaderboardID(int leaderboardID) {
        this.leaderboardID = leaderboardID;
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

    public int getMatchesPlayed() {
        return matchesPlayed;
    }

    public void setMatchesPlayed(int matchesPlayed) {
        this.matchesPlayed = matchesPlayed;
    }

    public int getMatchesWon() {
        return matchesWon;
    }

    public void setMatchesWon(int matchesWon) {
        this.matchesWon = matchesWon;
    }

    public int getMatchesLost() {
        return matchesLost;
    }

    public void setMatchesLost(int matchesLost) {
        this.matchesLost = matchesLost;
    }

    public int getMatchesDraw() {
        return matchesDraw;
    }

    public void setMatchesDraw(int matchesDraw) {
        this.matchesDraw = matchesDraw;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    @Override
    public int compareTo(Leaderboard other) {
        return Integer.compare(other.points, this.points);
    }

    @Override
    public String toString() {
        return "\n========================================================"
                + "\nLeaderboard ID : " + leaderboardID
                + "\nTournament ID  : " + tournamentID
                + "\nTeam ID        : " + teamID
                + "\nMatches Played : " + matchesPlayed
                + "\nMatches Won    : " + matchesWon
                + "\nMatches Lost   : " + matchesLost
                + "\nMatches Draw   : " + matchesDraw
                + "\nPoints         : " + points
                + "\nRank           : " + rank
                + "\n========================================================";
    }
}