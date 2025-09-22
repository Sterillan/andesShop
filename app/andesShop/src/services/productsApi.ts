import { apiClient } from './apiClient';
import { API_ENDPOINTS } from '../constants/api';
import { Product, ProductSearchFilters } from '../types';

export const productsApi = {
  async getAllProducts(): Promise<Product[]> {
    return await apiClient.get<Product[]>(API_ENDPOINTS.PRODUCTS.GET_ALL);
  },

  async searchProducts(filters: ProductSearchFilters): Promise<Product[]> {
    const params = new URLSearchParams();

    if (filters.name) params.append('name', filters.name);
    if (filters.category) params.append('category', filters.category);
    if (filters.minPrice !== undefined) params.append('minPrice', filters.minPrice.toString());
    if (filters.maxPrice !== undefined) params.append('maxPrice', filters.maxPrice.toString());
    if (filters.currency) params.append('currency', filters.currency);

    const queryString = params.toString();
    const url = `${API_ENDPOINTS.PRODUCTS.SEARCH}${queryString ? `?${queryString}` : ''}`;

    return await apiClient.get<Product[]>(url);
  },

  async getCategories(): Promise<string[]> {
    return await apiClient.get<string[]>(API_ENDPOINTS.PRODUCTS.CATEGORIES);
  },
};