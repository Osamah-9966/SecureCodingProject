package SecureFinal;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Read {

    private static final String FILE_NAME = "shiptrack_users.txt";

    public static void main(String[] args) {

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            System.out.println("----- ShipTrack Customers -----");

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 5) {
                    System.out.println("Name: " + parts[0]);
                    System.out.println("ID Number: " + parts[1]);
                    System.out.println("Contact Number: " + parts[2]);
                    System.out.println("Username: " + parts[3]);
                    System.out.println("Password: [HASHED AND HIDDEN]");
                    System.out.println("------------------------------");
                }
            }

        } catch (IOException e) {
            System.out.println("Error: Could not read customer information.");
        }
    }
}
