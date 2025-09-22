package co.com.sterillan.web.controller;

import co.com.sterillan.model.enums.ProductCategory;
import co.com.sterillan.model.product.Product;
import co.com.sterillan.usecase.product.CreateProductUseCase;
import co.com.sterillan.usecase.product.SearchProductsUseCase;
import co.com.sterillan.web.dto.request.CreateProductRequest;
import co.com.sterillan.web.dto.response.ApiResponse;
import co.com.sterillan.web.dto.response.ProductResponse;
import co.com.sterillan.web.mapper.WebProductMapper;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ProductController {
    
    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);
    
    private final CreateProductUseCase createProductUseCase;
    private final SearchProductsUseCase searchProductsUseCase;
    private final WebProductMapper webProductMapper;
    
    public ProductController(CreateProductUseCase createProductUseCase,
                           SearchProductsUseCase searchProductsUseCase,
                           WebProductMapper webProductMapper) {
        this.createProductUseCase = createProductUseCase;
        this.searchProductsUseCase = searchProductsUseCase;
        this.webProductMapper = webProductMapper;
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(@Valid @RequestBody CreateProductRequest request) {
        try {
            logger.info("Creating new product: {}", request.getName());
            
            ProductCategory category = webProductMapper.parseCategory(request.getCategory());
            
            Product product = createProductUseCase.execute(
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getCurrency(),
                category,
                request.getStockQuantity()
            );
            
            ProductResponse productResponse = webProductMapper.toResponse(product);
            
            logger.info("Product created successfully with ID: {}", product.getId());
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Product created successfully", productResponse));
                
        } catch (IllegalArgumentException e) {
            logger.warn("Product creation failed: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            logger.error("Unexpected error during product creation: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("An unexpected error occurred"));
        }
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getAllProducts() {
        try {
            logger.info("Fetching all products");
            
            List<Product> products = searchProductsUseCase.executeAll();
            List<ProductResponse> productResponses = products.stream()
                .map(webProductMapper::toResponse)
                .collect(Collectors.toList());
            
            logger.info("Retrieved {} products", products.size());
            return ResponseEntity.ok(ApiResponse.success(productResponses));
            
        } catch (Exception e) {
            logger.error("Error fetching products: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("An unexpected error occurred"));
        }
    }
    
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> searchProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(defaultValue = "USD") String currency) {
        try {
            logger.info("Searching products with filters: name={}, category={}, minPrice={}, maxPrice={}", 
                       name, category, minPrice, maxPrice);
            
            List<Product> products;
            
            if (name != null && !name.trim().isEmpty()) {
                products = searchProductsUseCase.executeByName(name);
            } else if (category != null && !category.trim().isEmpty()) {
                ProductCategory productCategory = webProductMapper.parseCategory(category);
                if (minPrice != null && maxPrice != null) {
                    products = searchProductsUseCase.executeByCategoryAndPriceRange(
                        productCategory, minPrice, maxPrice, currency);
                } else {
                    products = searchProductsUseCase.executeByCategory(productCategory);
                }
            } else if (minPrice != null && maxPrice != null) {
                products = searchProductsUseCase.executeByPriceRange(minPrice, maxPrice, currency);
            } else {
                products = searchProductsUseCase.executeAll();
            }
            
            List<ProductResponse> productResponses = products.stream()
                .map(webProductMapper::toResponse)
                .collect(Collectors.toList());
            
            logger.info("Found {} products matching search criteria", products.size());
            return ResponseEntity.ok(ApiResponse.success(productResponses));
            
        } catch (IllegalArgumentException e) {
            logger.warn("Invalid search parameters: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            logger.error("Error searching products: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("An unexpected error occurred"));
        }
    }
    
    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<String>>> getCategories() {
        try {
            List<String> categories = Arrays.stream(ProductCategory.values())
                .map(Enum::name)
                .collect(Collectors.toList());
            
            return ResponseEntity.ok(ApiResponse.success(categories));
            
        } catch (Exception e) {
            logger.error("Error fetching categories: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("An unexpected error occurred"));
        }
    }
}
