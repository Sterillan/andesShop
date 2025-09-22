package co.com.sterillan.web.mapper;

import co.com.sterillan.model.enums.ProductCategory;
import co.com.sterillan.model.product.Product;
import co.com.sterillan.web.dto.response.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class WebProductMapper {
    
    public ProductResponse toResponse(Product product) {
        if (product == null) return null;
        
        ProductResponse response = new ProductResponse();
        response.setId(product.getId().toString());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice().getAmount());
        response.setCurrency(product.getPrice().getCurrency());
        response.setCategory(product.getCategory().name());
        response.setStockQuantity(product.getStockQuantity());
        response.setActive(product.isActive());
        response.setCreatedAt(product.getCreatedAt());
        response.setUpdatedAt(product.getUpdatedAt());
        
        return response;
    }
    
    public ProductCategory parseCategory(String category) {
        try {
            return ProductCategory.valueOf(category.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid product category: " + category);
        }
    }
}