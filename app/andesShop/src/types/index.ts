// API Response Types
export interface ApiResponse<T> {
  success: boolean;
  message: string;
  data: T;
  timestamp?: string;
}

// User Types
export interface User {
  id: string;
  username: string;
  email: string;
  createdAt?: string;
}

export interface LoginRequest {
  email: string;
  password: string;
}

export interface RegisterRequest {
  username: string;
  email: string;
  password: string;
}

export interface LoginResponse {
  token: string;
  user: User;
}

// Product Types
export interface Product {
  id: string;
  name: string;
  description: string;
  price: number;
  currency: string;
  category: ProductCategory;
  stockQuantity: number;
  imageUrl?: string;
  createdAt?: string;
  updatedAt?: string;
}

export enum ProductCategory {
  ELECTRONICS = 'ELECTRONICS',
  CLOTHING = 'CLOTHING',
  BOOKS = 'BOOKS',
  HOME = 'HOME',
  SPORTS = 'SPORTS',
  BEAUTY = 'BEAUTY',
  FOOD = 'FOOD',
  TOYS = 'TOYS',
  AUTOMOTIVE = 'AUTOMOTIVE',
  HEALTH = 'HEALTH',
}

export interface ProductSearchFilters {
  name?: string;
  category?: ProductCategory;
  minPrice?: number;
  maxPrice?: number;
  currency?: string;
}

// Cart Types
export interface CartItem {
  id: string;
  product: Product;
  quantity: number;
  totalPrice: number;
}

export interface Cart {
  items: CartItem[];
  totalItems: number;
  totalAmount: number;
}

// Order Types
export interface Order {
  id: string;
  customerId: string;
  orderItems: OrderItem[];
  totalAmount: number;
  currency: string;
  status: OrderStatus;
  createdAt: string;
  updatedAt?: string;
}

export interface OrderItem {
  id: string;
  productId: string;
  productName: string;
  quantity: number;
  unitPrice: number;
  totalPrice: number;
}

export enum OrderStatus {
  PENDING = 'PENDING',
  CONFIRMED = 'CONFIRMED',
  SHIPPED = 'SHIPPED',
  DELIVERED = 'DELIVERED',
  CANCELLED = 'CANCELLED',
}

export interface CreateOrderRequest {
  customerId: string;
  orderItems: {
    productId: string;
    quantity: number;
  }[];
}

// Auth Store Types
export interface AuthState {
  user: User | null;
  token: string | null;
  isAuthenticated: boolean;
  isLoading: boolean;
  error: string | null;
}

// Products Store Types
export interface ProductsState {
  products: Product[];
  categories: string[];
  currentProduct: Product | null;
  filters: ProductSearchFilters;
  isLoading: boolean;
  error: string | null;
}

// Cart Store Types
export interface CartState extends Cart {
  isLoading: boolean;
  error: string | null;
}

// Orders Store Types
export interface OrdersState {
  orders: Order[];
  currentOrder: Order | null;
  isLoading: boolean;
  error: string | null;
}

// Form Types
export interface FormErrors {
  [key: string]: string;
}

// UI Types
export interface LoadingState {
  isLoading: boolean;
  message?: string;
}

export interface ErrorState {
  hasError: boolean;
  message: string;
  code?: number;
}