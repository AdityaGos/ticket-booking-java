package ticket.booking.entities;

import java.util.List;

public class User {

    // private because no one can access it directly from outside the class,
    // we will provide getter and setter methods to access these variables
    private String name;
    private String password;
    private String hashPassword;
    private List<Ticket> ticketsBooked;
    private String userId;
    
    public User(String name, String password, String userId , List<Ticket> ticketsBooked,String hashPassword) {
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

    public List<Ticket> getTicketsBooked() {
        return ticketsBooked;
    }
    
    public String getPassword() {
        return password;
    }
    
    public String getHashPassword() {
        return hashPassword;
    }
    
    public String getUserId() {
        return userId;
    }
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public void setHashPassword(String hashPassword) {
        this.hashPassword = hashPassword;
    }
    
    public void setTicketsBooked(List<Ticket> ticketsBooked) {
        this.ticketsBooked = ticketsBooked;
    }
    
    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void printTickets()
    {
        for (Ticket ticket : ticketsBooked) {
            System.out.println(ticket.getTicketInfo());
        }
    }
    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", userId='" + userId + '\'' +
                '}';
    }
}
