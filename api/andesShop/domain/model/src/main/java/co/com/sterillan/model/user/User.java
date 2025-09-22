package co.com.sterillan.model.user;

import co.com.sterillan.model.constants.Constants;
import co.com.sterillan.model.enums.UserRole;
import co.com.sterillan.model.valueobject.Email;
import co.com.sterillan.model.valueobject.UserId;
import java.time.LocalDateTime;
import java.util.Objects;

public abstract class User {
    protected final UserId id;
    protected final String username;
    protected final Email email;
    protected final String hashedPassword;
    protected final UserRole role;
    protected final LocalDateTime createdAt;
    protected LocalDateTime updatedAt;
    protected boolean active;

    protected User(UserId id, String username, Email email, String hashedPassword, UserRole role) {
        this.id = Objects.requireNonNull(id, "User ID cannot be null");
        this.username = validateUsername(username);
        this.email = Objects.requireNonNull(email, "Email cannot be null");
        this.hashedPassword = validatePassword(hashedPassword);
        this.role = Objects.requireNonNull(role, "Role cannot be null");
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.active = true;
    }

    private String validateUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException(Constants.USERNAME_REQUIRED);
        }
        if (username.length() > Constants.MAX_USERNAME_LENGTH) {
            throw new IllegalArgumentException("Username exceeds maximum length");
        }
        return username.trim();
    }

    private String validatePassword(String password) {
        if (password == null || password.length() < Constants.MIN_PASSWORD_LENGTH) {
            throw new IllegalArgumentException(Constants.PASSWORD_TOO_SHORT);
        }
        return password;
    }

    public UserId getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public Email getEmail() {
        return email;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public UserRole getRole() {
        return role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        this.active = false;
        this.updatedAt = LocalDateTime.now();
    }

    public void activate() {
        this.active = true;
        this.updatedAt = LocalDateTime.now();
    }

    // Template method pattern for role-specific behavior
    public abstract boolean canManageProducts();
    public abstract boolean canManageUsers();
    public abstract boolean canPlaceOrders();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}