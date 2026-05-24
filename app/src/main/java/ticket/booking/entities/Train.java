package ticket.booking.entities;

import java.util.List;
import java.util.Map;

public class Train {
    private String trainId;
    private String source;
    private String destination;
    private String trainNumber;
    private List<List<Integer>> seats;
    private Map<String, String> stationTimes;
    private List<String> stationNames;
    
    // Constructor
    public Train(String trainId, String source, String destination, 
                 String trainNumber, List<List<Integer>> seats, Map<String, String> stationTimes,
                 List<String> stationNames) {
        this.trainId = trainId;
        this.source = source;
        this.destination = destination;
        this.trainNumber = trainNumber;
        this.seats = seats;
        this.stationTimes = stationTimes;
        this.stationNames = stationNames;
    }
    
    // Default constructor
    public Train() {}
    
    // Getters
    public String getTrainId() {
        return this.trainId;
    }
    
    public String getSource() {
        return this.source;
    }
    
    public String getDestination() {
        return this.destination;
    }
    
    public String getTrainNumber() {
        return this.trainNumber;
    }
    
    public List<List<Integer>> getSeats() {
        return this.seats;
    }
    
    public Map<String, String> getStationTimes() {
        return this.stationTimes;
    }
    
    public List<String> getStationNames() {
        return this.stationNames;
    }
    
    // Setters
    public void setTrainId(String trainId) {
        this.trainId = trainId;
    }
    
    public void setSource(String source) {
        this.source = source;
    }
    
    public void setDestination(String destination) {
        this.destination = destination;
    }
    
    public void setTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
    }
    
    public void setSeats(List<List<Integer>> seats) {
        this.seats = seats;
    }
    
    public void setStationTimes(Map<String, String> stationTimes) {
        this.stationTimes = stationTimes;
    }
    
    public void setStationNames(List<String> stationNames) {
        this.stationNames = stationNames;
    }

    public String getTrainInfo(){
        return String.format("Train %s from %s to %s (Train Number: %s)", trainId, source, destination, trainNumber);
    }
    // toString method for better representation
    @Override
    public String toString() {
        return "Train{" +
                "trainId='" + trainId + '\'' +
                ", source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", trainNumber='" + trainNumber + '\'' +
                '}';
    }
}
