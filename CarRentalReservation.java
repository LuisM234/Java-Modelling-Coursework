import java.time.LocalDate;
import java.util.List;

/**
 * Represents a car rental reservation.
 * This class extends Reservation and includes car rental-specific details
 * such as car type, rental period, and authorized driver license numbers.
 * This class is immutable.
 */
public final class CarRentalReservation extends Reservation {
    private final String carType;
    private final LocalDate startDate;
    private final int daysOfHire;
    private final List<String> driversLicenseNumbers;

    /**
     * Constructs a new CarRentalReservation with the specified details.
     * @param bookingNumber The unique booking reference number
     * @param travellerPassportNumbers List of passport numbers of all travellers
     * @param carType The type of car requested
     * @param startDate The start date of the rental
     * @param daysOfHire The number of days the car is hired for
     * @param driversLicenseNumbers List of license numbers of authorized drivers
     * @throws IllegalArgumentException if any parameter is null, empty, or invalid
     */
    public CarRentalReservation(String bookingNumber, List<String> travellerPassportNumbers,
                                String carType, LocalDate startDate, int daysOfHire,
                                List<String> driversLicenseNumbers) {
        super(bookingNumber, travellerPassportNumbers);

        if (carType == null || carType.trim().isEmpty()) {
            throw new IllegalArgumentException("Car type cannot be null or empty");
        }
        if (startDate == null) {
            throw new IllegalArgumentException("Start date cannot be null");
        }
        if (daysOfHire <= 0) {
            throw new IllegalArgumentException("Days of hire must be positive");
        }
        if (driversLicenseNumbers == null || driversLicenseNumbers.isEmpty()) {
            throw new IllegalArgumentException("At least one driver license number is required");
        }

        this.carType = carType;
        this.startDate = startDate;
        this.daysOfHire = daysOfHire;
        this.driversLicenseNumbers = List.copyOf(driversLicenseNumbers);
    }

    /**
     * Gets the type of car rented.
     * @return The car type
     */
    public String getCarType() {
        return carType;
    }

    /**
     * Gets the start date of the rental period.
     * @return The start date
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * Gets the number of days the car is hired for.
     * @return The days of hire
     */
    public int getDaysOfHire() {
        return daysOfHire;
    }

    /**
     * Gets the list of driver license numbers for authorized drivers.
     * @return Unmodifiable list of driver license numbers
     */
    public List<String> getDriversLicenseNumbers() {
        return driversLicenseNumbers;
    }
}
