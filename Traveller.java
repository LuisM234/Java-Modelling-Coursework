import java.time.LocalDate;

public final class Traveller {
    private final String name;
    private final String passportNumber;
    private final LocalDate dateOfBirth;

    /**
     * Constructs a new Traveller with the specified details.
     * @param name The full name of the traveller
     * @param passportNumber The passport number of the traveller
     * @param dateOfBirth The date of birth of the traveller
     * @throws IllegalArgumentException if any parameter is null, empty, or invalid
     */
    public Traveller(String name, String passportNumber, LocalDate dateOfBirth) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (passportNumber == null || passportNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Passport number cannot be null or empty");
        }
        if (dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Invalid date of birth");
        }

        this.name = name;
        this.passportNumber = passportNumber;
        this.dateOfBirth = dateOfBirth;
    }

    /**
     * Gets the name of the traveller.
     * @return The traveller's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the passport number of the traveller.
     * @return The traveller's passport number
     */
    public String getPassportNumber() {
        return passportNumber;
    }

    /**
     * Gets the date of birth of the traveller.
     * @return The traveller's date of birth
     */
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
}

