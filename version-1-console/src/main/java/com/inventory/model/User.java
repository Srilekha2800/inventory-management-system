
package com.inventory.model;

public class User {

    private int userId;
    private String username;
    private String passwordHash;
    private Role role;
    private boolean active;

    // Constructor
    public User(int userId, String username, String passwordHash,
                Role role, boolean active) {

        validateUserId(userId);
        validateUsername(username);
        validatePasswordHash(passwordHash);
        validateRole(role);

        this.userId = userId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.active = active;
    }

    // User ID
    public int getUserId() {
        return userId;
    }

    // Username
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        validateUsername(username);
        this.username = username;
    }

    // Password Hash
    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        validatePasswordHash(passwordHash);
        this.passwordHash = passwordHash;
    }

    // User Role
    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        validateRole(role);
        this.role = role;
    }

    // Account Status
    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Validation Methods

    private void validateUserId(int userId) {
        if (userId <= 0) {
            throw new IllegalArgumentException(
                "User ID must be greater than zero."
            );
        }
    }

    private void validateUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException(
                "Username cannot be empty."
            );
        }
    }

    private void validatePasswordHash(String passwordHash) {
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException(
                "Password hash cannot be empty."
            );
        }
    }

    private void validateRole(Role role) {
        if (role == null) {
            throw new IllegalArgumentException(
                "User role cannot be null."
            );
        }
    }

    // Display User Details
    @Override
    public String toString() {
        return "User ID: " + userId +
               "\nUsername: " + username +
               "\nRole: " + role +
               "\nActive: " + active;
    }
}
