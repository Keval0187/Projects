import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Airport> airports = new ArrayList<>();
    private static final ArrayList<Flight> flights = new ArrayList<>();
    private static final ArrayList<Passenger> passengers = new ArrayList<>();
    private static final ArrayList<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMainMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    manageAirports();
                    break;
                case 2:
                    addFlight();
                    break;
                case 3:
                    displayFlights();
                    break;
                case 4:
                    registerPassenger();
                    break;
                case 5:
                    displayPassengers();
                    break;
                case 6:
                    searchFlights();
                    break;
                case 7:
                    bookFlight();
                    break;
                case 8:
                    cancelBooking();
                    break;
                case 9:
                    displayBookingHistory();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using Airport Management System.");
                    break;
                default:
                    System.out.println("Invalid menu choice. Please choose from 0 to 9.");
            }
        }
        scanner.close();
    }

    private static void showMainMenu() {
        System.out.println("\n===== AIRPORT MANAGEMENT SYSTEM =====");
        System.out.println("1. Manage airport details");
        System.out.println("2. Add a flight");
        System.out.println("3. Display all flights");
        System.out.println("4. Register a passenger");
        System.out.println("5. Display all passengers");
        System.out.println("6. Search flights by route");
        System.out.println("7. Book a flight");
        System.out.println("8. Cancel a booking");
        System.out.println("9. Display booking history");
        System.out.println("0. Exit");
    }

    private static void manageAirports() {
        System.out.println("\n--- Manage Airports ---");
        System.out.println("1. Add airport");
        System.out.println("2. Display airports");
        int choice = readInt("Choose an option: ");
        if (choice == 1) {
            String id = readNonEmptyString("Airport ID: ");
            if (findAirport(id) != null) {
                System.out.println("That airport ID is already in use.");
                return;
            }
            String name = readNonEmptyString("Airport name: ");
            String location = readNonEmptyString("Location: ");
            airports.add(new Airport(id, name, location));
            System.out.println("Airport added successfully.");
        } else if (choice == 2) {
            if (airports.isEmpty()) {
                System.out.println("No airports have been added.");
                return;
            }
            for (Airport airport : airports) {
                airport.displayAirportDetails();
                System.out.println("------------------------------");
            }
        } else {
            System.out.println("Invalid airport menu choice.");
        }
    }

    private static void addFlight() {
        System.out.println("\n--- Add Flight ---");
        String id = readNonEmptyString("Flight ID: ");
        if (findFlight(id) != null) {
            System.out.println("That flight ID is already in use.");
            return;
        }
        String name = readNonEmptyString("Flight name: ");
        String source = readNonEmptyString("Source: ");
        String destination = readNonEmptyString("Destination: ");
        String departure = readNonEmptyString("Departure time: ");
        String arrival = readNonEmptyString("Arrival time: ");
        int seats = readNonNegativeInt("Available seats: ");

        flights.add(new Flight(id, name, source, destination, departure, arrival, seats));
        System.out.println("Flight added successfully.");
    }

    private static void displayFlights() {
        System.out.println("\n--- All Flights ---");
        if (flights.isEmpty()) {
            System.out.println("No flights have been added.");
            return;
        }
        for (Flight flight : flights) {
            flight.displayFlightDetails();
            System.out.println("------------------------------");
        }
    }

    private static void registerPassenger() {
        System.out.println("\n--- Register Passenger ---");
        String id = readNonEmptyString("Passenger ID: ");
        if (findPassenger(id) != null) {
            System.out.println("That passenger ID is already in use.");
            return;
        }
        String name = readNonEmptyString("Passenger name: ");
        int age = readPositiveInt("Age: ");
        String gender = readNonEmptyString("Gender: ");
        passengers.add(new Passenger(id, name, age, gender));
        System.out.println("Passenger registered successfully.");
    }

    private static void displayPassengers() {
        System.out.println("\n--- All Passengers ---");
        if (passengers.isEmpty()) {
            System.out.println("No passengers have been registered.");
            return;
        }
        for (Passenger passenger : passengers) {
            passenger.displayPassengerDetails();
            System.out.println("------------------------------");
        }
    }

    // Searches the stored flights without regard to letter case.
    private static void searchFlights() {
        System.out.println("\n--- Search Flights ---");
        String source = readNonEmptyString("Source: ");
        String destination = readNonEmptyString("Destination: ");
        searchFlights(source, destination);
    }

    // Overloaded version used to search by a supplied source and destination.
    private static void searchFlights(String source, String destination) {
        boolean found = false;
        for (Flight flight : flights) {
            if (flight.getSource().equalsIgnoreCase(source)
                    && flight.getDestination().equalsIgnoreCase(destination)) {
                flight.displayFlightDetails();
                System.out.println("------------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No flights found for that route.");
        }
    }

    private static void bookFlight() {
        System.out.println("\n--- Book a Flight ---");
        String passengerId = readNonEmptyString("Registered passenger ID: ");
        Passenger passenger = findPassenger(passengerId);
        if (passenger == null) {
            System.out.println("Passenger ID not found. Register the passenger first.");
            return;
        }

        String flightId = readNonEmptyString("Flight ID: ");
        Flight flight = findFlight(flightId);
        if (flight == null) {
            System.out.println("Flight ID not found.");
            return;
        }
        if (flight.getAvailableSeats() == 0) {
            System.out.println("Booking failed: no seats are available on this flight.");
            return;
        }

        String bookingId = createBookingId();
        Booking booking = new Booking(bookingId, passenger, flight);
        if (booking.bookFlight()) {
            bookings.add(booking);
            System.out.println("Booking successful. Booking ID: " + bookingId);
            System.out.println("Seats remaining: " + flight.getAvailableSeats());
        }
    }

    private static void cancelBooking() {
        System.out.println("\n--- Cancel a Booking ---");
        String bookingId = readNonEmptyString("Booking ID: ");
        Booking booking = findBooking(bookingId);
        if (booking == null) {
            System.out.println("Booking ID not found.");
            return;
        }
        if (booking.cancelBooking()) {
            System.out.println("Booking cancelled successfully.");
            System.out.println("Seat restored. Available seats: "
                    + booking.getFlight().getAvailableSeats());
        } else {
            System.out.println("This booking is already cancelled or was not completed.");
        }
    }

    private static void displayBookingHistory() {
        System.out.println("\n--- Booking History ---");
        if (bookings.isEmpty()) {
            System.out.println("No booking records are available.");
            return;
        }
        for (Booking booking : bookings) {
            booking.displayBookingDetails();
            System.out.println("------------------------------");
        }
    }

    private static String createBookingId() {
        int nextNumber = bookings.size() + 1;
        String id = "B" + nextNumber;
        while (findBooking(id) != null) {
            nextNumber++;
            id = "B" + nextNumber;
        }
        return id;
    }

    private static Airport findAirport(String id) {
        for (Airport airport : airports) {
            if (airport.getAirportId().equalsIgnoreCase(id)) {
                return airport;
            }
        }
        return null;
    }

    private static Flight findFlight(String id) {
        for (Flight flight : flights) {
            if (flight.getFlightId().equalsIgnoreCase(id)) {
                return flight;
            }
        }
        return null;
    }

    private static Passenger findPassenger(String id) {
        for (Passenger passenger : passengers) {
            if (passenger.getPassengerId().equalsIgnoreCase(id)) {
                return passenger;
            }
        }
        return null;
    }

    private static Booking findBooking(String id) {
        for (Booking booking : bookings) {
            if (booking.getBookingId().equalsIgnoreCase(id)) {
                return booking;
            }
        }
        return null;
    }

    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static int readNonNegativeInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value >= 0) {
                return value;
            }
            System.out.println("Value cannot be negative.");
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Value must be greater than zero.");
        }
    }
}
