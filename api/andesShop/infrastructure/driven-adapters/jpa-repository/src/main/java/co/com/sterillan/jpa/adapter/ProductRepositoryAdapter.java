package co.com.sterillan.jpa.adapter;

import co.com.sterillan.jpa.entity.ProductEntity;
import co.com.sterillan.jpa.mapper.ProductMapper;
import co.com.sterillan.jpa.repository.ProductJpaRepository;
import co.com.sterillan.model.enums.ProductCategory;
import co.com.sterillan.model.port.ProductRepository;
import co.com.sterillan.model.product.Product;
import co.com.sterillan.model.product.ProductId;
import co.com.sterillan.model.valueobject.Money;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ProductRepositoryAdapter implements ProductRepository {
    
    private final ProductJpaRepository productJpaRepository;
    private final ProductMapper productMapper;
    
    public ProductRepositoryAdapter(ProductJpaRepository productJpaRepository, ProductMapper productMapper) {
        this.productJpaRepository = productJpaRepository;
        this.productMapper = productMapper;
    }
    
    @Override
    public Product save(Product product) {
        var entity = productMapper.toEntity(product);
        var savedEntity = productJpaRepository.save(entity);
        return productMapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Product> findById(ProductId id) {
        return productJpaRepository.findById(id.getValue())
            .map(productMapper::toDomain);
    }
    
    @Override
    public List<Product> findAll() {
        return productJpaRepository.findAllActive()
            .stream()
            .map(productMapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Product> findByNameContaining(String name) {
        return productJpaRepository.findByNameContainingIgnoreCase(name)
            .stream()
            .map(productMapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Product> findByCategory(ProductCategory category) {
        ProductEntity.ProductCategory entityCategory = ProductEntity.ProductCategory.valueOf(category.name());
        return productJpaRepository.findByCategory(entityCategory)
            .stream()
            .map(productMapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Product> findByPriceBetween(Money minPrice, Money maxPrice) {
        return productJpaRepository.findByPriceBetween(
                minPrice.getAmount(), 
                maxPrice.getAmount(), 
                minPrice.getCurrency())
            .stream()
            .map(productMapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Product> findByCategoryAndPriceBetween(ProductCategory category, Money minPrice, Money maxPrice) {
        ProductEntity.ProductCategory entityCategory = ProductEntity.ProductCategory.valueOf(category.name());
        return productJpaRepository.findByCategoryAndPriceBetween(
                entityCategory,
                minPrice.getAmount(),
                maxPrice.getAmount(),
                minPrice.getCurrency())
            .stream()
            .map(productMapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public void deleteById(ProductId id) {
        productJpaRepository.deleteById(id.getValue());
    }
    
    @Override
    public boolean existsById(ProductId id) {
        return productJpaRepository.existsById(id.getValue());
    }
}