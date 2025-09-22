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
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCasesConfig {

    @Bean
    public RegisterUserUseCase registerUserUseCase(UserRepository userRepository, 
                                                  PasswordEncoder passwordEncoder) {
        return new RegisterUserUseCase(userRepository, passwordEncoder);
    }

    @Bean
    public LoginUserUseCase loginUserUseCase(UserRepository userRepository,
                                           PasswordEncoder passwordEncoder,
                                           TokenGenerator tokenGenerator) {
        return new LoginUserUseCase(userRepository, passwordEncoder, tokenGenerator);
    }

    @Bean
    public CreateProductUseCase createProductUseCase(ProductRepository productRepository) {
        return new CreateProductUseCase(productRepository);
    }

    @Bean
    public SearchProductsUseCase searchProductsUseCase(ProductRepository productRepository) {
        return new SearchProductsUseCase(productRepository);
    }

    @Bean
    public CreateOrderUseCase createOrderUseCase(OrderRepository orderRepository,
                                               ProductRepository productRepository,
                                               UserRepository userRepository) {
        return new CreateOrderUseCase(orderRepository, productRepository, userRepository);
    }

    @Bean
    public GetOrderHistoryUseCase getOrderHistoryUseCase(OrderRepository orderRepository) {
        return new GetOrderHistoryUseCase(orderRepository);
    }
}