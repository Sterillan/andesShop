package co.com.sterillan.web.controller;

import co.com.sterillan.model.user.User;
import co.com.sterillan.usecase.user.LoginUserUseCase;
import co.com.sterillan.usecase.user.RegisterUserUseCase;
import co.com.sterillan.web.dto.request.LoginRequest;
import co.com.sterillan.web.dto.request.RegisterUserRequest;
import co.com.sterillan.web.dto.response.ApiResponse;
import co.com.sterillan.web.dto.response.LoginResponse;
import co.com.sterillan.web.dto.response.UserResponse;
import co.com.sterillan.web.mapper.WebUserMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
@Tag(name = "Authentication", description = "Endpoints para autenticación de usuarios")
public class AuthController {
    
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
    
    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUserUseCase loginUserUseCase;
    private final WebUserMapper webUserMapper;
    
    public AuthController(RegisterUserUseCase registerUserUseCase,
                         LoginUserUseCase loginUserUseCase,
                         WebUserMapper webUserMapper) {
        this.registerUserUseCase = registerUserUseCase;
        this.loginUserUseCase = loginUserUseCase;
        this.webUserMapper = webUserMapper;
    }
    
    @PostMapping("/register")
    @Operation(
        summary = "Registro de usuario",
        description = "Registra un nuevo usuario en el sistema. Requiere username, email y password únicos."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "201",
            description = "Usuario registrado exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ApiResponse.class),
                examples = @ExampleObject(
                    value = "{\n" +
                           "  \"success\": true,\n" +
                           "  \"message\": \"User registered successfully\",\n" +
                           "  \"data\": {\n" +
                           "    \"id\": \"123e4567-e89b-12d3-a456-426614174000\",\n" +
                           "    \"username\": \"johndoe\",\n" +
                           "    \"email\": \"john.doe@example.com\"\n" +
                           "  }\n" +
                           "}"
                )
            )
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos o email/username ya existe",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = "{\n" +
                           "  \"success\": false,\n" +
                           "  \"message\": \"Email already exists\",\n" +
                           "  \"data\": null\n" +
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
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterUserRequest request) {
        try {
            logger.info("Registering new user with email: {}", request.getEmail());
            
            User user = registerUserUseCase.execute(
                request.getUsername(), 
                request.getEmail(), 
                request.getPassword()
            );
            
            UserResponse userResponse = webUserMapper.toResponse(user);
            
            logger.info("User registered successfully with ID: {}", user.getId());
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User registered successfully", userResponse));
                
        } catch (IllegalArgumentException e) {
            logger.warn("Registration failed for email {}: {}", request.getEmail(), e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            logger.error("Unexpected error during registration for email {}: {}", request.getEmail(), e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("An unexpected error occurred"));
        }
    }
    
    @PostMapping("/login")
    @Operation(
        summary = "Inicio de sesión",
        description = "Autentica un usuario y devuelve un token JWT para acceder a endpoints protegidos."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "200",
            description = "Login exitoso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ApiResponse.class),
                examples = @ExampleObject(
                    value = "{\n" +
                           "  \"success\": true,\n" +
                           "  \"message\": \"Login successful\",\n" +
                           "  \"data\": {\n" +
                           "    \"token\": \"eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...\",\n" +
                           "    \"user\": {\n" +
                           "      \"id\": \"123e4567-e89b-12d3-a456-426614174000\",\n" +
                           "      \"username\": \"johndoe\",\n" +
                           "      \"email\": \"john.doe@example.com\"\n" +
                           "    }\n" +
                           "  }\n" +
                           "}"
                )
            )
        ),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(
            responseCode = "401",
            description = "Credenciales inválidas",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = "{\n" +
                           "  \"success\": false,\n" +
                           "  \"message\": \"Invalid credentials\",\n" +
                           "  \"data\": null\n" +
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
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        try {
            logger.info("Login attempt for email: {}", request.getEmail());
            
            String token = loginUserUseCase.execute(request.getEmail(), request.getPassword());
            
            // Note: In a real application, you might want to get user details for the response
            // For now, we'll create a minimal response
            UserResponse userResponse = new UserResponse();
            userResponse.setEmail(request.getEmail());
            
            LoginResponse loginResponse = new LoginResponse(token, userResponse);
            
            logger.info("Login successful for email: {}", request.getEmail());
            return ResponseEntity.ok(ApiResponse.success("Login successful", loginResponse));
            
        } catch (IllegalArgumentException e) {
            logger.warn("Login failed for email {}: {}", request.getEmail(), e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            logger.error("Unexpected error during login for email {}: {}", request.getEmail(), e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("An unexpected error occurred"));
        }
    }
}
