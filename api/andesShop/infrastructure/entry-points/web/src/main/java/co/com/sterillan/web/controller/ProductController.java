package co.com.sterillan.web.controller;

import co.com.sterillan.model.enums.ProductCategory;
import co.com.sterillan.model.product.Product;
import co.com.sterillan.usecase.product.CreateProductUseCase;
import co.com.sterillan.usecase.product.SearchProductsUseCase;
import co.com.sterillan.web.dto.request.CreateProductRequest;
import co.com.sterillan.web.dto.response.ApiResponse;
import co.com.sterillan.web.dto.response.ProductResponse;
import co.com.sterillan.web.mapper.WebProductMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Products", description = "Endpoints para gestión de productos")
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
    @Operation(
        summary = "Crear producto",
        description = "Crea un nuevo producto en el catálogo. Requiere autenticación de administrador.",
        security = @SecurityRequirement(name = "Bearer Authentication")
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "201",
            description = "Producto creado exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ApiResponse.class),
                examples = @ExampleObject(
                    value = "{\n" +
                           "  \"success\": true,\n" +
                           "  \"message\": \"Product created successfully\",\n" +
                           "  \"data\": {\n" +
                           "    \"id\": \"123e4567-e89b-12d3-a456-426614174000\",\n" +
                           "    \"name\": \"MacBook Pro 14\",\n" +
                           "    \"description\": \"Laptop profesional con chip M3\",\n" +
                           "    \"price\": 1999.99,\n" +
                           "    \"currency\": \"USD\",\n" +
                           "    \"category\": \"ELECTRONICS\",\n" +
                           "    \"stockQuantity\": 50\n" +
                           "  }\n" +
                           "}"
                )
            )
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos",
            content = @Content(mediaType = "application/json")
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "401",
            description = "No autorizado - Token requerido",
            content = @Content(mediaType = "application/json")
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content(mediaType = "application/json")
        )
    })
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
    @Operation(
        summary = "Listar todos los productos",
        description = "Obtiene la lista completa de productos disponibles en el catálogo."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "200",
            description = "Lista de productos obtenida exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ApiResponse.class),
                examples = @ExampleObject(
                    value = "{\n" +
                           "  \"success\": true,\n" +
                           "  \"message\": null,\n" +
                           "  \"data\": [\n" +
                           "    {\n" +
                           "      \"id\": \"123e4567-e89b-12d3-a456-426614174000\",\n" +
                           "      \"name\": \"MacBook Pro 14\",\n" +
                           "      \"description\": \"Laptop profesional con chip M3\",\n" +
                           "      \"price\": 1999.99,\n" +
                           "      \"currency\": \"USD\",\n" +
                           "      \"category\": \"ELECTRONICS\",\n" +
                           "      \"stockQuantity\": 50\n" +
                           "    }\n" +
                           "  ]\n" +
                           "}"
                )
            )
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content(mediaType = "application/json")
        )
    })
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
    @Operation(
        summary = "Buscar productos",
        description = "Busca productos por diferentes criterios: nombre, categoría y rango de precios."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "200",
            description = "Búsqueda completada exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ApiResponse.class)
            )
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "400",
            description = "Parámetros de búsqueda inválidos",
            content = @Content(mediaType = "application/json")
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content(mediaType = "application/json")
        )
    })
    public ResponseEntity<ApiResponse<List<ProductResponse>>> searchProducts(
                @Parameter(description = "Nombre del producto a buscar")
                @RequestParam(name = "name", required = false) String name,

                @Parameter(description = "Categoría del producto (ELECTRONICS, BOOKS, CLOTHING, etc.)")
                @RequestParam(name = "category", required = false) String category,

                @Parameter(description = "Precio mínimo")
                @RequestParam(name = "minPrice", required = false) Double minPrice,

                @Parameter(description = "Precio máximo")
                @RequestParam(name = "maxPrice", required = false) Double maxPrice,

                @Parameter(description = "Moneda para filtro de precio", example = "USD")
                @RequestParam(name = "currency", defaultValue = "USD") String currency
        ) {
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
    @Operation(
        summary = "Obtener categorías",
        description = "Obtiene la lista de todas las categorías de productos disponibles."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "200",
            description = "Lista de categorías obtenida exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ApiResponse.class),
                examples = @ExampleObject(
                    value = "{\n" +
                           "  \"success\": true,\n" +
                           "  \"message\": null,\n" +
                           "  \"data\": [\n" +
                           "    \"ELECTRONICS\",\n" +
                           "    \"BOOKS\",\n" +
                           "    \"CLOTHING\",\n" +
                           "    \"HOME\",\n" +
                           "    \"SPORTS\"\n" +
                           "  ]\n" +
                           "}"
                )
            )
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content(mediaType = "application/json")
        )
    })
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
