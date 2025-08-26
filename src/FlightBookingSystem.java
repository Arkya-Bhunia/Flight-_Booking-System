// Main class to run the Flight Booking System
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

/**
 * Represents a flight in the booking system.
 */
class Flight {
    private String flightNumber;
    private String origin;
    private String destination;
    private String departureTime;
    private int totalSeats;
    private List<Seat> seats;

    public Flight(String flightNumber, String origin, String destination, String departureTime, int totalSeats) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.totalSeats = totalSeats;
        this.seats = new ArrayList<>();
        // Initialize seats for the flight
        for (int i = 1; i <= totalSeats; i++) {
            seats.add(new Seat("A" + i)); // Simple seat numbering
        }
    }

    // Getters for flight details
    public String getFlightNumber() {
        return flightNumber;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    /**
     * Finds a seat by its number.
     * @param seatNumber The seat number to find.
     * @return The Seat object if found, otherwise null.
     */
    public Seat findSeat(String seatNumber) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return seat;
            }
        }
        return null;
    }
}

/**
 * Represents a seat on a flight.
 */
class Seat {
    private String seatNumber;
    private boolean isBooked;

    public Seat(String seatNumber) {
        this.seatNumber = seatNumber;
        this.isBooked = false;
    }

    // Getters and setters
    public String getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }
}

/**
 * Represents a passenger.
 */
class Passenger {
    private String name;
    private String contactInfo;

    public Passenger(String name, String contactInfo) {
        this.name = name;
        this.contactInfo = contactInfo;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getContactInfo() {
        return contactInfo;
    }
}

/**
 * Represents a booking transaction.
 */
class Booking {
    private String bookingId;
    private Passenger passenger;
    private Flight flight;
    private Seat seat;
    private double price;

    public Booking(Passenger passenger, Flight flight, Seat seat) {
        this.bookingId = UUID.randomUUID().toString();
        this.passenger = passenger;
        this.flight = flight;
        this.seat = seat;
        this.price = 250.00; // Example fixed price
    }

    // Getters
    public String getBookingId() {
        return bookingId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public Seat getSeat() {
        return seat;
    }

    public double getPrice() {
        return price;
    }
}

/**
 * The main class that orchestrates the entire booking system.
 */
public class FlightBookingSystem {
    private List<Flight> flights;
    private List<Booking> bookings;
    private Scanner scanner;

    public FlightBookingSystem() {
        this.flights = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        initializeFlights();
    }

    /**
     * Initializes a few sample flights for demonstration.
     */
    private void initializeFlights() {
        flights.add(new Flight("AirIndia101", "kolkata", "Bangalore", "10:00 AM", 50));
        flights.add(new Flight("Vistara202", "Delhi", "Paris", "02:30 PM", 30));
        flights.add(new Flight("GoFirst303", "America", "Mumbai", "08:00 AM", 40));
    }

    /**
     * Displays all available flights.
     */
    public void displayFlights() {
        System.out.println("--- Available Flights ---");
        for (Flight flight : flights) {
            System.out.println("Flight " + flight.getFlightNumber() + ": " + flight.getOrigin() + " to " + flight.getDestination() + " at " + flight.getDepartureTime());
        }
        System.out.println("-------------------------");
    }

    /**
     * Allows a user to book a flight.
     */
    public void bookFlight() {
        displayFlights();
        System.out.print("Enter flight number to book: ");
        String flightNumber = scanner.nextLine().trim();

        Flight selectedFlight = null;
        for (Flight flight : flights) {
            if (flight.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                selectedFlight = flight;
                break;
            }
        }

        if (selectedFlight == null) {
            System.out.println("Invalid flight number. Please try again.");
            return;
        }

        displayAvailableSeats(selectedFlight);

        System.out.print("Enter seat number to book: ");
        String seatNumber = scanner.nextLine().trim();

        Seat selectedSeat = selectedFlight.findSeat(seatNumber);
        if (selectedSeat == null || selectedSeat.isBooked()) {
            System.out.println("Invalid or already booked seat. Please try again.");
            return;
        }

        // Get passenger details
        System.out.print("Enter your name: ");
        String passengerName = scanner.nextLine().trim();
        System.out.print("Enter your contact info (email/phone): ");
        String contactInfo = scanner.nextLine().trim();

        Passenger passenger = new Passenger(passengerName, contactInfo);
        Booking newBooking = new Booking(passenger, selectedFlight, selectedSeat);

        // Process payment (simulated)
        System.out.println("Processing payment of $" + newBooking.getPrice() + "...");
        System.out.println("Payment successful!");

        // Update booking status
        selectedSeat.setBooked(true);
        bookings.add(newBooking);

        System.out.println("Booking successful! Your booking ID is: " + newBooking.getBookingId());
    }

    /**
     * Displays available and booked seats for a given flight.
     * @param flight The flight whose seats are to be displayed.
     */
    private void displayAvailableSeats(Flight flight) {
        System.out.println("--- Available and Booked Seats for Flight " + flight.getFlightNumber() + " ---");
        for (Seat seat : flight.getSeats()) {
            System.out.println("Seat " + seat.getSeatNumber() + ": " + (seat.isBooked() ? "Booked" : "Available"));
        }
        System.out.println("-----------------------------------------------------");
    }

    /**
     * The main method that provides the user interface loop.
     */
    public void run() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Flight Booking System Menu ---");
            System.out.println("1. Display Flights");
            System.out.println("2. Book a Flight");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    displayFlights();
                    break;
                case "2":
                    bookFlight();
                    break;
                case "3":
                    exit = true;
                    System.out.println("Thank you for using the Flight Booking System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 3.");
            }
        }
        scanner.close();
    }

    public static void main(String[] args) {
        FlightBookingSystem system = new FlightBookingSystem();
        system.run();
    }
}
