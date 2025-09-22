export interface LoadingState {
  isLoading: boolean;
  error: string | null;
}

export interface PaginationInfo {
  page: number;
  pageSize: number;
  total: number;
  totalPages: number;
}