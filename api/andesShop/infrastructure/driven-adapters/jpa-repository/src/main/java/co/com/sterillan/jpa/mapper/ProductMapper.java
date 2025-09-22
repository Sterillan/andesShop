package co.com.sterillan.jpa.mapper;

import co.com.sterillan.jpa.entity.ProductEntity;
import co.com.sterillan.model.enums.ProductCategory;
import co.com.sterillan.model.product.Product;
import co.com.sterillan.model.product.ProductId;
import co.com.sterillan.model.valueobject.Money;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    
    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);
    
    @Mapping(target = "id", source = "id.value")
    @Mapping(target = "price", source = "price.amount")
    @Mapping(target = "currency", source = "price.currency")
    ProductEntity toEntity(Product product);
    
    default Product toDomain(ProductEntity entity) {
        if (entity == null) return null;
        
        Money price = new Money(entity.getPrice(), entity.getCurrency());
        ProductCategory category = ProductCategory.valueOf(entity.getCategory().name());
        
        return new Product(
            new ProductId(entity.getId()),
            entity.getName(),
            entity.getDescription(),
            price,
            category,
            entity.getStockQuantity()
        );
    }
    
    // Enum mappings
    default ProductCategory mapToEnum(ProductEntity.ProductCategory entityCategory) {
        return entityCategory != null ? ProductCategory.valueOf(entityCategory.name()) : null;
    }
    
    default ProductEntity.ProductCategory mapToEntity(ProductCategory domainCategory) {
        return domainCategory != null ? ProductEntity.ProductCategory.valueOf(domainCategory.name()) : null;
    }
}