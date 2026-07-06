package ticket.booking.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

public class Train {
    @JsonProperty("train_id")
    private String trainId;
    private String source;
    private String destination;
    @JsonProperty("train_no")
    private String trainNumber;
    @JsonProperty("departure_time")
    private String departureTime;
    @JsonProperty("arrival_time")
    private String arrivalTime;
    @JsonProperty("seats")
    private List<List<Integer>> seats;
    @JsonProperty("station_times")
    private Map<String, String> stationTimes;
    @JsonProperty("stations")
    private List<String> stationNames;

    // Constructor
    public Train(String trainId, String source, String destination,
                 String trainNumber, String departureTime, String arrivalTime,
                 List<List<Integer>> seats, Map<String, String> stationTimes,
                 List<String> stationNames) {
        this.trainId = trainId;
        this.source = source;
        this.destination = destination;
        this.trainNumber = trainNumber;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.seats = seats;
        this.stationTimes = stationTimes;
        this.stationNames = stationNames;
    }

    // Default constructor
    public Train() {
    }

    // Getters
    public String getTrainId() {
        return this.trainId;
    }

    // Setters
    public void setTrainId(String trainId) {
        this.trainId = trainId;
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

    public String getTrainNumber() {
        return this.trainNumber;
    }

    public void setTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
    }

    public String getDepartureTime() {
        return this.departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return this.arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public List<List<Integer>> getSeats() {
        return this.seats;
    }

    public void setSeats(List<List<Integer>> seats) {
        this.seats = seats;
    }

    public Map<String, String> getStationTimes() {
        return this.stationTimes;
    }

    public void setStationTimes(Map<String, String> stationTimes) {
        this.stationTimes = stationTimes;
    }

    public List<String> getStationNames() {
        return this.stationNames;
    }

    public void setStationNames(List<String> stationNames) {
        this.stationNames = stationNames;
    }

    @JsonIgnore
    public String getTrainInfo() {
        return String.format("Aditya Train %s from %s to %s (Train Number: %s)", trainId, source, destination, trainNumber);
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
