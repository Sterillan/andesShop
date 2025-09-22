package co.com.sterillan.model.user;

import co.com.sterillan.model.enums.UserRole;
import co.com.sterillan.model.valueobject.Email;
import co.com.sterillan.model.valueobject.UserId;

public final class Customer extends User {
    private String shippingAddress;
    private String phoneNumber;

    public Customer(UserId id, String username, Email email, String hashedPassword, 
                   String shippingAddress, String phoneNumber) {
        super(id, username, email, hashedPassword, UserRole.CUSTOMER);
        this.shippingAddress = shippingAddress;
        this.phoneNumber = phoneNumber;
    }

    public Customer(String username, Email email, String hashedPassword) {
        this(new UserId(), username, email, hashedPassword, null, null);
    }

    @Override
    public boolean canManageProducts() {
        return false;
    }

    @Override
    public boolean canManageUsers() {
        return false;
    }

    @Override
    public boolean canPlaceOrders() {
        return true;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void updateShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
        this.updatedAt = java.time.LocalDateTime.now();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void updatePhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        this.updatedAt = java.time.LocalDateTime.now();
    }
}