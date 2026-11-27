public class Airport {
    private String airportId;
    private String airportName;
    private String location;

    public Airport() {
    }

    public Airport(String airportId, String airportName, String location) {
        this.airportId = airportId;
        this.airportName = airportName;
        this.location = location;
    }

    public String getAirportId() {
        return airportId;
    }

    public void setAirportId(String airportId) {
        this.airportId = airportId;
    }

    public String getAirportName() {
        return airportName;
    }

    public void setAirportName(String airportName) {
        this.airportName = airportName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void displayAirportDetails() {
        System.out.println("Airport ID: " + airportId);
        System.out.println("Airport name: " + airportName);
        System.out.println("Location: " + location);
    }
}
