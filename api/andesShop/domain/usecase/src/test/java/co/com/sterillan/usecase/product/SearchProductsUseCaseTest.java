package co.com.sterillan.usecase.product;

import co.com.sterillan.model.enums.ProductCategory;
import co.com.sterillan.model.port.ProductRepository;
import co.com.sterillan.model.product.Product;
import co.com.sterillan.model.valueobject.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.eq;

@ExtendWith(MockitoExtension.class)
class SearchProductsUseCaseTest {

    @Mock
    private ProductRepository productRepository;

    private SearchProductsUseCase searchProductsUseCase;

    @BeforeEach
    void setUp() {
        searchProductsUseCase = new SearchProductsUseCase(productRepository);
    }

    @Test
    void shouldReturnAllProductsWhenNameIsNull() {
        // Given
        List<Product> expectedProducts = Arrays.asList(
            createProduct("Laptop", ProductCategory.ELECTRONICS),
            createProduct("Phone", ProductCategory.ELECTRONICS)
        );

        when(productRepository.findAll()).thenReturn(expectedProducts);

        // When
        List<Product> result = searchProductsUseCase.executeByName(null);

        // Then
        assertEquals(expectedProducts, result);
        verify(productRepository).findAll();
        verify(productRepository, never()).findByNameContaining(any());
    }

    @Test
    void shouldSearchProductsByName() {
        // Given
        String searchName = "Laptop";
        List<Product> expectedProducts = Collections.singletonList(
            createProduct("Gaming Laptop", ProductCategory.ELECTRONICS)
        );

        when(productRepository.findByNameContaining(searchName)).thenReturn(expectedProducts);

        // When
        List<Product> result = searchProductsUseCase.executeByName(searchName);

        // Then
        assertEquals(expectedProducts, result);
        verify(productRepository).findByNameContaining(searchName);
    }

    @Test
    void shouldSearchProductsByCategory() {
        // Given
        ProductCategory category = ProductCategory.ELECTRONICS;
        List<Product> expectedProducts = Arrays.asList(
            createProduct("Laptop", ProductCategory.ELECTRONICS),
            createProduct("Phone", ProductCategory.ELECTRONICS)
        );

        when(productRepository.findByCategory(category)).thenReturn(expectedProducts);

        // When
        List<Product> result = searchProductsUseCase.executeByCategory(category);

        // Then
        assertEquals(expectedProducts, result);
        verify(productRepository).findByCategory(category);
    }

    @Test
    void shouldReturnAllProducts() {
        // Given
        List<Product> expectedProducts = Arrays.asList(
            createProduct("Laptop", ProductCategory.ELECTRONICS),
            createProduct("T-shirt", ProductCategory.CLOTHING),
            createProduct("Book", ProductCategory.BOOKS)
        );

        when(productRepository.findAll()).thenReturn(expectedProducts);

        // When
        List<Product> result = searchProductsUseCase.executeAll();

        // Then
        assertEquals(expectedProducts, result);
        verify(productRepository).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoProductsMatchName() {
        // Given
        String searchName = "NonExistentProduct";
        List<Product> emptyList = Collections.emptyList();

        when(productRepository.findByNameContaining(searchName)).thenReturn(emptyList);

        // When
        List<Product> result = searchProductsUseCase.executeByName(searchName);

        // Then
        assertTrue(result.isEmpty());
        verify(productRepository).findByNameContaining(searchName);
    }

    @Test
    void shouldReturnEmptyListWhenNoCategoryMatches() {
        // Given
        ProductCategory category = ProductCategory.BOOKS;
        List<Product> emptyList = Collections.emptyList();

        when(productRepository.findByCategory(category)).thenReturn(emptyList);

        // When
        List<Product> result = searchProductsUseCase.executeByCategory(category);

        // Then
        assertTrue(result.isEmpty());
        verify(productRepository).findByCategory(category);
    }

    @Test
    void shouldReturnEmptyListWhenNoProducts() {
        // Given
        List<Product> emptyList = Collections.emptyList();

        when(productRepository.findAll()).thenReturn(emptyList);

        // When
        List<Product> result = searchProductsUseCase.executeAll();

        // Then
        assertTrue(result.isEmpty());
        verify(productRepository).findAll();
    }

    @Test
    void shouldHandleEmptyStringNameSearch() {
        // Given
        String emptyName = "";
        List<Product> expectedProducts = Arrays.asList(
            createProduct("Laptop", ProductCategory.ELECTRONICS),
            createProduct("Phone", ProductCategory.ELECTRONICS)
        );

        when(productRepository.findAll()).thenReturn(expectedProducts);

        // When
        List<Product> result = searchProductsUseCase.executeByName(emptyName);

        // Then
        assertEquals(expectedProducts, result);
        verify(productRepository).findAll();
        verify(productRepository, never()).findByNameContaining(any());
    }

    @Test
    void shouldHandleWhitespaceNameSearch() {
        // Given
        String whitespaceName = "   ";
        List<Product> expectedProducts = Arrays.asList(
            createProduct("Laptop", ProductCategory.ELECTRONICS),
            createProduct("Phone", ProductCategory.ELECTRONICS)
        );

        when(productRepository.findAll()).thenReturn(expectedProducts);

        // When
        List<Product> result = searchProductsUseCase.executeByName(whitespaceName);

        // Then
        assertEquals(expectedProducts, result);
        verify(productRepository).findAll();
        verify(productRepository, never()).findByNameContaining(any());
    }

    @Test
    void shouldSearchProductsByPriceRange() {
        // Given
        double minPrice = 100.0;
        double maxPrice = 500.0;
        String currency = "USD";

        List<Product> expectedProducts = Arrays.asList(
            createProduct("Budget Laptop", ProductCategory.ELECTRONICS),
            createProduct("Mid-range Phone", ProductCategory.ELECTRONICS)
        );

        when(productRepository.findByPriceBetween(any(), any())).thenReturn(expectedProducts);

        // When
        List<Product> result = searchProductsUseCase.executeByPriceRange(minPrice, maxPrice, currency);

        // Then
        assertEquals(expectedProducts, result);
        verify(productRepository).findByPriceBetween(any(), any());
    }

    @Test
    void shouldSearchProductsByCategoryAndPriceRange() {
        // Given
        ProductCategory category = ProductCategory.ELECTRONICS;
        double minPrice = 200.0;
        double maxPrice = 800.0;
        String currency = "USD";

        List<Product> expectedProducts = Arrays.asList(
            createProduct("Gaming Laptop", ProductCategory.ELECTRONICS),
            createProduct("Smartphone", ProductCategory.ELECTRONICS)
        );

        when(productRepository.findByCategoryAndPriceBetween(eq(category), any(), any())).thenReturn(expectedProducts);

        // When
        List<Product> result = searchProductsUseCase.executeByCategoryAndPriceRange(category, minPrice, maxPrice, currency);

        // Then
        assertEquals(expectedProducts, result);
        verify(productRepository).findByCategoryAndPriceBetween(eq(category), any(), any());
    }

    private Product createProduct(String name, ProductCategory category) {
        return new Product(
            name,
            "Description for " + name,
            new Money(299.99, "USD"),
            category,
            10
        );
    }
}