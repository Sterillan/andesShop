import { apiClient } from './apiClient';
import { API_ENDPOINTS } from '../constants/api';
import { Order, CreateOrderRequest } from '../types';

export const ordersApi = {
  async createOrder(orderData: CreateOrderRequest): Promise<Order> {
    return await apiClient.post<Order>(API_ENDPOINTS.ORDERS.CREATE, orderData);
  },

  async getOrderHistory(customerId: string): Promise<Order[]> {
    return await apiClient.get<Order[]>(`${API_ENDPOINTS.ORDERS.HISTORY}/${customerId}`);
  },
};