export interface RegisterFormData {
  username: string;
  email: string;
  password: string;
  confirmPassword: string;
  shippingAddress?: string;
  phoneNumber?: string;
}

export interface LoginFormData {
  email: string;
  password: string;
}

export interface CreateOrderFormData {
  shippingAddress: string;
  items: Array<{
    productId: string;
    quantity: number;
  }>;
}

export interface ProductFilters {
  name?: string;
  category?: ProductCategory;
  minPrice?: number;
  maxPrice?: number;
  currency?: string;
}