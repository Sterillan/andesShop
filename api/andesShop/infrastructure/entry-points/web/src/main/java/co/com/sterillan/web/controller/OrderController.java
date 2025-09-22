package co.com.sterillan.web.controller;

import co.com.sterillan.model.order.Order;
import co.com.sterillan.usecase.order.CreateOrderUseCase;
import co.com.sterillan.usecase.order.GetOrderHistoryUseCase;
import co.com.sterillan.web.dto.request.CreateOrderRequest;
import co.com.sterillan.web.dto.response.ApiResponse;
import co.com.sterillan.web.dto.response.OrderResponse;
import co.com.sterillan.web.mapper.WebOrderMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Orders", description = "Endpoints para gestión de órdenes")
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
    @Operation(
        summary = "Crear orden",
        description = "Crea una nueva orden de compra. Requiere autenticación de usuario.",
        security = @SecurityRequirement(name = "Bearer Authentication")
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "201",
            description = "Orden creada exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ApiResponse.class),
                examples = @ExampleObject(
                    value = "{\n" +
                           "  \"success\": true,\n" +
                           "  \"message\": \"Order created successfully\",\n" +
                           "  \"data\": {\n" +
                           "    \"id\": \"123e4567-e89b-12d3-a456-426614174000\",\n" +
                           "    \"customerId\": \"456e7890-e89b-12d3-a456-426614174000\",\n" +
                           "    \"shippingAddress\": \"123 Main St, City, Country\",\n" +
                           "    \"totalAmount\": 2999.98,\n" +
                           "    \"status\": \"PENDING\",\n" +
                           "    \"items\": [\n" +
                           "      {\n" +
                           "        \"productId\": \"789e0123-e89b-12d3-a456-426614174000\",\n" +
                           "        \"productName\": \"MacBook Pro 14\",\n" +
                           "        \"quantity\": 1,\n" +
                           "        \"unitPrice\": 1999.99\n" +
                           "      }\n" +
                           "    ]\n" +
                           "  }\n" +
                           "}"
                )
            )
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos",
            content = @Content(mediaType = "application/json")
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "401",
            description = "No autorizado - Token requerido",
            content = @Content(mediaType = "application/json")
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "409",
            description = "Conflicto - Stock insuficiente o usuario no autorizado",
            content = @Content(mediaType = "application/json")
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content(mediaType = "application/json")
        )
    })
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
    @Operation(
        summary = "Obtener historial de órdenes",
        description = "Obtiene el historial de órdenes de un cliente específico. Requiere autenticación.",
        security = @SecurityRequirement(name = "Bearer Authentication")
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "200",
            description = "Historial de órdenes obtenido exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ApiResponse.class),
                examples = @ExampleObject(
                    value = "{\n" +
                           "  \"success\": true,\n" +
                           "  \"message\": null,\n" +
                           "  \"data\": [\n" +
                           "    {\n" +
                           "      \"id\": \"123e4567-e89b-12d3-a456-426614174000\",\n" +
                           "      \"customerId\": \"456e7890-e89b-12d3-a456-426614174000\",\n" +
                           "      \"shippingAddress\": \"123 Main St, City, Country\",\n" +
                           "      \"totalAmount\": 2999.98,\n" +
                           "      \"status\": \"DELIVERED\",\n" +
                           "      \"createdAt\": \"2024-03-15T10:30:00Z\",\n" +
                           "      \"items\": [\n" +
                           "        {\n" +
                           "          \"productId\": \"789e0123-e89b-12d3-a456-426614174000\",\n" +
                           "          \"productName\": \"MacBook Pro 14\",\n" +
                           "          \"quantity\": 1,\n" +
                           "          \"unitPrice\": 1999.99\n" +
                           "        }\n" +
                           "      ]\n" +
                           "    }\n" +
                           "  ]\n" +
                           "}"
                )
            )
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "400",
            description = "ID de cliente inválido",
            content = @Content(mediaType = "application/json")
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "401",
            description = "No autorizado - Token requerido",
            content = @Content(mediaType = "application/json")
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content(mediaType = "application/json")
        )
    })
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getOrderHistory(
            @Parameter(description = "ID del cliente", example = "456e7890-e89b-12d3-a456-426614174000")
            @PathVariable String customerId) {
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