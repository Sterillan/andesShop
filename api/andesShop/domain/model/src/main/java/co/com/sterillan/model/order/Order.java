package co.com.sterillan.model.order;

import co.com.sterillan.model.constants.Constants;
import co.com.sterillan.model.enums.OrderStatus;
import co.com.sterillan.model.valueobject.Money;
import co.com.sterillan.model.valueobject.UserId;
import java.time.LocalDateTime;
import java.util.*;

public final class Order {
    private final OrderId id;
    private final UserId customerId;
    private final List<OrderItem> items;
    private OrderStatus status;
    private final Money totalAmount;
    private String shippingAddress;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Order(OrderId id, UserId customerId, List<OrderItem> items, String shippingAddress) {
        this.id = Objects.requireNonNull(id, "Order ID cannot be null");
        this.customerId = Objects.requireNonNull(customerId, "Customer ID cannot be null");
        this.items = validateAndCopyItems(items);
        this.status = OrderStatus.PENDING;
        this.totalAmount = calculateTotalAmount();
        this.shippingAddress = shippingAddress;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Order(UserId customerId, List<OrderItem> items, String shippingAddress) {
        this(new OrderId(), customerId, items, shippingAddress);
    }

    private List<OrderItem> validateAndCopyItems(List<OrderItem> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException(Constants.ORDER_ITEMS_REQUIRED);
        }
        return new ArrayList<>(items);
    }

    private Money calculateTotalAmount() {
        if (items.isEmpty()) {
            return new Money(0.0, "USD");
        }
        
        Money total = items.get(0).getTotalPrice();
        for (int i = 1; i < items.size(); i++) {
            total = total.add(items.get(i).getTotalPrice());
        }
        return total;
    }

    public void confirm() {
        validateStatusTransition(OrderStatus.CONFIRMED);
        this.status = OrderStatus.CONFIRMED;
        this.updatedAt = LocalDateTime.now();
    }

    public void process() {
        validateStatusTransition(OrderStatus.PROCESSING);
        this.status = OrderStatus.PROCESSING;
        this.updatedAt = LocalDateTime.now();
    }

    public void ship() {
        validateStatusTransition(OrderStatus.SHIPPED);
        this.status = OrderStatus.SHIPPED;
        this.updatedAt = LocalDateTime.now();
    }

    public void deliver() {
        validateStatusTransition(OrderStatus.DELIVERED);
        this.status = OrderStatus.DELIVERED;
        this.updatedAt = LocalDateTime.now();
    }

    public void cancel() {
        if (!canBeCancelled()) {
            throw new IllegalStateException("Delivered orders cannot be cancelled");
        }
        this.status = OrderStatus.CANCELLED;
        this.updatedAt = LocalDateTime.now();
    }

    private void validateStatusTransition(OrderStatus nextStatus) {
        switch (nextStatus) {
            case CONFIRMED:
                if (status != OrderStatus.PENDING) {
                    throw new IllegalStateException("Only pending orders can be confirmed");
                }
                break;
            case PROCESSING:
                if (status != OrderStatus.CONFIRMED) {
                    throw new IllegalStateException("Only confirmed orders can be processed");
                }
                break;
            case SHIPPED:
                if (status != OrderStatus.PROCESSING) {
                    throw new IllegalStateException("Only processing orders can be shipped");
                }
                break;
            case DELIVERED:
                if (status != OrderStatus.SHIPPED) {
                    throw new IllegalStateException("Only shipped orders can be delivered");
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid order status transition");
        }
    }

    public void updateShippingAddress(String newAddress) {
        if (status != OrderStatus.PENDING && status != OrderStatus.CONFIRMED) {
            throw new IllegalStateException("Cannot update shipping address for orders in processing");
        }
        this.shippingAddress = newAddress;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean canBeCancelled() {
        return status != OrderStatus.DELIVERED && status != OrderStatus.CANCELLED;
    }

    public boolean isCompleted() {
        return status == OrderStatus.DELIVERED;
    }

    public int getTotalItems() {
        return items.stream().mapToInt(OrderItem::getQuantity).sum();
    }

    // Getters
    public OrderId getId() {
        return id;
    }

    public UserId getCustomerId() {
        return customerId;
    }

    public List<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Money getTotalAmount() {
        return totalAmount;
    }

    public String getShippingAddress() {
        return shippingAddress;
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
        Order order = (Order) o;
        return Objects.equals(id, order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Order{id=%s, customerId=%s, status=%s, total=%s}", 
                           id, customerId, status, totalAmount);
    }
}