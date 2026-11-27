public class Booking {
    private String bookingId;
    private Passenger passenger;
    private Flight flight;
    private String bookingStatus;

    public Booking(String bookingId, Passenger passenger, Flight flight) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.flight = flight;
        this.bookingStatus = "Pending";
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public boolean bookFlight() {
        if (!"Pending".equals(bookingStatus)) {
            System.out.println("This booking has already been processed.");
            return false;
        }
        if (flight.getAvailableSeats() <= 0) {
            System.out.println("Booking failed: no seats are available on this flight.");
            return false;
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        bookingStatus = "Booked";
        return true;
    }

    public boolean cancelBooking() {
        if (!"Booked".equals(bookingStatus)) {
            return false;
        }

        flight.setAvailableSeats(flight.getAvailableSeats() + 1);
        bookingStatus = "Cancelled";
        return true;
    }

    public void displayBookingDetails() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Passenger: " + passenger.getPassengerName()
                + " (ID: " + passenger.getPassengerId() + ")");
        System.out.println("Flight: " + flight.getFlightName()
                + " (ID: " + flight.getFlightId() + ")");
        System.out.println("Route: " + flight.getSource() + " to " + flight.getDestination());
        System.out.println("Status: " + bookingStatus);
    }
}
