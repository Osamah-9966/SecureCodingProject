package SecureFinal;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class Write {

    private static final String FILE_NAME = "shiptrack_users.txt";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            System.out.print("Enter customer name: ");
            String name = input.nextLine();

            System.out.print("Enter ID number: ");
            String idNumber = input.nextLine();

            System.out.print("Enter contact number: ");
            String contactNumber = input.nextLine();

            System.out.print("Enter username: ");
            String username = input.nextLine();

            System.out.print("Enter password: ");
            String password = input.nextLine();

            String hashedPassword = hashPassword(password);

            writer.write(name + "," + idNumber + "," + contactNumber + "," + username + "," + hashedPassword);
            writer.newLine();

            System.out.println("Customer account was saved successfully.");

        } catch (IOException e) {
            System.out.println("Error: Could not write to the file.");
        } catch (NoSuchAlgorithmException e) {
            System.out.println("Error: Hashing algorithm is not available.");
        }

        input.close();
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
