package co.com.sterillan.model.user;

import co.com.sterillan.model.enums.UserRole;
import co.com.sterillan.model.valueobject.Email;
import co.com.sterillan.model.valueobject.UserId;
import java.util.Set;
import java.util.HashSet;

public final class Admin extends User {
    private final Set<String> permissions;

    public Admin(UserId id, String username, Email email, String hashedPassword, Set<String> permissions) {
        super(id, username, email, hashedPassword, UserRole.ADMIN);
        this.permissions = permissions != null ? new HashSet<>(permissions) : new HashSet<>();
    }

    public Admin(String username, Email email, String hashedPassword) {
        this(new UserId(), username, email, hashedPassword, getDefaultAdminPermissions());
    }

    private static Set<String> getDefaultAdminPermissions() {
        return Set.of("MANAGE_PRODUCTS", "MANAGE_USERS", "VIEW_ORDERS", "MANAGE_ORDERS");
    }

    @Override
    public boolean canManageProducts() {
        return true;
    }

    @Override
    public boolean canManageUsers() {
        return true;
    }

    @Override
    public boolean canPlaceOrders() {
        return true;
    }

    public Set<String> getPermissions() {
        return new HashSet<>(permissions);
    }

    public boolean hasPermission(String permission) {
        return permissions.contains(permission);
    }

    public void addPermission(String permission) {
        this.permissions.add(permission);
        this.updatedAt = java.time.LocalDateTime.now();
    }

    public void removePermission(String permission) {
        this.permissions.remove(permission);
        this.updatedAt = java.time.LocalDateTime.now();
    }
}