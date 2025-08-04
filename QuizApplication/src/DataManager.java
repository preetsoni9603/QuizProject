import java.io.*;
import java.util.*;

public class DataManager {
    private static final String USER_FILE = "resources/users.txt";
    private static final String SCORE_FILE = "resources/scores.txt";

    public static boolean registerUser(User user) throws IOException {
        List<User> users = getAllUsers();
        for (User u : users) {
            if (u.getUsername().equals(user.getUsername())) return false;
        }
        BufferedWriter bw = new BufferedWriter(new FileWriter(USER_FILE, true));
        bw.write(user.getUsername() + "," + user.getPassword());
        bw.newLine();
        bw.close();
        return true;
    }

    public static boolean authenticate(String username, String password) throws IOException {
        List<User> users = getAllUsers();
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    public static List<User> getAllUsers() throws IOException {
        List<User> users = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(USER_FILE));
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length == 2) {
                users.add(new User(parts[0], parts[1]));
            }
        }
        br.close();
        return users;
    }

    public static void saveScore(String username, int score) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(SCORE_FILE, true));
        bw.write(username + "," + score);
        bw.newLine();
        bw.close();
    }

    public static List<String> getScores(String username) throws IOException {
        List<String> scores = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(SCORE_FILE));
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length == 2 && parts[0].equals(username)) {
                scores.add("Score: " + parts[1]);
            }
        }
        br.close();
        return scores;
    }
}
