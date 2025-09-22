package co.com.sterillan.usecase.order;

import co.com.sterillan.model.constants.Constants;
import co.com.sterillan.model.order.Order;
import co.com.sterillan.model.order.OrderItem;
import co.com.sterillan.model.port.OrderRepository;
import co.com.sterillan.model.port.ProductRepository;
import co.com.sterillan.model.port.UserRepository;
import co.com.sterillan.model.product.Product;
import co.com.sterillan.model.user.User;
import co.com.sterillan.model.valueobject.UserId;
import java.util.List;
import java.util.stream.Collectors;

public class CreateOrderUseCase {
    
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    
    public CreateOrderUseCase(OrderRepository orderRepository,
                             ProductRepository productRepository,
                             UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }
    
    public Order execute(CreateOrderRequest request) {
        UserId customerId = UserId.fromString(request.getCustomerId());
        
        // Validate customer exists and can place orders
        validateCustomerCanPlaceOrders(customerId);
        
        // Create order items and validate stock availability
        List<OrderItem> orderItems = request.getItems().stream()
            .map(item -> createAndValidateOrderItem(item))
            .collect(Collectors.toList());
        
        // Reserve stock for all items atomically
        reserveStockForOrderItems(orderItems);
        
        // Create order (validation happens in constructor)
        Order order = new Order(customerId, orderItems, request.getShippingAddress());
        
        return orderRepository.save(order);
    }
    
    private void validateCustomerCanPlaceOrders(UserId customerId) {
        User customer = userRepository.findById(customerId)
            .orElseThrow(() -> new IllegalArgumentException(Constants.USER_NOT_FOUND));
        
        if (!customer.canPlaceOrders() || !customer.isActive()) {
            throw new IllegalStateException("User is not authorized to place orders");
        }
    }
    
    private OrderItem createAndValidateOrderItem(CreateOrderRequest.OrderItemRequest itemRequest) {
        Product product = productRepository.findById(itemRequest.getProductId())
            .orElseThrow(() -> new IllegalArgumentException(Constants.PRODUCT_NOT_FOUND));
        
        // Validate product availability
        if (!product.isActive()) {
            throw new IllegalStateException("Cannot order inactive product: " + product.getName());
        }
        
        if (!product.isAvailable(itemRequest.getQuantity())) {
            throw new IllegalStateException(
                String.format("%s for product: %s", Constants.INSUFFICIENT_STOCK, product.getName()));
        }
        
        return new OrderItem(
            product.getId(),
            product.getName(),
            product.getPrice(),
            itemRequest.getQuantity()
        );
    }
    
    private void reserveStockForOrderItems(List<OrderItem> orderItems) {
        // Reserve stock for all items
        for (OrderItem item : orderItems) {
            Product product = productRepository.findById(item.getProductId())
                .orElseThrow(() -> new IllegalArgumentException(Constants.PRODUCT_NOT_FOUND));
            
            // This method will throw exception if stock insufficient
            product.reduceStock(item.getQuantity());
            productRepository.save(product);
        }
    }
    
    public static class CreateOrderRequest {
        private String customerId;
        private String shippingAddress;
        private List<OrderItemRequest> items;
        
        public CreateOrderRequest(String customerId, String shippingAddress, List<OrderItemRequest> items) {
            this.customerId = customerId;
            this.shippingAddress = shippingAddress;
            this.items = items;
        }
        
        public String getCustomerId() { return customerId; }
        public String getShippingAddress() { return shippingAddress; }
        public List<OrderItemRequest> getItems() { return items; }
        
        public static class OrderItemRequest {
            private co.com.sterillan.model.product.ProductId productId;
            private int quantity;
            
            public OrderItemRequest(co.com.sterillan.model.product.ProductId productId, int quantity) {
                this.productId = productId;
                this.quantity = quantity;
            }
            
            public co.com.sterillan.model.product.ProductId getProductId() { return productId; }
            public int getQuantity() { return quantity; }
        }
    }
}