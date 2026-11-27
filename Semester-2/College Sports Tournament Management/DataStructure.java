package datastructure;

import entity.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

public class DataStructure {
    private ArrayList<User> userList;
    private ArrayList<Sport> sportList;
    private ArrayList<Player> playerList;
    private LinkedList<Team> teamList;
    private Queue<Tournament> tournamentQueue;
    private Stack<Match> matchHistory;
    private PriorityQueue<Leaderboard> leaderboardQueue;
    private HashMap<Integer, Venue> venueMap;

    public DataStructure() {
        userList = new ArrayList<>();
        sportList = new ArrayList<>();
        playerList = new ArrayList<>();
        teamList = new LinkedList<>();
        tournamentQueue = new LinkedList<>();
        matchHistory = new Stack<>();
        leaderboardQueue = new PriorityQueue<>();
        venueMap = new HashMap<>();
    }

    public void addUser(User user) {
        userList.add(user);
    }

    public ArrayList<User> getUserList() {
        return userList;
    }

    public void addSport(Sport sport) {
        sportList.add(sport);
    }

    public ArrayList<Sport> getSportList() {
        return sportList;
    }

    public void addPlayer(Player player) {
        playerList.add(player);
    }

    public ArrayList<Player> getPlayerList() {
        return playerList;
    }

    public void addTeam(Team team) {
        teamList.add(team);
    }

    public LinkedList<Team> getTeamList() {
        return teamList;
    }

    public void addTournament(Tournament tournament) {
        tournamentQueue.offer(tournament);
    }

    public Tournament removeTournament() {
        return tournamentQueue.isEmpty() ? null : tournamentQueue.poll();
    }

    public Tournament getNextTournament() {
        return tournamentQueue.isEmpty() ? null : tournamentQueue.peek();
    }

    public Queue<Tournament> getTournamentQueue() {
        return tournamentQueue;
    }

    public void pushMatch(Match match) {
        matchHistory.push(match);
    }

    public Match popMatch() {
        return matchHistory.isEmpty() ? null : matchHistory.pop();
    }

    public Match peekMatch() {
        return matchHistory.isEmpty() ? null : matchHistory.peek();
    }

    public Stack<Match> getMatchHistory() {
        return matchHistory;
    }

    public void addLeaderboard(Leaderboard leaderboard) {
        leaderboardQueue.offer(leaderboard);
    }

    public Leaderboard getTopTeam() {
        return leaderboardQueue.isEmpty() ? null : leaderboardQueue.peek();
    }

    public Leaderboard removeTopTeam() {
        return leaderboardQueue.isEmpty() ? null : leaderboardQueue.poll();
    }

    public PriorityQueue<Leaderboard> getLeaderboardQueue() {
        return leaderboardQueue;
    }

    public void addVenue(Venue venue) {
        venueMap.put(venue.getVenueID(), venue);
    }

    public Venue searchVenue(int venueID) {
        return venueMap.get(venueID);
    }

    public void removeVenue(int venueID) {
        venueMap.remove(venueID);
    }

    public HashMap<Integer, Venue> getVenueMap() {
        return venueMap;
    }

    public User searchUser(int userID) {
        for (User user : userList) {
            if (user.getUserID() == userID) {
                return user;
            }
        }
        return null;
    }

    public Sport searchSport(int SportsID) {
        for (Sport sport : sportList) {
            if (sport.getSportsID() == SportsID) {
                return sport;
            }
        }
        return null;
    }

    public Player searchPlayer(int playerID) {
        for (Player player : playerList) {
            if (player.getPlayerID() == playerID) {
                return player;
            }
        }
        return null;
    }

    public Team searchTeam(int teamID) {
        for (Team team : teamList) {
            if (team.getTeamID() == teamID) {
                return team;
            }
        }
        return null;
    }

    public void displayUsers() {
        for (User user : userList) {
            System.out.println(user);
        }
    }

    public void displaysports() {
        for (Sport sport : sportList) {
            System.out.println(sport);
        }
    }

    public void displayPlayers() {
        for (Player player : playerList) {
            System.out.println(player);
        }
    }

    public void displayTeams() {
        for (Team team : teamList) {
            System.out.println(team);
        }
    }

    public int totalUsers() {
        return userList.size();
    }

    public int totalsports() {
        return sportList.size();
    }

    public int Totalplayers() {
        return playerList.size();
    }

    public int totalTeams() {
        return teamList.size();
    }

    public int totalVenues() {
        return venueMap.size();
    }

    public int totalMatches() {
        return matchHistory.size();
    }

    public int totalTournaments() {
        return tournamentQueue.size();
    }

    public int totalLeaderboardTeams() {
        return leaderboardQueue.size();
    }

    public void clearUsers() {
        userList.clear();
    }

    public void clearsports() {
        sportList.clear();
    }

    public void clearPlayers() {
        playerList.clear();
    }

    public void clearTeams() {
        teamList.clear();
    }

    public void clearVenues() {
        venueMap.clear();
    }

    public void clearMatches() {
        matchHistory.clear();
    }

    public void clearLeaderboard() {
        leaderboardQueue.clear();
    }

    public void clearTournaments() {
        tournamentQueue.clear();
    }
}