package co.com.sterillan.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("CUSTOMER")
public class CustomerEntity extends UserEntity {
    
    @Column(name = "shipping_address")
    private String shippingAddress;
    
    @Column(name = "phone_number")
    private String phoneNumber;
    
    // Constructors
    public CustomerEntity() {
        super();
    }
    
    public CustomerEntity(String username, String email, String passwordHash) {
        super(username, email, passwordHash, UserRole.CUSTOMER);
    }
    
    public CustomerEntity(String username, String email, String passwordHash, 
                         String shippingAddress, String phoneNumber) {
        super(username, email, passwordHash, UserRole.CUSTOMER);
        this.shippingAddress = shippingAddress;
        this.phoneNumber = phoneNumber;
    }
    
    // Getters and Setters
    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}