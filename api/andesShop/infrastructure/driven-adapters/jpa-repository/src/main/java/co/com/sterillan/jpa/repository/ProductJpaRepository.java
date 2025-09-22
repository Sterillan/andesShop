package co.com.sterillan.jpa.repository;

import co.com.sterillan.jpa.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Repository
public interface ProductJpaRepository extends JpaRepository<ProductEntity, UUID> {
    
    @Query("SELECT p FROM ProductEntity p WHERE p.active = true")
    List<ProductEntity> findAllActive();
    
    @Query("SELECT p FROM ProductEntity p WHERE p.name ILIKE %:name% AND p.active = true")
    List<ProductEntity> findByNameContainingIgnoreCase(@Param("name") String name);
    
    @Query("SELECT p FROM ProductEntity p WHERE p.category = :category AND p.active = true")
    List<ProductEntity> findByCategory(@Param("category") ProductEntity.ProductCategory category);
    
    @Query("SELECT p FROM ProductEntity p WHERE p.price BETWEEN :minPrice AND :maxPrice AND p.currency = :currency AND p.active = true")
    List<ProductEntity> findByPriceBetween(@Param("minPrice") BigDecimal minPrice, 
                                          @Param("maxPrice") BigDecimal maxPrice,
                                          @Param("currency") String currency);
    
    @Query("SELECT p FROM ProductEntity p WHERE p.category = :category AND p.price BETWEEN :minPrice AND :maxPrice AND p.currency = :currency AND p.active = true")
    List<ProductEntity> findByCategoryAndPriceBetween(@Param("category") ProductEntity.ProductCategory category,
                                                     @Param("minPrice") BigDecimal minPrice,
                                                     @Param("maxPrice") BigDecimal maxPrice,
                                                     @Param("currency") String currency);
}