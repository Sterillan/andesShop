package co.com.sterillan.usecase.order;

import co.com.sterillan.model.order.Order;
import co.com.sterillan.model.port.OrderRepository;
import co.com.sterillan.model.valueobject.UserId;
import java.util.List;

public class GetOrderHistoryUseCase {
    
    private final OrderRepository orderRepository;
    
    public GetOrderHistoryUseCase(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    
    public List<Order> execute(String customerId) {
        UserId userId = UserId.fromString(customerId);
        return orderRepository.findByCustomerId(userId);
    }
}