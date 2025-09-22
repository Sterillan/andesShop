package co.com.sterillan.config;

import co.com.sterillan.jpa.adapter.OrderRepositoryAdapter;
import co.com.sterillan.jpa.adapter.PasswordEncoderAdapter;
import co.com.sterillan.jpa.adapter.ProductRepositoryAdapter;
import co.com.sterillan.jpa.adapter.UserRepositoryAdapter;
import co.com.sterillan.jpa.adapter.JwtTokenGenerator;
import co.com.sterillan.model.port.OrderRepository;
import co.com.sterillan.model.port.PasswordEncoder;
import co.com.sterillan.model.port.ProductRepository;
import co.com.sterillan.model.port.TokenGenerator;
import co.com.sterillan.model.port.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AdapterConfig {

    @Bean
    public UserRepository userRepository(UserRepositoryAdapter adapter) {
        return adapter;
    }

    @Bean
    public ProductRepository productRepository(ProductRepositoryAdapter adapter) {
        return adapter;
    }

    @Bean
    public OrderRepository orderRepository(OrderRepositoryAdapter adapter) {
        return adapter;
    }

    @Bean
    public TokenGenerator tokenGenerator(JwtTokenGenerator adapter) {
        return adapter;
    }
}