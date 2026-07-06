package ticket.booking.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

public class Ticket {
    @JsonProperty("ticket_id")
    private String ticketId;
    @JsonProperty("user_id")
    private String userId;
    @JsonProperty("date_of_travel")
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
    @JsonIgnore
    public String getTicketInfo() {
        return String.format("Ticket ID: %s, belong to User ID: %s, Date of Travel: %s, Source: %s, Destination: %s", ticketId, userId, dateOfTravel, source, destination);
    }

    public String getTicketId() {
        return this.ticketId;
    }

    // Setters
    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Date getDateOfTravel() {
        return this.dateOfTravel;
    }

    public void setDateOfTravel(Date dateOfTravel) {
        this.dateOfTravel = dateOfTravel;
    }

    public String getSource() {
        return this.source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return this.destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Train getTrain() {
        return this.train;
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
