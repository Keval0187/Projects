package entity;
public class Player {
    private int playerID;
    private int teamID;
    private String playerName;
    private int age;
    private String gender;
    private int jerseyNumber;
    private String position;
    private String contact;
    private String email;
    public Player() {

    }
     public Player(int playerID,
                  int teamID,
                  String playerName,
                  int age,
                  String gender,
                  int jerseyNumber,
                  String position,
                  String contact,
                  String email) {

        this.playerID = playerID;
        this.teamID = teamID;
        this.playerName = playerName;
        this.age = age;
        this.gender = gender;
        this.jerseyNumber = jerseyNumber;
        this.position = position;
        this.contact = contact;
        this.email = email;

    }
    public int getPlayerID() {
        return playerID;
    }

    public int getTeamID() {
        return teamID;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public String getPosition() {
        return position;
    }

    public String getContact() {
        return contact;
    }

    public String getEmail() {
        return email;
    }
    public void setPlayerID(int playerID) {
        this.playerID = playerID;
    }

    public void setTeamID(int teamID) {
        this.teamID = teamID;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setJerseyNumber(int jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    @Override
    public String toString() {

        return "\n========================================================"
                + "\nPlayer ID       : " + playerID
                + "\nPlayer Name     : " + playerName
                + "\nTeam ID         : " + teamID
                + "\nAge             : " + age
                + "\nGender          : " + gender
                + "\nJersey Number   : " + jerseyNumber
                + "\nPosition        : " + position
                + "\nContact         : " + contact
                + "\nEmail           : " + email
                + "\n========================================================";

    }

}