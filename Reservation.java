import java.time.LocalDateTime;
import java.util.List;

/**
 * Abstract base class for all types of reservations.
 * This class contains common attributes shared by all reservation types
 * including booking number, creation date, and traveller references.
 * This class is immutable.
 */
public abstract class Reservation {
    private final String bookingNumber;
    private final LocalDateTime createdDate;
    private final List<String> travellerPassportNumbers;

    /**
     * Constructs a new Reservation with the specified details.
     * @param bookingNumber The unique booking reference number
     * @param travellerPassportNumbers List of passport numbers of all travellers
     * @throws IllegalArgumentException if booking number is null/empty or travellers list is null/empty
     */
    protected Reservation(String bookingNumber, List<String> travellerPassportNumbers) {
        if (bookingNumber == null || bookingNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Booking number cannot be null or empty");
        }
        if (travellerPassportNumbers == null || travellerPassportNumbers.isEmpty()) {
            throw new IllegalArgumentException("At least one traveller is required");
        }

        this.bookingNumber = bookingNumber;
        this.createdDate = LocalDateTime.now();
        this.travellerPassportNumbers = List.copyOf(travellerPassportNumbers);
    }

    /**
     * Gets the booking number for this reservation.
     * @return The booking number
     */
    public String getBookingNumber() {
        return bookingNumber;
    }

    /**
     * Gets the date and time when this reservation was created.
     * @return The creation date and time
     */
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    /**
     * Gets the list of passport numbers for all travellers on this reservation.
     * @return Unmodifiable list of passport numbers
     */
    public List<String> getTravellerPassportNumbers() {
        return travellerPassportNumbers;
    }
}

