import React from 'react';
import { Product } from '../../types';
import { ProductCard } from './ProductCard';
import { MESSAGES } from '../../constants/messages';

interface ProductGridProps {
  products: Product[];
  isLoading: boolean;
}

export const ProductGrid: React.FC<ProductGridProps> = ({ products, isLoading }) => {
  if (isLoading) {
    return (
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
        {Array.from({ length: 8 }).map((_, index) => (
          <div key={index} className="bg-white rounded-xl shadow-sm border border-neutral-200 overflow-hidden animate-pulse">
            <div className="w-full h-48 bg-neutral-200"></div>
            <div className="p-4">
              <div className="h-4 bg-neutral-200 rounded mb-2"></div>
              <div className="h-6 bg-neutral-200 rounded mb-2"></div>
              <div className="h-4 bg-neutral-200 rounded mb-3"></div>
              <div className="flex justify-between mb-3">
                <div className="h-6 w-20 bg-neutral-200 rounded"></div>
                <div className="h-4 w-16 bg-neutral-200 rounded"></div>
              </div>
              <div className="h-10 bg-neutral-200 rounded"></div>
            </div>
          </div>
        ))}
      </div>
    );
  }

  if (products.length === 0) {
    return (
      <div className="text-center py-12">
        <div className="w-24 h-24 mx-auto mb-4 bg-neutral-100 rounded-full flex items-center justify-center">
          <svg
            className="w-12 h-12 text-neutral-400"
            fill="none"
            stroke="currentColor"
            viewBox="0 0 24 24"
          >
            <path
              strokeLinecap="round"
              strokeLinejoin="round"
              strokeWidth={2}
              d="M20 13V6a2 2 0 00-2-2H6a2 2 0 00-2 2v7m16 0v5a2 2 0 01-2 2H6a2 2 0 01-2-2v-5m16 0h-2M4 13h2m13-4h-3.5m0 0V4h-3.5m3.5 5H16"
            />
          </svg>
        </div>
        <h3 className="text-lg font-medium text-neutral-900 mb-2">
          {MESSAGES.PRODUCTS.NO_PRODUCTS}
        </h3>
        <p className="text-neutral-600">
          Try adjusting your search criteria or filters to find what you're looking for.
        </p>
      </div>
    );
  }

  return (
    <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
      {products.map((product) => (
        <ProductCard key={product.id} product={product} />
      ))}
    </div>
  );
};