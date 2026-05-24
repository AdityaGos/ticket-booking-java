package ticket.booking.entities;

import java.util.Date;

public class Ticket {
    private String ticketId;
    private String userId;
    private Date dateOfTravel;
    private String source;
    private String destination;
    private Train train;

    // Full Constructor
    public Ticket(String ticketId, String userId, Date dateOfTravel, String source, String destination, Train train) {
        this.ticketId = ticketId;
        this.userId = userId;
        this.dateOfTravel = dateOfTravel;
        this.source = source;
        this.destination = destination;
        this.train = train;
    }

    // Default Constructor
    public Ticket() {
    }

    // Getters

    public String getTicketInfo() {
        return String.format("Ticket ID: %s, belong to User ID: %s, Date of Travel: %s, Source: %s, Destination: %s", ticketId, userId, dateOfTravel, source, destination);
    }

    public String getTicketId() {
        return this.ticketId;
    }

    public String getUserId() {
        return this.userId;
    }

    public Date getDateOfTravel() {
        return this.dateOfTravel;
    }

    public String getSource() {
        return this.source;
    }

    public String getDestination() {
        return this.destination;
    }

    public Train getTrain() {
        return this.train;
    }

    // Setters
    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setDateOfTravel(Date dateOfTravel) {
        this.dateOfTravel = dateOfTravel;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    // toString method for better representation
    @Override
    public String toString() {
        return "Ticket{" + "ticketId='" + ticketId + '\'' + ", userId='" + userId + '\'' + ", dateOfTravel=" + dateOfTravel + ", source='" + source + '\'' + ", destination='" + destination + '\'' + ", train=" + train + '}';
    }
}
