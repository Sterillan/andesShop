package co.com.sterillan.model.product;

import co.com.sterillan.model.constants.Constants;
import co.com.sterillan.model.enums.ProductCategory;
import co.com.sterillan.model.valueobject.Money;
import java.time.LocalDateTime;
import java.util.Objects;

public final class Product {
    private final ProductId id;
    private String name;
    private String description;
    private Money price;
    private ProductCategory category;
    private int stockQuantity;
    private boolean active;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Product(ProductId id, String name, String description, Money price, 
                  ProductCategory category, int stockQuantity) {
        this.id = Objects.requireNonNull(id, "Product ID cannot be null");
        this.name = validateName(name);
        this.description = validateDescription(description);
        this.price = validatePrice(price);
        this.category = Objects.requireNonNull(category, "Category cannot be null");
        this.stockQuantity = validateStockQuantity(stockQuantity);
        this.active = true;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Product(String name, String description, Money price, ProductCategory category, int stockQuantity) {
        this(new ProductId(), name, description, price, category, stockQuantity);
    }

    private String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(Constants.PRODUCT_NAME_REQUIRED);
        }
        if (name.length() > Constants.MAX_PRODUCT_NAME_LENGTH) {
            throw new IllegalArgumentException("Product name exceeds maximum length");
        }
        return name.trim();
    }

    private String validateDescription(String description) {
        if (description != null && description.length() > Constants.MAX_DESCRIPTION_LENGTH) {
            throw new IllegalArgumentException("Description exceeds maximum length");
        }
        return description != null ? description.trim() : "";
    }

    private Money validatePrice(Money price) {
        if (price == null || price.getAmount().doubleValue() <= 0) {
            throw new IllegalArgumentException(Constants.PRODUCT_PRICE_INVALID);
        }
        return price;
    }

    private int validateStockQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative");
        }
        return quantity;
    }

    public boolean isAvailable(int requestedQuantity) {
        return active && stockQuantity >= requestedQuantity;
    }

    public void reduceStock(int quantity) {
        if (!isAvailable(quantity)) {
            throw new IllegalStateException(Constants.INSUFFICIENT_STOCK);
        }
        this.stockQuantity -= quantity;
        this.updatedAt = LocalDateTime.now();
    }

    public void increaseStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        this.stockQuantity += quantity;
        this.updatedAt = LocalDateTime.now();
    }

    public void updatePrice(Money newPrice) {
        this.price = validatePrice(newPrice);
        this.updatedAt = LocalDateTime.now();
    }

    public void updateDetails(String name, String description, ProductCategory category) {
        this.name = validateName(name);
        this.description = validateDescription(description);
        this.category = Objects.requireNonNull(category, "Category cannot be null");
        this.updatedAt = LocalDateTime.now();
    }

    public void activate() {
        this.active = true;
        this.updatedAt = LocalDateTime.now();
    }

    public void deactivate() {
        this.active = false;
        this.updatedAt = LocalDateTime.now();
    }

    // Getters
    public ProductId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Money getPrice() {
        return price;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public boolean isActive() {
        return active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Product{id=%s, name='%s', price=%s}", id, name, price);
    }
}