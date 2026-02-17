import java.time.LocalDate;
import java.util.List;

/**
 * Represents a travel insurance reservation.
 * This class extends Reservation and includes insurance-specific details
 * such as coverage period and level of cover.
 * This class is immutable.
 */
public final class InsuranceReservation extends Reservation {
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final String levelOfCover;

    /**
     * Constructs a new InsuranceReservation with the specified details.
     * @param bookingNumber The unique booking reference number
     * @param travellerPassportNumbers List of passport numbers of all travellers
     * @param startDate The start date of insurance coverage
     * @param endDate The end date of insurance coverage
     * @param levelOfCover The level of insurance cover (bronze, silver, or gold)
     * @throws IllegalArgumentException if any parameter is null, empty, or invalid
     */
    public InsuranceReservation(String bookingNumber, List<String> travellerPassportNumbers,
                                LocalDate startDate, LocalDate endDate, String levelOfCover) {
        super(bookingNumber, travellerPassportNumbers);

        if (startDate == null) {
            throw new IllegalArgumentException("Start date cannot be null");
        }
        if (endDate == null) {
            throw new IllegalArgumentException("End date cannot be null");
        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date must be after start date");
        }
        if (levelOfCover == null || !levelOfCover.matches("(?i)(bronze|silver|gold)")) {
            throw new IllegalArgumentException("Level of cover must be bronze, silver, or gold");
        }

        this.startDate = startDate;
        this.endDate = endDate;
        this.levelOfCover = levelOfCover;
    }

    /**
     * Gets the start date of insurance coverage.
     * @return The start date
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * Gets the end date of insurance coverage.
     * @return The end date
     */
    public LocalDate getEndDate() {
        return endDate;
    }

    /**
     * Gets the level of insurance cover.
     * @return The level of cover (bronze, silver, or gold)
     */
    public String getLevelOfCover() {
        return levelOfCover;
    }
}
