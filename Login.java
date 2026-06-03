package SecureFinal;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Login {

    private static final String FILE_NAME = "shiptrack_users.txt";
    private static final int MAX_LOGIN_ATTEMPTS = 3;
    private static final Logger LOGGER = Logger.getLogger("ShipTrackLoginLog");

    static {
        try {
            FileHandler fileHandler = new FileHandler("shiptrack_login.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fileHandler);
            LOGGER.setUseParentHandlers(false);
        } catch (IOException e) {
            System.out.println("Logger has problem.");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < MAX_LOGIN_ATTEMPTS && !loggedIn) {
            System.out.print("Enter username: ");
            String username = input.nextLine();

            System.out.print("Enter password: ");
            String password = input.nextLine();

            try {
                String hashedPassword = hashPassword(password);

                if (checkLogin(username, hashedPassword)) {
                    System.out.println("Login successful. Welcome to ShipTrack.");
                    LOGGER.info("Successful login for username: " + username);
                    loggedIn = true;
                } else {
                    attempts++;
                    System.out.println("Wrong username or password.");
                    LOGGER.warning("Failed login attempt for username: " + username);
                }

            } catch (IOException e) {
                System.out.println("Error: Could not read user file.");
                LOGGER.warning("Login failed because user file could not be read.");
                break;
            } catch (NoSuchAlgorithmException e) {
                System.out.println("Error: Hashing algorithm is not available.");
                LOGGER.warning("Login failed because hashing algorithm is not available.");
                break;
            }
        }

        if (!loggedIn) {
            System.out.println("Account access blocked after too many failed attempts.");
            LOGGER.warning("Maximum login attempts reached.");
        }

        input.close();
    }

    public static boolean checkLogin(String username, String hashedPassword) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 5) {
                    String storedUsername = parts[3];
                    String storedHashedPassword = parts[4];

                    if (storedUsername.equals(username) && storedHashedPassword.equals(hashedPassword)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public static String hashPassword(String plaintext) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(plaintext.getBytes());

        StringBuilder hexString = new StringBuilder();

        for (byte b : hashBytes) {
            hexString.append(String.format("%02x", b));
        }

        return hexString.toString();
    }
}
