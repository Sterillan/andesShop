import React from 'react';
import { Link } from 'react-router-dom';
import { ShoppingCartIcon } from '@heroicons/react/24/outline';
import { Product } from '../../types';
import { useAppDispatch } from '../../hooks/redux';
import { addToCart } from '../../store/cartSlice';
import { MESSAGES } from '../../constants/messages';

interface ProductCardProps {
  product: Product;
}

export const ProductCard: React.FC<ProductCardProps> = ({ product }) => {
  const dispatch = useAppDispatch();

  const handleAddToCart = (e: React.MouseEvent) => {
    e.preventDefault();
    e.stopPropagation();
    dispatch(addToCart({ product, quantity: 1 }));
  };

  const formatPrice = (price: number, currency: string) => {
    return new Intl.NumberFormat('en-US', {
      style: 'currency',
      currency: currency,
    }).format(price);
  };

  const getCategoryColor = (category: string) => {
    const colors: { [key: string]: string } = {
      ELECTRONICS: 'bg-blue-100 text-blue-800',
      CLOTHING: 'bg-purple-100 text-purple-800',
      BOOKS: 'bg-green-100 text-green-800',
      HOME: 'bg-yellow-100 text-yellow-800',
      SPORTS: 'bg-red-100 text-red-800',
      BEAUTY: 'bg-pink-100 text-pink-800',
      FOOD: 'bg-orange-100 text-orange-800',
      TOYS: 'bg-indigo-100 text-indigo-800',
      AUTOMOTIVE: 'bg-gray-100 text-gray-800',
      HEALTH: 'bg-emerald-100 text-emerald-800',
    };
    return colors[category] || 'bg-neutral-100 text-neutral-800';
  };

  return (
    <div className="bg-white rounded-xl shadow-sm hover:shadow-lg transition-all duration-300 overflow-hidden group border border-neutral-200">
      <Link to={`/products/${product.id}`} className="block">
        {/* Product Image */}
        <div className="aspect-w-4 aspect-h-3 bg-neutral-100 overflow-hidden">
          {product.imageUrl ? (
            <img
              src={product.imageUrl}
              alt={product.name}
              className="w-full h-48 object-cover group-hover:scale-105 transition-transform duration-300"
            />
          ) : (
            <div className="w-full h-48 bg-gradient-to-br from-primary-100 to-secondary-100 flex items-center justify-center">
              <span className="text-neutral-500 font-medium">{product.name.charAt(0)}</span>
            </div>
          )}
        </div>

        {/* Product Info */}
        <div className="p-4">
          {/* Category Badge */}
          <div className="mb-2">
            <span className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium ${getCategoryColor(product.category)}`}>
              {product.category}
            </span>
          </div>

          {/* Product Name */}
          <h3 className="text-lg font-semibold text-neutral-900 mb-2 line-clamp-2 group-hover:text-primary-600 transition-colors">
            {product.name}
          </h3>

          {/* Product Description */}
          <p className="text-sm text-neutral-600 mb-3 line-clamp-2">
            {product.description}
          </p>

          {/* Price and Stock */}
          <div className="flex items-center justify-between mb-3">
            <div>
              <span className="text-2xl font-bold text-neutral-900">
                {formatPrice(product.price, product.currency)}
              </span>
            </div>
            <div className="text-sm text-neutral-500">
              {product.stockQuantity > 0 ? (
                <span className="text-green-600 font-medium">
                  {product.stockQuantity} in stock
                </span>
              ) : (
                <span className="text-red-600 font-medium">Out of stock</span>
              )}
            </div>
          </div>
        </div>
      </Link>

      {/* Add to Cart Button */}
      <div className="p-4 pt-0">
        <button
          onClick={handleAddToCart}
          disabled={product.stockQuantity === 0}
          className="w-full bg-primary-600 hover:bg-primary-700 disabled:bg-neutral-300 disabled:cursor-not-allowed text-white font-medium py-2 px-4 rounded-lg transition-colors flex items-center justify-center space-x-2"
        >
          <ShoppingCartIcon className="h-5 w-5" />
          <span>{MESSAGES.BUTTONS.ADD_TO_CART}</span>
        </button>
      </div>
    </div>
  );
};