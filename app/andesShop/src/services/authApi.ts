import { apiClient } from './apiClient';
import { API_ENDPOINTS } from '../constants/api';
import { LoginRequest, RegisterRequest, LoginResponse, User } from '../types';

export const authApi = {
  async login(credentials: LoginRequest): Promise<LoginResponse> {
    return await apiClient.post<LoginResponse>(API_ENDPOINTS.AUTH.LOGIN, credentials);
  },

  async register(userData: RegisterRequest): Promise<User> {
    return await apiClient.post<User>(API_ENDPOINTS.AUTH.REGISTER, userData);
  },
};