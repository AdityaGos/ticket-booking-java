package ticket.booking.util;

import org.mindrot.jbcrypt.BCrypt;

public class UserServiceUtil {

    public static String hashPassword(String plainPassword) {
        // Simple hashing using Java's built-in hashCode (not secure for production)
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt());
    }
   public static boolean checkPassword(String plainPassword, String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}
