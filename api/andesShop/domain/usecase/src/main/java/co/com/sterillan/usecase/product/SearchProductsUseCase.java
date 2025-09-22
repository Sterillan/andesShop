package co.com.sterillan.usecase.product;

import co.com.sterillan.model.enums.ProductCategory;
import co.com.sterillan.model.port.ProductRepository;
import co.com.sterillan.model.product.Product;
import co.com.sterillan.model.valueobject.Money;
import java.util.List;

public class SearchProductsUseCase {
    
    private final ProductRepository productRepository;
    
    public SearchProductsUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    public List<Product> executeByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return productRepository.findAll();
        }
        return productRepository.findByNameContaining(name.trim());
    }
    
    public List<Product> executeByCategory(ProductCategory category) {
        return productRepository.findByCategory(category);
    }
    
    public List<Product> executeByPriceRange(double minPrice, double maxPrice, String currency) {
        Money min = new Money(minPrice, currency);
        Money max = new Money(maxPrice, currency);
        return productRepository.findByPriceBetween(min, max);
    }
    
    public List<Product> executeByCategoryAndPriceRange(ProductCategory category, 
                                                       double minPrice, double maxPrice, 
                                                       String currency) {
        Money min = new Money(minPrice, currency);
        Money max = new Money(maxPrice, currency);
        return productRepository.findByCategoryAndPriceBetween(category, min, max);
    }
    
    public List<Product> executeAll() {
        return productRepository.findAll();
    }
}