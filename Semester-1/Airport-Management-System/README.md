# Airport Management System

A beginner-friendly, console-based airport management project written in Core Java. It uses object-oriented classes and `ArrayList` collections to manage airports, flights, passengers, and bookings while the program is running.

> **Storage note:** This project does not use a database or files. Data is temporary and is cleared when the program exits.

## Features

- Add and display airport details.
- Add and display flights.
- Register and display passengers.
- Search flights by source and destination (case-insensitive).
- Book a flight for a registered passenger.
- Check seat availability and reduce the count after a successful booking.
- Cancel a booking and restore its seat.
- Prevent a booking from being cancelled twice.
- Display booking history, including cancelled bookings.
- Validate menu choices, numbers, IDs, and required text input.

## Project Structure

```text
Airport-Management-System/
├── README.md
└── src/
    ├── Airport.java
    ├── Flight.java
    ├── Passenger.java
    ├── Booking.java
    └── Main.java
```

The project has exactly five Java classes and uses no external libraries or frameworks.

## Class Responsibilities

| Class | Responsibility |
|---|---|
| `Airport` | Stores an airport ID, name, and location; displays airport details. |
| `Flight` | Stores flight details and tracks available seats. |
| `Passenger` | Stores passenger ID, name, age, and gender. |
| `Booking` | Connects a passenger to a flight and handles booking, cancellation, and seat changes. |
| `Main` | Runs the menu, validates input, searches records, and stores objects in `ArrayList`s. |

## Class Relationships

A `Booking` contains references to one `Passenger` and one `Flight`. This lets a booking display the associated passenger and flight details. The booking also changes the seat count on that flight.

Airports and flights are managed as separate records. A flight's source and destination are stored as text; this project does not link a flight directly to `Airport` objects.

## Java Concepts Demonstrated

- **Classes and objects:** Airports, flights, passengers, and bookings are represented as objects.
- **Encapsulation:** Fields are private and accessed through getters and setters.
- **Constructors:** Objects can be created with their values; the airport, flight, and passenger classes also include no-argument constructors.
- **Method overloading:** `Main` has `searchFlights()` for console input and `searchFlights(String, String)` for searching a supplied route.
- **Collections:** `ArrayList` stores each type of record in memory.
- **Control flow:** Menus, loops, and conditions manage user actions and validation.
- **Exception handling:** Invalid integer input is caught and prompts the user again.
- **Polymorphism:** The overloaded search methods demonstrate compile-time polymorphism.

There is no custom inheritance. These five entities do not have a natural “is-a” relationship, and adding one would make this beginner project more confusing. Java classes inherit from `Object` implicitly.

## Requirements

- JDK 8 or newer
- IntelliJ IDEA or another Java IDE
- No database, JDBC driver, or external dependency is required

## Run in IntelliJ IDEA

1. Create or open a Java project and select an installed JDK (Java 8 or newer).
2. Copy the five `.java` files into the project's `src` folder.
3. Open `Main.java`.
4. Click the green run icon next to `main`, or right-click `Main.java` and select **Run 'Main.main()'**.
5. Use the numbered menu in the Run console.

If IntelliJ does not recognize `src` as source code, right-click the `src` folder and choose **Mark Directory as → Sources Root**.

## Run from a Terminal

From the project folder, compile the five source files and then run `Main`:

```text
javac -d out src\*.java
java -cp out Main
```

These commands expect a JDK to be installed and `javac` and `java` to be available on the system `PATH`.

## Main Menu

```text
===== AIRPORT MANAGEMENT SYSTEM =====
1. Manage airport details
2. Add a flight
3. Display all flights
4. Register a passenger
5. Display all passengers
6. Search flights by route
7. Book a flight
8. Cancel a booking
9. Display booking history
0. Exit
```

The airport menu lets you add or display airports. New booking IDs are generated in sequence (`B1`, `B2`, and so on). Airport, flight, and passenger IDs must be unique within their own lists; ID matching ignores letter case.

## Example Checks

### Booking and Seat Count

1. Add a flight with `2` available seats.
2. Register a passenger.
3. Book that passenger onto the flight.
4. Display the flight: its available seats should now be `1`.

### Cancellation and Duplicate Cancellation

1. Cancel the booking ID shown after booking (for example, `B1`).
2. Display the flight: its available seats should return to `2`.
3. Try cancelling `B1` again. The program should report that it was already cancelled, and the seat count should stay at `2`.

### Sold-Out Flight

1. Add a flight with `0` available seats.
2. Try to book it.
3. The program should reject the booking and leave the seat count at `0`.

## Limitations

- Records exist only until the program exits; there is no persistent storage.
- Times, gender, and airport locations are accepted as text and are not checked against a fixed format or airport list.
- This is a learning project and does not model real airline scheduling, fares, or passenger identity documents.
