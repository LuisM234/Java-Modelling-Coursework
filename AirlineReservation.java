import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Represents a flight reservation with an airline.
 * This class extends Reservation and includes flight-specific details
 * such as flight number, seat class, and travel date/time.
 * This class is immutable.
 */
public final class AirlineReservation extends Reservation {
    private final String flightNumber;
    private final String seatClass;
    private final LocalDate travelDate;
    private final LocalTime travelTime;
    private final String airlineCode;

    /**
     * Constructs a new AirlineReservation with the specified details.
     * @param bookingNumber The unique booking reference number
     * @param travellerPassportNumbers List of passport numbers of all travellers
     * @param flightNumber The flight number
     * @param seatClass The class of seat (e.g., Economy, Business, First)
     * @param travelDate The date of travel
     * @param travelTime The time of departure
     * @param airline The airline operating the flight
     * @throws IllegalArgumentException if any parameter is null, empty, or invalid
     */
    public AirlineReservation(String bookingNumber, List<String> travellerPassportNumbers,
                              String flightNumber, String seatClass, LocalDate travelDate,
                              LocalTime travelTime, Airline airline) {
        super(bookingNumber, travellerPassportNumbers);

        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Flight number cannot be null or empty");
        }
        if (seatClass == null || seatClass.trim().isEmpty()) {
            throw new IllegalArgumentException("Seat class cannot be null or empty");
        }
        if (travelDate == null) {
            throw new IllegalArgumentException("Travel date cannot be null");
        }
        if (travelTime == null) {
            throw new IllegalArgumentException("Travel time cannot be null");
        }
        if (airline == null) {
            throw new IllegalArgumentException("Airline cannot be null");
        }

        this.flightNumber = flightNumber;
        this.seatClass = seatClass;
        this.travelDate = travelDate;
        this.travelTime = travelTime;
        this.airlineCode = airline.getAirlineCode();
    }

    /**
     * Gets the flight number.
     * @return The flight number
     */
    public String getFlightNumber() {
        return flightNumber;
    }

    /**
     * Gets the class of seat booked.
     * @return The seat class
     */
    public String getSeatClass() {
        return seatClass;
    }

    /**
     * Gets the date of travel.
     * @return The travel date
     */
    public LocalDate getTravelDate() {
        return travelDate;
    }

    /**
     * Gets the time of departure.
     * @return The travel time
     */
    public LocalTime getTravelTime() {
        return travelTime;
    }

    /**
     * Gets the airline code for this reservation.
     * @return The airline code
     */
    public String getAirlineCode() {
        return airlineCode;
    }
}
