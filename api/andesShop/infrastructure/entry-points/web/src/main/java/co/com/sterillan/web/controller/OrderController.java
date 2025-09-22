package co.com.sterillan.web.controller;

import co.com.sterillan.model.order.Order;
import co.com.sterillan.usecase.order.CreateOrderUseCase;
import co.com.sterillan.usecase.order.GetOrderHistoryUseCase;
import co.com.sterillan.web.dto.request.CreateOrderRequest;
import co.com.sterillan.web.dto.response.ApiResponse;
import co.com.sterillan.web.dto.response.OrderResponse;
import co.com.sterillan.web.mapper.WebOrderMapper;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*", maxAge = 3600)
public class OrderController {
    
    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);
    
    private final CreateOrderUseCase createOrderUseCase;
    private final GetOrderHistoryUseCase getOrderHistoryUseCase;
    private final WebOrderMapper webOrderMapper;
    
    public OrderController(CreateOrderUseCase createOrderUseCase,
                          GetOrderHistoryUseCase getOrderHistoryUseCase,
                          WebOrderMapper webOrderMapper) {
        this.createOrderUseCase = createOrderUseCase;
        this.getOrderHistoryUseCase = getOrderHistoryUseCase;
        this.webOrderMapper = webOrderMapper;
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        try {
            logger.info("Creating new order for customer: {}", request.getCustomerId());
            
            CreateOrderUseCase.CreateOrderRequest useCaseRequest = webOrderMapper.toUseCaseRequest(request);
            Order order = createOrderUseCase.execute(useCaseRequest);
            
            OrderResponse orderResponse = webOrderMapper.toResponse(order);
            
            logger.info("Order created successfully with ID: {}", order.getId());
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order created successfully", orderResponse));
                
        } catch (IllegalArgumentException e) {
            logger.warn("Order creation failed: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(e.getMessage()));
        } catch (IllegalStateException e) {
            logger.warn("Order creation failed due to business rule: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            logger.error("Unexpected error during order creation: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("An unexpected error occurred"));
        }
    }
    
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getOrderHistory(@PathVariable String customerId) {
        try {
            logger.info("Fetching order history for customer: {}", customerId);
            
            List<Order> orders = getOrderHistoryUseCase.execute(customerId);
            List<OrderResponse> orderResponses = orders.stream()
                .map(webOrderMapper::toResponse)
                .collect(Collectors.toList());
            
            logger.info("Retrieved {} orders for customer: {}", orders.size(), customerId);
            return ResponseEntity.ok(ApiResponse.success(orderResponses));
            
        } catch (IllegalArgumentException e) {
            logger.warn("Invalid customer ID: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            logger.error("Error fetching order history for customer {}: {}", customerId, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("An unexpected error occurred"));
        }
    }
}