# Documentación API AndesShop con Swagger

## 🚀 Acceso a la Documentación

Una vez que la aplicación esté ejecutándose, puedes acceder a la documentación interactiva de Swagger a través de las siguientes URLs:

### Swagger UI (Interfaz Interactiva)
```
http://localhost:8080/swagger-ui.html
```

### OpenAPI JSON
```
http://localhost:8080/v3/api-docs
```

## 📋 Endpoints Documentados

### 🔐 Authentication (`/api/auth`)
- **POST** `/api/auth/register` - Registro de usuario
- **POST** `/api/auth/login` - Inicio de sesión

### 📦 Products (`/api/products`)
- **GET** `/api/products` - Listar todos los productos
- **POST** `/api/products` - Crear producto (requiere auth)
- **GET** `/api/products/search` - Buscar productos con filtros
- **GET** `/api/products/categories` - Obtener categorías disponibles

### 🛒 Orders (`/api/orders`)
- **POST** `/api/orders` - Crear orden (requiere auth)
- **GET** `/api/orders/customer/{customerId}` - Historial de órdenes (requiere auth)

## 🔑 Autenticación en Swagger

Para probar los endpoints que requieren autenticación:

1. Haz login usando el endpoint `/api/auth/login`
2. Copia el token JWT de la respuesta
3. En Swagger UI, haz clic en el botón **"Authorize"** 🔓
4. Introduce el token en el formato: `Bearer <tu-token-jwt>`
5. Haz clic en **"Authorize"** y luego **"Close"**

Ahora puedes probar todos los endpoints protegidos directamente desde Swagger UI.

## 📝 Características de la Documentación

- **Ejemplos de Request/Response**: Cada endpoint incluye ejemplos de JSON
- **Validaciones**: Se muestran las validaciones de campos requeridos
- **Códigos de Estado**: Documentación completa de respuestas HTTP
- **Esquemas**: Definición de todos los DTOs y modelos
- **Parámetros**: Descripción detallada de query params y path variables
- **Autenticación**: Integración completa con JWT Bearer tokens

## 🛠️ Desarrollo

### Para agregar documentación a nuevos endpoints:

1. Agrega la anotación `@Tag` a nivel de controlador
2. Usa `@Operation` para describir cada endpoint
3. Documenta respuestas con `@ApiResponses`
4. Describe parámetros con `@Parameter`
5. Usa `@Schema` en los DTOs para documentar campos

### Ejemplo:
```java
@RestController
@Tag(name = "Mi Controller", description = "Descripción del controller")
public class MiController {

    @PostMapping("/mi-endpoint")
    @Operation(
        summary = "Descripción corta",
        description = "Descripción detallada"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Éxito")
    })
    public ResponseEntity<?> miEndpoint() {
        // implementación
    }
}
```

## 🎯 URLs Importantes

- **Aplicación**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI Spec**: http://localhost:8080/v3/api-docs
- **H2 Console**: http://localhost:8080/h2 (si está habilitado)

¡Disfruta explorando la API con Swagger! 🎉