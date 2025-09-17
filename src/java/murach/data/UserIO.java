package murach.data;

import java.io.*;
import murach.business.User;

public class UserIO {

    public static void add(User user, String path) {
        PrintWriter out = null;
        try {
            File file = new File(path);
            out = new PrintWriter(new FileWriter(file, true));
            out.println(user.getEmail() + "|" 
                      + user.getFirstName() + "|" 
                      + user.getLastName());
        } catch (IOException e) {
            System.out.println("Error writing user: " + e);
        } finally {
            if (out != null) {
                out.close();
            }
        }
    }

    public static User getUser(String emailAddress, String path) {
        BufferedReader in = null;
        try {
            File file = new File(path);
            in = new BufferedReader(new FileReader(file));

            String line;
            while ((line = in.readLine()) != null) {
                String[] columns = line.split("\\|");
                if (columns.length >= 3) {
                    String email = columns[0];
                    String firstName = columns[1];
                    String lastName = columns[2];
                    if (email.equalsIgnoreCase(emailAddress)) {
                        User user = new User();
                        user.setEmail(email);
                        user.setFirstName(firstName);
                        user.setLastName(lastName);
                        return user;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading user: " + e);
        } finally {
            try {
                if (in != null) in.close();
            } catch (IOException e) {
                System.out.println("Error closing reader: " + e);
            }
        }
        return null;
    }
}
