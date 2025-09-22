package co.com.sterillan.web.mapper;

import co.com.sterillan.model.order.Order;
import co.com.sterillan.model.order.OrderItem;
import co.com.sterillan.model.product.ProductId;
import co.com.sterillan.usecase.order.CreateOrderUseCase;
import co.com.sterillan.web.dto.request.CreateOrderRequest;
import co.com.sterillan.web.dto.response.OrderResponse;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class WebOrderMapper {
    
    public OrderResponse toResponse(Order order) {
        if (order == null) return null;
        
        OrderResponse response = new OrderResponse();
        response.setId(order.getId().toString());
        response.setCustomerId(order.getCustomerId().toString());
        response.setStatus(order.getStatus().name());
        response.setTotalAmount(order.getTotalAmount().getAmount());
        response.setCurrency(order.getTotalAmount().getCurrency());
        response.setShippingAddress(order.getShippingAddress());
        response.setCreatedAt(order.getCreatedAt());
        response.setUpdatedAt(order.getUpdatedAt());
        
        // Map order items
        List<OrderResponse.OrderItemResponse> itemResponses = order.getItems().stream()
            .map(this::toOrderItemResponse)
            .collect(Collectors.toList());
        response.setItems(itemResponses);
        
        return response;
    }
    
    private OrderResponse.OrderItemResponse toOrderItemResponse(OrderItem item) {
        OrderResponse.OrderItemResponse response = new OrderResponse.OrderItemResponse();
        response.setProductId(item.getProductId().toString());
        response.setProductName(item.getProductName());
        response.setUnitPrice(item.getUnitPrice().getAmount());
        response.setCurrency(item.getUnitPrice().getCurrency());
        response.setQuantity(item.getQuantity());
        response.setTotalPrice(item.getTotalPrice().getAmount());
        return response;
    }
    
    public CreateOrderUseCase.CreateOrderRequest toUseCaseRequest(CreateOrderRequest request) {
        if (request == null) return null;
        
        List<CreateOrderUseCase.CreateOrderRequest.OrderItemRequest> itemRequests = 
            request.getItems().stream()
                .map(item -> new CreateOrderUseCase.CreateOrderRequest.OrderItemRequest(
                    ProductId.fromString(item.getProductId()),
                    item.getQuantity()
                ))
                .collect(Collectors.toList());
        
        return new CreateOrderUseCase.CreateOrderRequest(
            request.getCustomerId(),
            request.getShippingAddress(),
            itemRequests
        );
    }
}