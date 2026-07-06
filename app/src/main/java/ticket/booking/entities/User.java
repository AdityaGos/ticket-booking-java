package ticket.booking.entities;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class User {

    // private because no one can access it directly from outside the class,
    // we will provide getter and setter methods to access these variables
    @JsonProperty("name")
    private String name;
    @JsonProperty("password")
    private String password;
    @JsonProperty("hashed_password")
    private String hashPassword;
    @JsonProperty("tickets_booked")
    private List<Ticket> ticketsBooked;
    @JsonProperty("user_id")
    private String userId;

    public User(String name, String password, String userId, List<Ticket> ticketsBooked, String hashPassword) {
        this.name = name;
        this.password = password;
        this.hashPassword = hashPassword;
        this.ticketsBooked = ticketsBooked;
        this.userId = userId;
    }


    public User() {

    }

    public String getName() {
        return name;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public List<Ticket> getTicketsBooked() {
        return ticketsBooked;
    }

    public void setTicketsBooked(List<Ticket> ticketsBooked) {
        this.ticketsBooked = ticketsBooked;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getHashPassword() {
        return hashPassword;
    }

    public void setHashPassword(String hashPassword) {
        this.hashPassword = hashPassword;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void printTickets() {
        if (!ticketsBooked.isEmpty()) {
            for (Ticket ticket : ticketsBooked) {
                System.out.println(ticket.getTicketInfo());
            }
        } else {
            System.out.println("No tickets booked yet.");
        }
    }


    public String toString() {
        return "name:'" + name + '\'' +
                ", password:'" + password + '\'' +
                ", hashPassword:'" + hashPassword + '\'' +
                ", userId:'" + userId + '\'' +
                ", ticketsBooked:" + ticketsBooked +
                '}';
    }
}

