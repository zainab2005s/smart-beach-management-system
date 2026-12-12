
package uc2login.data;

/**
 * Represents a registered user in the Smart Beach Management System.
 * Stores the user's email, password hash, and role.
 */
public class User {

    private final String email;
    private final String passwordHash;
    private final Role role;

    /**
     * Creates a user with authentication information.
     */
    public User(String email, String passwordHash, Role role) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    /** Returns the user's email address. */
    public String getEmail() {
        return email;
    }

    /** Returns the stored password hash. */
    public String getPasswordHash() {
        return passwordHash;
    }

    /** Returns the user's role in the system. */
    public Role getRole() {
        return role;
    }
}
