/**
 * Represents an airline company that operates flights.
 * This class stores information about the airline including its name
 * and airline code.
 * This class is immutable.
 */
public final class Airline {
    private final String airlineName;
    private final String airlineCode;

    /**
     * Constructs a new Airline with the specified details.
     * @param airlineName The full name of the airline
     * @param airlineCode The airline's unique code (e.g., BA, AA)
     * @throws IllegalArgumentException if any parameter is null or empty
     */
    public Airline(String airlineName, String airlineCode) {
        if (airlineName == null || airlineName.trim().isEmpty()) {
            throw new IllegalArgumentException("Airline name cannot be null or empty");
        }
        if (airlineCode == null || airlineCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Airline code cannot be null or empty");
        }

        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
    }

    /**
     * Gets the name of the airline.
     * @return The airline name
     */
    public String getAirlineName() {
        return airlineName;
    }

    /**
     * Gets the airline code.
     * @return The airline code
     */
    public String getAirlineCode() {
        return airlineCode;
    }
}