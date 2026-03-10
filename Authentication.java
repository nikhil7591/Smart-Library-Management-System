package SmartLIbrarySystem;

import java.util.HashMap;
import java.util.Map;
 
public class Authentication {
    private final Map<String, String> adminCredentials;
    private final Map<String, String> userCredentials;
    private String currentRole;
    private int currentUserId;

    public Authentication() {
        adminCredentials = new HashMap<>();
        userCredentials = new HashMap<>();
        currentRole = "guest";
        currentUserId = -1;


        adminCredentials.put("admin", "admin123");


        userCredentials.put("alice", "pass123:1");
        userCredentials.put("User", "pass123:1");
        userCredentials.put("bob", "pass123:2");
        userCredentials.put("carol", "pass123:3");
    }


    public int authenticate(String username, String password, String role) {
        if (role.equals("admin")) {
            String storedPassword = adminCredentials.get(username);
            if (storedPassword != null && storedPassword.equals(password)) {
                currentRole = "admin";
                return 0;
            }
        } else if (role.equals("user")) {
            String credentials = userCredentials.get(username);
            if (credentials != null) {
                String[] parts = credentials.split(":");
                String storedPassword = parts[0];
                int userId = Integer.parseInt(parts[1]);

                if (storedPassword.equals(password)) {
                    currentRole = "user";
                    currentUserId = userId;
                    return userId;
                }
            }
        }

        return -1;
    }

    public void logout() {
        currentRole = "guest";
        currentUserId = -1;
    }

    public boolean addUser(String username, String password, int userId) {
        if (userCredentials.containsKey(username)) {
            return false;
        }

        userCredentials.put(username, password + ":" + userId);
        return true;
    }

    public String getCurrentRole() {
        return currentRole;
    }

    public int getCurrentUserId() {
        return currentUserId;
    }

    public boolean isAuthenticated() {
        return !currentRole.equals("guest");
    }

    public boolean isAdmin() {
        return currentRole.equals("admin");
    }

}
