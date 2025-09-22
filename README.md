# AndesShop - E-commerce Full Stack Application

AndesShop es una aplicación de comercio electrónico completa desarrollada como proyecto técnico para Blossom. Incluye un backend en Java con Spring Boot y un frontend en React con TypeScript.

## 🏗️ Arquitectura del Proyecto

```
Blossom/
├── api/                    # Backend (Java + Spring Boot)
│   └── andesShop/         # Código del backend
└── app/                   # Frontend (React + TypeScript)
    └── andesShop/         # Código del frontend
```

## 🚀 Características Implementadas

### Backend (Java + Spring Boot)
- ✅ **Autenticación JWT**: Login y registro de usuarios
- ✅ **CRUD de Productos**: Crear, listar, buscar productos
- ✅ **Gestión de Órdenes**: Crear órdenes y consultar historial
- ✅ **Filtros Avanzados**: Búsqueda por nombre, categoría, rango de precios
- ✅ **Base de Datos**: PostgreSQL con JPA/Hibernate
- ✅ **Arquitectura Limpia**: Separación por capas con principios SOLID
- ✅ **Documentación**: Endpoints documentados

### Frontend (React + TypeScript)
- ✅ **Interfaz Moderna**: Diseño responsivo con Tailwind CSS
- ✅ **Gestión de Estado**: Redux Toolkit para el estado global
- ✅ **Autenticación**: Login y registro con validación de formularios
- ✅ **Catálogo de Productos**: Listado con filtros dinámicos
- ✅ **Carrito de Compras**: Agregar/remover productos, gestión de cantidades
- ✅ **Historial de Órdenes**: Visualización de compras realizadas
- ✅ **Diseño Blossom**: Colores corporativos (azules y violetas)
- ✅ **Responsive Design**: Optimizado para dispositivos móviles
- ✅ **Navegación SPA**: React Router con rutas protegidas

## 🎨 Diseño y UX

El frontend utiliza una paleta de colores inspirada en la marca Blossom:
- **Primario**: Azules (#6366f1, #4338ca)
- **Secundario**: Violetas (#a855f7, #7c3aed)
- **Accent**: Verdes (#10b981, #047857)
- **Neutro**: Grises para texto y fondos

## 🛠️ Tecnologías Utilizadas

### Backend
- **Java 17** con Spring Boot 3
- **Spring Security** con JWT
- **Spring Data JPA** con Hibernate
- **PostgreSQL** como base de datos
- **Maven** para gestión de dependencias

### Frontend
- **React 18** con TypeScript
- **Redux Toolkit** para estado global
- **Tailwind CSS** para estilos
- **React Router** para navegación
- **React Hook Form** para formularios
- **Heroicons** para iconografía
- **Axios** para consumo de APIs

## 🚀 Instrucciones de Ejecución

### Prerrequisitos
- Node.js 20+
- Java 17+
- PostgreSQL
- Gradle

### Backend (Puerto 8080)
```bash
cd api/andesShop
# Configurar base de datos PostgreSQL
# Editar application.properties con los datos de conexión
./gradlew build
./gradlew bootRun
```

### Frontend (Puerto 3000)
```bash
cd app/andesShop
npm install
npm run dev
```

## 📁 Estructura del Frontend

```
src/
├── components/          # Componentes reutilizables
│   ├── auth/           # Formularios de autenticación
│   ├── layout/         # Header, Footer, Layout
│   └── products/       # Componentes de productos
├── pages/              # Páginas principales
├── store/              # Redux store y slices
├── services/           # APIs y servicios
├── types/              # Definiciones de TypeScript
├── constants/          # Constantes y mensajes
├── hooks/              # Custom hooks
└── routes/             # Configuración de rutas
```

## 🔗 Endpoints API Principales

```
POST /api/auth/login           # Iniciar sesión
POST /api/auth/register        # Registrar usuario
GET  /api/products             # Listar productos
GET  /api/products/search      # Buscar productos
GET  /api/products/categories  # Obtener categorías
POST /api/orders               # Crear orden
GET  /api/orders/customer/{id} # Historial de órdenes
```

## 🎯 Funcionalidades por Página

### 🏠 Homepage (/)
- Hero section con llamadas a la acción
- Productos destacados
- Secciones informativas de la empresa

### 🛍️ Products (/products)
- Listado completo de productos
- Filtros por nombre, categoría, precio
- Vista en grid responsiva
- Paginación (preparada para implementar)

### 📄 Product Detail (/products/:id)
- Vista detallada del producto
- Selector de cantidad
- Botón agregar al carrito
- Información completa del producto

### 🛒 Cart (/cart)
- Lista de productos en el carrito
- Gestión de cantidades
- Resumen de la orden
- Proceso de checkout

### 📋 Orders (/orders)
- Historial de órdenes del usuario
- Estados de la orden
- Detalles de cada compra

### 🔐 Auth (/login, /register)
- Formularios de autenticación
- Validación en tiempo real
- Redirección automática

## 🔒 Seguridad

- **JWT Tokens**: Autenticación stateless
- **Rutas Protegidas**: Componentes con validación de autenticación
- **Validación de Formularios**: React Hook Form con validaciones
- **Interceptores HTTP**: Manejo automático de tokens y errores

## 🎨 Principios de Diseño

- **Mobile First**: Diseño pensado primero para móviles
- **Responsive**: Adaptable a todas las pantallas
- **Accesibilidad**: Componentes semánticamente correctos
- **Loading States**: Estados de carga para mejor UX
- **Error Handling**: Manejo elegante de errores

## 📝 Próximas Mejoras

- [ ] Testing con Jest y React Testing Library
- [ ] Paginación en listado de productos
- [ ] Sistema de reseñas y ratings
- [ ] Wishlist / Lista de deseos
- [ ] Notificaciones push
- [ ] Internacionalización (i18n)
- [ ] PWA capabilities

## 🐛 Solución de Problemas

### Frontend no conecta con Backend
- Verificar que el backend esté corriendo en puerto 8080
- Revisar la configuración de CORS en el backend
- Confirmar que `API_BASE_URL` en `src/constants/api.ts` sea correcta

### Errores de TypeScript
```bash
npm run build  # Para verificar errores de compilación
```

### Problemas de Estilos
```bash
npm run dev    # Tailwind se regenera automáticamente
```

## 👨‍💻 Desarrollado por Estefania Rios

Este proyecto fue desarrollado siguiendo las mejores prácticas de desarrollo full-stack, implementando principios SOLID, arquitectura limpia y un diseño moderno y responsivo.

---

**AndesShop** - Tu tienda online de confianza 🛍️