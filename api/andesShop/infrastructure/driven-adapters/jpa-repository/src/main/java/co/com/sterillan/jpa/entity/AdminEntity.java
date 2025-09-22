package co.com.sterillan.jpa.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@DiscriminatorValue("ADMIN")
public class AdminEntity extends UserEntity {
    
    @ElementCollection
    @CollectionTable(name = "admin_permissions", joinColumns = @JoinColumn(name = "admin_id"))
    @Column(name = "permission")
    private Set<String> permissions = new HashSet<>();
    
    // Constructors
    public AdminEntity() {
        super();
    }
    
    public AdminEntity(String username, String email, String passwordHash) {
        super(username, email, passwordHash, UserRole.ADMIN);
        this.permissions = getDefaultPermissions();
    }
    
    public AdminEntity(String username, String email, String passwordHash, Set<String> permissions) {
        super(username, email, passwordHash, UserRole.ADMIN);
        this.permissions = permissions != null ? new HashSet<>(permissions) : getDefaultPermissions();
    }
    
    private Set<String> getDefaultPermissions() {
        return Set.of("MANAGE_PRODUCTS", "MANAGE_USERS", "VIEW_ORDERS", "MANAGE_ORDERS");
    }
    
    // Getters and Setters
    public Set<String> getPermissions() { return new HashSet<>(permissions); }
    public void setPermissions(Set<String> permissions) { this.permissions = permissions; }
}