/**
 * Represents a user account with username and password.
 */

public class User {
    private final String username;
    private final String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    /**
     * Checks if the given password matches this users password.
     */
    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

}
