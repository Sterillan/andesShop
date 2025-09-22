package co.com.sterillan.config;

import co.com.sterillan.model.port.OrderRepository;
import co.com.sterillan.model.port.PasswordEncoder;
import co.com.sterillan.model.port.ProductRepository;
import co.com.sterillan.model.port.TokenGenerator;
import co.com.sterillan.model.port.UserRepository;
import co.com.sterillan.usecase.order.CreateOrderUseCase;
import co.com.sterillan.usecase.order.GetOrderHistoryUseCase;
import co.com.sterillan.usecase.product.CreateProductUseCase;
import co.com.sterillan.usecase.product.SearchProductsUseCase;
import co.com.sterillan.usecase.user.LoginUserUseCase;
import co.com.sterillan.usecase.user.RegisterUserUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UseCasesConfigTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private TokenGenerator tokenGenerator;

    private UseCasesConfig useCasesConfig;

    @Test
    void shouldCreateRegisterUserUseCase() {
        // Given
        useCasesConfig = new UseCasesConfig();

        // When
        RegisterUserUseCase result = useCasesConfig.registerUserUseCase(userRepository, passwordEncoder);

        // Then
        assertNotNull(result);
    }

    @Test
    void shouldCreateLoginUserUseCase() {
        // Given
        useCasesConfig = new UseCasesConfig();

        // When
        LoginUserUseCase result = useCasesConfig.loginUserUseCase(userRepository, passwordEncoder, tokenGenerator);

        // Then
        assertNotNull(result);
    }

    @Test
    void shouldCreateCreateProductUseCase() {
        // Given
        useCasesConfig = new UseCasesConfig();

        // When
        CreateProductUseCase result = useCasesConfig.createProductUseCase(productRepository);

        // Then
        assertNotNull(result);
    }

    @Test
    void shouldCreateSearchProductsUseCase() {
        // Given
        useCasesConfig = new UseCasesConfig();

        // When
        SearchProductsUseCase result = useCasesConfig.searchProductsUseCase(productRepository);

        // Then
        assertNotNull(result);
    }

    @Test
    void shouldCreateCreateOrderUseCase() {
        // Given
        useCasesConfig = new UseCasesConfig();

        // When
        CreateOrderUseCase result = useCasesConfig.createOrderUseCase(orderRepository, productRepository, userRepository);

        // Then
        assertNotNull(result);
    }

    @Test
    void shouldCreateGetOrderHistoryUseCase() {
        // Given
        useCasesConfig = new UseCasesConfig();

        // When
        GetOrderHistoryUseCase result = useCasesConfig.getOrderHistoryUseCase(orderRepository);

        // Then
        assertNotNull(result);
    }
}