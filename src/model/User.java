package model;

/**
 * Represents a user in the examination system.
 * Encapsulates user credentials and authentication logic.
 */
public class User {
    private String username;
    private String password;
    private String fullName;

    public User(String username, String password, String fullName) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }

    /**
     * Validates the provided credentials against this user's credentials.
     * @param username The username to validate
     * @param password The password to validate
     * @return true if credentials match, false otherwise
     */
    public boolean authenticate(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }
}
