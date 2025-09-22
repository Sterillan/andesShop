package co.com.sterillan.usecase.order;

import co.com.sterillan.model.constants.Constants;
import co.com.sterillan.model.order.Order;
import co.com.sterillan.model.port.OrderRepository;
import co.com.sterillan.model.port.ProductRepository;
import co.com.sterillan.model.port.UserRepository;
import co.com.sterillan.model.product.Product;
import co.com.sterillan.model.product.ProductId;
import co.com.sterillan.model.user.User;
import co.com.sterillan.model.valueobject.UserId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateOrderUseCaseTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private User user;

    @Mock
    private Product product;

    @Mock
    private Order order;

    private CreateOrderUseCase createOrderUseCase;

    @BeforeEach
    void setUp() {
        createOrderUseCase = new CreateOrderUseCase(orderRepository, productRepository, userRepository);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        // Given
        String customerIdStr = UUID.randomUUID().toString();
        UserId customerId = UserId.fromString(customerIdStr);

        CreateOrderUseCase.CreateOrderRequest request = createValidOrderRequest(customerIdStr);

        when(userRepository.findById(customerId)).thenReturn(Optional.empty());

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> createOrderUseCase.execute(request)
        );

        assertEquals(Constants.USER_NOT_FOUND, exception.getMessage());
        verify(userRepository).findById(customerId);
        verifyNoInteractions(orderRepository);
    }

    @Test
    void shouldThrowExceptionWhenUserCannotPlaceOrders() {
        // Given
        String customerIdStr = UUID.randomUUID().toString();
        UserId customerId = UserId.fromString(customerIdStr);

        CreateOrderUseCase.CreateOrderRequest request = createValidOrderRequest(customerIdStr);

        when(userRepository.findById(customerId)).thenReturn(Optional.of(user));
        when(user.canPlaceOrders()).thenReturn(false);

        // When & Then
        IllegalStateException exception = assertThrows(
            IllegalStateException.class,
            () -> createOrderUseCase.execute(request)
        );

        assertEquals("User is not authorized to place orders", exception.getMessage());
        verify(userRepository).findById(customerId);
        verifyNoInteractions(orderRepository);
    }

    @Test
    void shouldThrowExceptionWhenUserIsNotActive() {
        // Given
        String customerIdStr = UUID.randomUUID().toString();
        UserId customerId = UserId.fromString(customerIdStr);

        CreateOrderUseCase.CreateOrderRequest request = createValidOrderRequest(customerIdStr);

        when(userRepository.findById(customerId)).thenReturn(Optional.of(user));
        when(user.canPlaceOrders()).thenReturn(true);
        when(user.isActive()).thenReturn(false);

        // When & Then
        IllegalStateException exception = assertThrows(
            IllegalStateException.class,
            () -> createOrderUseCase.execute(request)
        );

        assertEquals("User is not authorized to place orders", exception.getMessage());
        verify(userRepository).findById(customerId);
        verifyNoInteractions(orderRepository);
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        // Given
        String customerIdStr = UUID.randomUUID().toString();
        UserId customerId = UserId.fromString(customerIdStr);
        ProductId productId = new ProductId();

        CreateOrderUseCase.CreateOrderRequest request = createValidOrderRequest(customerIdStr);

        when(userRepository.findById(customerId)).thenReturn(Optional.of(user));
        when(user.canPlaceOrders()).thenReturn(true);
        when(user.isActive()).thenReturn(true);
        when(productRepository.findById(any(ProductId.class))).thenReturn(Optional.empty());

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> createOrderUseCase.execute(request)
        );

        assertEquals(Constants.PRODUCT_NOT_FOUND, exception.getMessage());
        verify(userRepository).findById(customerId);
        verifyNoInteractions(orderRepository);
    }

    private CreateOrderUseCase.CreateOrderRequest createValidOrderRequest(String customerId) {
        ProductId productId = new ProductId();
        CreateOrderUseCase.CreateOrderRequest.OrderItemRequest itemRequest =
            new CreateOrderUseCase.CreateOrderRequest.OrderItemRequest(productId, 2);

        return new CreateOrderUseCase.CreateOrderRequest(
            customerId,
            "123 Test Street, Test City",
            Arrays.asList(itemRequest)
        );
    }
}