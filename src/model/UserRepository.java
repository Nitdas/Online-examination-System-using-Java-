package model;

import java.util.HashMap;
import java.util.Map;

/**
 * Repository for managing users and authentication.
 * Uses a HashMap to store and retrieve users efficiently.
 */
public class UserRepository {
    private Map<String, User> users;

    public UserRepository() {
        this.users = new HashMap<>();
        initializeDefaultUsers();
    }

    /**
     * Initialize with some default users for demonstration.
     */
    private void initializeDefaultUsers() {
        addUser(new User("admin", "admin123", "Administrator"));
        addUser(new User("student1", "pass123", "Pranav Kadukar"));
        addUser(new User("student2", "pass456", "Guru Kadukar"));
    }

    public void addUser(User user) {
        users.put(user.getUsername(), user);
    }

    /**
     * Authenticates a user with the given credentials.
     * @param username The username
     * @param password The password
     * @return The authenticated User object, or null if authentication fails
     */
    public User authenticate(String username, String password) {
        User user = users.get(username);
        if (user != null && user.authenticate(username, password)) {
            return user;
        }
        return null;
    }
}
