import java.time.LocalDate;
import java.util.List;

/**
 * Represents a hotel accommodation reservation.
 * This class extends Reservation and includes hotel-specific details
 * such as room type, check-in and check-out dates.
 * This class is immutable.
 */
public final class HotelReservation extends Reservation {
    private final String roomType;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final String hotelName;

    /**
     * Constructs a new HotelReservation with the specified details.
     * @param bookingNumber The unique booking reference number
     * @param travellerPassportNumbers List of passport numbers of all travellers
     * @param roomType The type of room (twin, single, or double)
     * @param startDate The check-in date
     * @param endDate The check-out date
     * @param hotel The hotel where the room is booked
     * @throws IllegalArgumentException if any parameter is null, empty, or invalid
     */
    public HotelReservation(String bookingNumber, List<String> travellerPassportNumbers,
                            String roomType, LocalDate startDate, LocalDate endDate,
                            Hotel hotel) {
        super(bookingNumber, travellerPassportNumbers);

        if (roomType == null || !roomType.matches("(?i)(twin|single|double)")) {
            throw new IllegalArgumentException("Room type must be twin, single, or double");
        }
        if (startDate == null) {
            throw new IllegalArgumentException("Start date cannot be null");
        }
        if (endDate == null) {
            throw new IllegalArgumentException("End date cannot be null");
        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date must be after start date");
        }
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel cannot be null");
        }

        this.roomType = roomType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.hotelName = hotel.getHotelName();
    }

    /**
     * Gets the type of room booked.
     * @return The room type
     */
    public String getRoomType() {
        return roomType;
    }

    /**
     * Gets the check-in date.
     * @return The start date
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * Gets the check-out date.
     * @return The end date
     */
    public LocalDate getEndDate() {
        return endDate;
    }

    /**
     * Gets the name of the hotel for this reservation.
     * @return The hotel name
     */
    public String getHotelName() {
        return hotelName;
    }
}
