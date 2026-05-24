package ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.Train;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class TrainService {

    public static final String TRAIN_DATA_FILE = "app/src/main/java/ticket/booking/localDb/trains.json";

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public List<Train> trainList;

    public TrainService() throws IOException {
        // Initialize train data, this can be from a database or hardcoded for simplicity

        this.trainList = loadTrainsFromFile();
    }


    public static List<Train> loadTrainsFromFile() throws IOException {

        File trains = new File(TRAIN_DATA_FILE);
        return objectMapper.readValue(trains, new TypeReference<List<Train>>() {
        });

    }

    public List<Train> searchTrains(String source, String destination) {

        return trainList.stream().filter(train -> getValidTrain(train, source, destination)).toList();

    }

    public boolean getValidTrain(Train train, String source, String destination) {
        List<String> stationOrder = train.getStationNames();
        int sourceIndex = stationOrder.indexOf(source);
        int destinationIndex = stationOrder.indexOf(destination);

        return sourceIndex != -1 && destinationIndex != -1 && sourceIndex < destinationIndex;

    }

}
