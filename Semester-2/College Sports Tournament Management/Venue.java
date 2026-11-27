package entity;

public class Venue {

    private int venueID;
    private String venueName;
    private String location;
    private int capacity;
    private String status;

    public Venue() {
    }

    public Venue(int venueID, String venueName, String location,
                 int capacity, String status) {

        this.venueID = venueID;
        this.venueName = venueName;
        this.location = location;
        this.capacity = capacity;
        this.status = status;
    }

    public int getVenueID() {
        return venueID;
    }

    public void setVenueID(int venueID) {
        this.venueID = venueID;
    }

    public String getVenueName() {
        return venueName;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {

        return "\n========================================================"
                + "\nVenue ID      : " + venueID
                + "\nVenue Name    : " + venueName
                + "\nLocation      : " + location
                + "\nCapacity      : " + capacity
                + "\nStatus        : " + status
                + "\n========================================================";
    }
}