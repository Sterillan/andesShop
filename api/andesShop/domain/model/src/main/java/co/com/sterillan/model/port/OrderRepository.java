package co.com.sterillan.model.port;

import co.com.sterillan.model.enums.OrderStatus;
import co.com.sterillan.model.order.Order;
import co.com.sterillan.model.order.OrderId;
import co.com.sterillan.model.valueobject.UserId;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(OrderId id);
    List<Order> findByCustomerId(UserId customerId);
    List<Order> findByCustomerIdAndStatus(UserId customerId, OrderStatus status);
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    void deleteById(OrderId id);
    boolean existsById(OrderId id);
}