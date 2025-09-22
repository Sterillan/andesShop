package co.com.sterillan.model.port;

import co.com.sterillan.model.enums.ProductCategory;
import co.com.sterillan.model.product.Product;
import co.com.sterillan.model.product.ProductId;
import co.com.sterillan.model.valueobject.Money;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findById(ProductId id);
    List<Product> findAll();
    List<Product> findByNameContaining(String name);
    List<Product> findByCategory(ProductCategory category);
    List<Product> findByPriceBetween(Money minPrice, Money maxPrice);
    List<Product> findByCategoryAndPriceBetween(ProductCategory category, Money minPrice, Money maxPrice);
    void deleteById(ProductId id);
    boolean existsById(ProductId id);
}