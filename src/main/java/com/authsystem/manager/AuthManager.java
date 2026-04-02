import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class AuthManager {
    // Method to hash a password using SHA-256
    public String hashPassword(String password) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(hash);
    }

    // Method to verify a password against a hashed value
    public boolean verifyPassword(String password, String hashedPassword) throws NoSuchAlgorithmException {
        String hashedInput = hashPassword(password);
        return hashedInput.equals(hashedPassword);
    }

    // Placeholder for login state management (session handling)
    public void manageLoginState(boolean isLoggedIn) {
        if (isLoggedIn) {
            // Code to manage user session
            System.out.println("User logged in");
        } else {
            // Code to handle logout
            System.out.println("User logged out");
        }
    }
}