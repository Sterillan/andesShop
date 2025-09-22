package co.com.sterillan.model.product;

import java.util.Objects;
import java.util.UUID;

public final class ProductId {
    private final UUID value;

    public ProductId(UUID value) {
        this.value = Objects.requireNonNull(value, "ProductId cannot be null");
    }

    public ProductId() {
        this.value = UUID.randomUUID();
    }

    public static ProductId fromString(String value) {
        return new ProductId(UUID.fromString(value));
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductId productId = (ProductId) o;
        return Objects.equals(value, productId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}