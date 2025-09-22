package co.com.sterillan.usecase.product;

import co.com.sterillan.model.enums.ProductCategory;
import co.com.sterillan.model.port.ProductRepository;
import co.com.sterillan.model.product.Product;
import co.com.sterillan.model.valueobject.Money;

public class CreateProductUseCase {
    
    private final ProductRepository productRepository;
    
    public CreateProductUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    public Product execute(String name, String description, double price, String currency,
                          ProductCategory category, int stockQuantity) {
        
        // Create value objects (validation happens inside)
        Money productPrice = new Money(price, currency);
        
        // Create entity (validation happens in constructor)
        Product product = new Product(name, description, productPrice, category, stockQuantity);
        
        return productRepository.save(product);
    }
}