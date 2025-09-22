export interface ApiResponse<T> {
  success: boolean;
  message: string;
  data: T;
  timestamp: string;
}

export interface User {
  id: string;
  username: string;
  email: string;
  role: 'CUSTOMER' | 'ADMIN';
  active: boolean;
  createdAt: string;
}

export interface LoginResponse {
  token: string;
  tokenType: string;
  user: User;
}

export interface Product {
  id: string;
  name: string;
  description: string;
  price: number;
  currency: string;
  category: ProductCategory;
  stockQuantity: number;
  active: boolean;
  createdAt: string;
  updatedAt: string;
}

export type ProductCategory = 
  | 'ELECTRONICS'
  | 'CLOTHING' 
  | 'BOOKS'
  | 'HOME_GARDEN'
  | 'SPORTS'
  | 'BEAUTY'
  | 'TOYS'
  | 'AUTOMOTIVE'
  | 'OTHER';

export interface OrderItem {
  productId: string;
  productName: string;
  unitPrice: number;
  currency: string;
  quantity: number;
  totalPrice: number;
}

export interface Order {
  id: string;
  customerId: string;
  status: OrderStatus;
  totalAmount: number;
  currency: string;
  shippingAddress: string;
  items: OrderItem[];
  createdAt: string;
  updatedAt: string;
}

export type OrderStatus = 
  | 'PENDING'
  | 'CONFIRMED'
  | 'PROCESSING'
  | 'SHIPPED'
  | 'DELIVERED'
  | 'CANCELLED';