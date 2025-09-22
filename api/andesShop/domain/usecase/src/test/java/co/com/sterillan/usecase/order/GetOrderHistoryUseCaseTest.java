package co.com.sterillan.usecase.order;

import co.com.sterillan.model.order.Order;
import co.com.sterillan.model.port.OrderRepository;
import co.com.sterillan.model.valueobject.UserId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetOrderHistoryUseCaseTest {

    @Mock
    private OrderRepository orderRepository;

    private GetOrderHistoryUseCase getOrderHistoryUseCase;

    @BeforeEach
    void setUp() {
        getOrderHistoryUseCase = new GetOrderHistoryUseCase(orderRepository);
    }

    @Test
    void shouldReturnOrderHistoryForValidCustomer() {
        // Given
        String customerIdStr = UUID.randomUUID().toString();
        UserId customerId = UserId.fromString(customerIdStr);

        List<Order> expectedOrders = Arrays.asList(
            mock(Order.class),
            mock(Order.class)
        );

        when(orderRepository.findByCustomerId(customerId)).thenReturn(expectedOrders);

        // When
        List<Order> result = getOrderHistoryUseCase.execute(customerIdStr);

        // Then
        assertEquals(expectedOrders, result);
        assertEquals(2, result.size());
        verify(orderRepository).findByCustomerId(customerId);
    }

    @Test
    void shouldReturnEmptyListWhenCustomerHasNoOrders() {
        // Given
        String customerIdStr = UUID.randomUUID().toString();
        UserId customerId = UserId.fromString(customerIdStr);

        List<Order> emptyOrders = Collections.emptyList();
        when(orderRepository.findByCustomerId(customerId)).thenReturn(emptyOrders);

        // When
        List<Order> result = getOrderHistoryUseCase.execute(customerIdStr);

        // Then
        assertTrue(result.isEmpty());
        verify(orderRepository).findByCustomerId(customerId);
    }

    @Test
    void shouldThrowExceptionForInvalidCustomerId() {
        // Given
        String invalidCustomerId = "invalid-uuid";

        // When & Then
        assertThrows(IllegalArgumentException.class,
            () -> getOrderHistoryUseCase.execute(invalidCustomerId));

        verifyNoInteractions(orderRepository);
    }
}