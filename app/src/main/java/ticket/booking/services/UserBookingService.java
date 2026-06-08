package ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.util.UserServiceUtil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserBookingService {

    //object mapper is used to convert java object to json and json to java object
    private static final ObjectMapper objectMapper = new ObjectMapper();
    // final because it is a constant , and we don't want to change it
    private static final String USER_FILE_PATH = "app/src/main/java/ticket/booking/localDb/users.json";
    private static final String USER_FILE_PATH1 = "app/src/main/java/ticket/booking/localDb/userTest.json";
    private User user;
    // static because no one can change the path
    // this userList will store the local user.json
    private List<User> userList;

    // this constructor is called 1st after creating the instance of class
    public UserBookingService(User user1) throws IOException {

        // deserialization of user data from json file to java object
        this.user = user1;
        System.out.println("Loaded user: " + this.user);
        loadUserFromFile();
    }

    public UserBookingService() throws IOException {

        System.out.println("Loading user data from file...");
        loadUserFromFile();

    }

    public void loadUserFromFile() throws IOException {
        File users = new File(USER_FILE_PATH);
        System.out.println("calling --loadUserFromFile ");
        userList = objectMapper.readValue(users, new TypeReference<List<User>>() {
        });
        System.out.println("Loaded users: " + userList);
    }

    public Boolean loginUser() {
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(), user1.getHashPassword());
        }).findFirst();
        return foundUser.isPresent();

    }

    public void saveUserListToFile() throws IOException {

        File userFile = new File(USER_FILE_PATH1);

        // serialization of user data from java object to json file
        objectMapper.writeValue(userFile, userList);
    }

    public Boolean signUp(User user) {
        try {
//            this.user = user;
            userList.add(user);
            saveUserListToFile();
            System.out.println(userList);
            return Boolean.TRUE;


        } catch (IOException ex) {
            return Boolean.FALSE;

        }
    }

    public void fetchBookings() {
        user.printTickets();
    }

    public void cancelTicket(String ticketId) {
        Optional<User> foundUser = userList.stream().
                filter(user1 -> user1.getUserId().equalsIgnoreCase(user.getUserId())).findFirst();
        System.out.println(foundUser);
    }

    public List<Train> getTrains(String source, String destination) {
        try {
            TrainService trainService = new TrainService();
            return trainService.searchTrains(source, destination);
        } catch (IOException ex) {
            System.out.println(ex.toString());
            return new ArrayList<>();
        }

    }
}
