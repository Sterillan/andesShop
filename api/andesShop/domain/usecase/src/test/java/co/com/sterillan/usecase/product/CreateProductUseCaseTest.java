package co.com.sterillan.usecase.product;

import co.com.sterillan.model.enums.ProductCategory;
import co.com.sterillan.model.port.ProductRepository;
import co.com.sterillan.model.product.Product;
import co.com.sterillan.model.valueobject.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateProductUseCaseTest {

    @Mock
    private ProductRepository productRepository;

    private CreateProductUseCase createProductUseCase;

    @BeforeEach
    void setUp() {
        createProductUseCase = new CreateProductUseCase(productRepository);
    }

    @Test
    void shouldCreateProductSuccessfully() {
        // Given
        String name = "Gaming Laptop";
        String description = "High performance gaming laptop";
        double price = 1299.99;
        String currency = "USD";
        ProductCategory category = ProductCategory.ELECTRONICS;
        int stockQuantity = 10;

        Product savedProduct = new Product(name, description, new Money(price, currency), category, stockQuantity);
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        // When
        Product result = createProductUseCase.execute(name, description, price, currency, category, stockQuantity);

        // Then
        assertNotNull(result);
        assertEquals(name, result.getName());
        assertEquals(description, result.getDescription());
        assertEquals(category, result.getCategory());
        assertEquals(stockQuantity, result.getStockQuantity());

        // Verify the product was saved
        ArgumentCaptor<Product> productCaptor = ArgumentCaptor.forClass(Product.class);
        verify(productRepository).save(productCaptor.capture());

        Product capturedProduct = productCaptor.getValue();
        assertEquals(name, capturedProduct.getName());
        assertEquals(description, capturedProduct.getDescription());
        assertEquals(category, capturedProduct.getCategory());
        assertEquals(stockQuantity, capturedProduct.getStockQuantity());
    }

    @Test
    void shouldCreateProductWithDifferentCategories() {
        // Given
        String name = "Programming Book";
        String description = "Learn Java programming";
        double price = 49.99;
        String currency = "USD";
        ProductCategory category = ProductCategory.BOOKS;
        int stockQuantity = 25;

        Product savedProduct = new Product(name, description, new Money(price, currency), category, stockQuantity);
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        // When
        Product result = createProductUseCase.execute(name, description, price, currency, category, stockQuantity);

        // Then
        assertNotNull(result);
        assertEquals(category, result.getCategory());
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void shouldCreateProductWithZeroStock() {
        // Given
        String name = "Out of Stock Item";
        String description = "Currently unavailable";
        double price = 99.99;
        String currency = "USD";
        ProductCategory category = ProductCategory.ELECTRONICS;
        int stockQuantity = 0;

        Product savedProduct = new Product(name, description, new Money(price, currency), category, stockQuantity);
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        // When
        Product result = createProductUseCase.execute(name, description, price, currency, category, stockQuantity);

        // Then
        assertNotNull(result);
        assertEquals(0, result.getStockQuantity());
        verify(productRepository).save(any(Product.class));
    }
}