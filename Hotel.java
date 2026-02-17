/**
 * Represents a hotel where accommodations can be booked.
 * This class stores information about the hotel including its name
 * and physical address.
 * This class is immutable.
 */
public final class Hotel {
    private final String hotelName;
    private final String address;

    /**
     * Constructs a new Hotel with the specified details.
     * @param hotelName The name of the hotel
     * @param address The physical address of the hotel
     * @throws IllegalArgumentException if any parameter is null or empty
     */
    public Hotel(String hotelName, String address) {
        if (hotelName == null || hotelName.trim().isEmpty()) {
            throw new IllegalArgumentException("Hotel name cannot be null or empty");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be null or empty");
        }

        this.hotelName = hotelName;
        this.address = address;
    }

    /**
     * Gets the name of the hotel.
     * @return The hotel name
     */
    public String getHotelName() {
        return hotelName;
    }

    /**
     * Gets the address of the hotel.
     * @return The hotel address
     */
    public String getAddress() {
        return address;
    }
}{
}
