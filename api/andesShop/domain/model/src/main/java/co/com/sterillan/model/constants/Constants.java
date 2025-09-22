package co.com.sterillan.model.constants;

public final class Constants {
    
    private Constants() {
        throw new UnsupportedOperationException("Utility class");
    }
    
    // Validation Messages
    public static final String INVALID_EMAIL_FORMAT = "Invalid email format";
    public static final String PASSWORD_TOO_SHORT = "Password must be at least 8 characters";
    public static final String USERNAME_REQUIRED = "Username is required";
    public static final String PRODUCT_NAME_REQUIRED = "Product name is required";
    public static final String PRODUCT_PRICE_INVALID = "Product price must be greater than zero";
    public static final String ORDER_ITEMS_REQUIRED = "Order must contain at least one item";
    public static final String INSUFFICIENT_STOCK = "Insufficient stock for product";
    
    // Error Messages
    public static final String USER_NOT_FOUND = "User not found";
    public static final String PRODUCT_NOT_FOUND = "Product not found";
    public static final String ORDER_NOT_FOUND = "Order not found";
    public static final String EMAIL_ALREADY_EXISTS = "Email already exists";
    public static final String INVALID_CREDENTIALS = "Invalid credentials";
    public static final String UNAUTHORIZED_ACCESS = "Unauthorized access";
    
    // Business Rules
    public static final int MIN_PASSWORD_LENGTH = 8;
    public static final int MAX_USERNAME_LENGTH = 50;
    public static final int MAX_PRODUCT_NAME_LENGTH = 100;
    public static final int MAX_DESCRIPTION_LENGTH = 500;
    
    // Default Values
    public static final String DEFAULT_USER_ROLE = "CUSTOMER";
    public static final String DEFAULT_ORDER_STATUS = "PENDING";
    public static final int DEFAULT_PAGE_SIZE = 20;
    public static final int MAX_PAGE_SIZE = 100;
}