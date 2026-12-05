package murach.data;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

import murach.business.User;

public class UserIO {

    public static synchronized boolean add(User user, String filepath) {
        if (user == null || filepath == null) {
            return false;
        }
        try {
            File file = new File(filepath);
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            try (PrintWriter out = new PrintWriter(
                    new OutputStreamWriter(new FileOutputStream(file, true), StandardCharsets.UTF_8))) {
                out.println(sanitizeField(user.getEmail()) + "|"
                        + sanitizeField(user.getFirstName()) + "|"
                        + sanitizeField(user.getLastName()));
            }
            return true;
        } catch (IOException e) {
            System.err.println(e);
            return false;
        }
    }

    public static User getUser(String email, String filepath) {
        if (email == null || email.isBlank() || filepath == null) {
            return null;
        }
        File file = new File(filepath);
        if (!file.exists()) {
            return null;
        }
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 3) {
                    String emailAddress = parts[0].trim();
                    if (emailAddress.equalsIgnoreCase(email.trim())) {
                        String firstName = parts[1].trim();
                        String lastName = parts[2].trim();
                        return new User(firstName, lastName, emailAddress);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println(e);
        }
        return null;
    }

    public static ArrayList<User> getUsers(String filepath) {
        ArrayList<User> users = new ArrayList<>();
        if (filepath == null) {
            return users;
        }
        File file = new File(filepath);
        if (!file.exists()) {
            return users;
        }
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 3) {
                    String email = parts[0].trim();
                    String firstName = parts[1].trim();
                    String lastName = parts[2].trim();
                    users.add(new User(firstName, lastName, email));
                }
            }
        } catch (IOException e) {
            System.err.println(e);
        }
        return users;
    }

    private static String sanitizeField(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("|", " ").replace("\r", "").replace("\n", "").trim();
    }
}
