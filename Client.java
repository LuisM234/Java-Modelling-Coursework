/**
 * Represents a client who makes reservations in the system.
 * The client is the primary person responsible for all bookings and
 * provides contact information for the reservations.
 * This class is immutable.
 */
public final class Client {
    private final String clientId;
    private final String name;
    private final String address;

    /**
     * Constructs a new Client with the specified details.
     * @param clientId The unique identifier for the client
     * @param name The full name of the client
     * @param address The contact address of the client
     * @throws IllegalArgumentException if any parameter is null or empty
     */
    public Client(String clientId, String name, String address) {
        if (clientId == null || clientId.trim().isEmpty()) {
            throw new IllegalArgumentException("Client ID cannot be null or empty");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be null or empty");
        }

        this.clientId = clientId;
        this.name = name;
        this.address = address;
    }

    /**
     * Gets the unique identifier of the client.
     * @return The client ID
     */
    public String getClientId() {
        return clientId;
    }

    /**
     * Gets the name of the client.
     * @return The client's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the address of the client.
     * @return The client's address
     */
    public String getAddress() {
        return address;
    }
}