import React, { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { ArrowLeftIcon, ShoppingCartIcon, HeartIcon } from '@heroicons/react/24/outline';
import { HeartIcon as HeartSolidIcon } from '@heroicons/react/24/solid';
import { useAppDispatch, useAppSelector } from '../hooks/redux';
import { setCurrentProduct } from '../store/productsSlice';
import { addToCart } from '../store/cartSlice';
import { Layout } from '../components/layout/Layout';
import { MESSAGES } from '../constants/messages';

export const ProductDetailPage: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const navigate = useNavigate();
  const dispatch = useAppDispatch();

  const { products, currentProduct } = useAppSelector((state) => state.products);
  const [quantity, setQuantity] = useState(1);
  const [isFavorite, setIsFavorite] = useState(false);

  useEffect(() => {
    if (id && products.length > 0) {
      const product = products.find(p => p.id === id);
      if (product) {
        dispatch(setCurrentProduct(product));
      } else {
        navigate('/products');
      }
    }
  }, [id, products, dispatch, navigate]);

  const handleAddToCart = () => {
    if (currentProduct) {
      dispatch(addToCart({ product: currentProduct, quantity }));
    }
  };

  const handleQuantityChange = (newQuantity: number) => {
    if (newQuantity >= 1 && newQuantity <= (currentProduct?.stockQuantity || 0)) {
      setQuantity(newQuantity);
    }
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

  if (!currentProduct) {
    return (
      <Layout>
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
          <div className="animate-pulse">
            <div className="grid grid-cols-1 lg:grid-cols-2 gap-12">
              <div className="w-full h-96 bg-neutral-200 rounded-xl"></div>
              <div className="space-y-4">
                <div className="h-8 bg-neutral-200 rounded"></div>
                <div className="h-6 bg-neutral-200 rounded w-3/4"></div>
                <div className="h-4 bg-neutral-200 rounded"></div>
                <div className="h-4 bg-neutral-200 rounded w-1/2"></div>
              </div>
            </div>
          </div>
        </div>
      </Layout>
    );
  }

  return (
    <Layout>
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        {/* Back Button */}
        <button
          onClick={() => navigate(-1)}
          className="flex items-center space-x-2 text-neutral-600 hover:text-neutral-900 mb-8 transition-colors"
        >
          <ArrowLeftIcon className="h-5 w-5" />
          <span>Back to Products</span>
        </button>

        <div className="grid grid-cols-1 lg:grid-cols-2 gap-12">
          {/* Product Image */}
          <div className="space-y-4">
            <div className="aspect-w-1 aspect-h-1 bg-neutral-100 rounded-xl overflow-hidden">
              {currentProduct.imageUrl ? (
                <img
                  src={currentProduct.imageUrl}
                  alt={currentProduct.name}
                  className="w-full h-96 object-cover"
                />
              ) : (
                <div className="w-full h-96 bg-gradient-to-br from-primary-100 to-secondary-100 flex items-center justify-center">
                  <span className="text-6xl text-neutral-500 font-bold">
                    {currentProduct.name.charAt(0)}
                  </span>
                </div>
              )}
            </div>
          </div>

          {/* Product Info */}
          <div className="space-y-6">
            {/* Category Badge */}
            <div>
              <span className={`inline-flex items-center px-3 py-1 rounded-full text-sm font-medium ${getCategoryColor(currentProduct.category)}`}>
                {currentProduct.category}
              </span>
            </div>

            {/* Product Name */}
            <h1 className="text-3xl font-bold text-neutral-900">
              {currentProduct.name}
            </h1>

            {/* Price */}
            <div className="flex items-center space-x-4">
              <span className="text-4xl font-bold text-neutral-900">
                {formatPrice(currentProduct.price, currentProduct.currency)}
              </span>
            </div>

            {/* Stock Status */}
            <div className="flex items-center space-x-2">
              <div className={`h-3 w-3 rounded-full ${currentProduct.stockQuantity > 0 ? 'bg-green-500' : 'bg-red-500'}`}></div>
              <span className={`text-sm font-medium ${currentProduct.stockQuantity > 0 ? 'text-green-600' : 'text-red-600'}`}>
                {currentProduct.stockQuantity > 0
                  ? `${currentProduct.stockQuantity} in stock`
                  : 'Out of stock'
                }
              </span>
            </div>

            {/* Description */}
            <div>
              <h3 className="text-lg font-semibold text-neutral-900 mb-2">Description</h3>
              <p className="text-neutral-700 leading-relaxed">
                {currentProduct.description}
              </p>
            </div>

            {/* Quantity Selector */}
            {currentProduct.stockQuantity > 0 && (
              <div>
                <label className="block text-sm font-medium text-neutral-700 mb-2">
                  Quantity
                </label>
                <div className="flex items-center space-x-3">
                  <button
                    onClick={() => handleQuantityChange(quantity - 1)}
                    disabled={quantity <= 1}
                    className="w-10 h-10 rounded-full border border-neutral-300 flex items-center justify-center hover:bg-neutral-50 disabled:opacity-50 disabled:cursor-not-allowed transition-colors"
                  >
                    -
                  </button>
                  <span className="w-12 text-center font-medium">{quantity}</span>
                  <button
                    onClick={() => handleQuantityChange(quantity + 1)}
                    disabled={quantity >= currentProduct.stockQuantity}
                    className="w-10 h-10 rounded-full border border-neutral-300 flex items-center justify-center hover:bg-neutral-50 disabled:opacity-50 disabled:cursor-not-allowed transition-colors"
                  >
                    +
                  </button>
                </div>
              </div>
            )}

            {/* Action Buttons */}
            <div className="flex space-x-4">
              <button
                onClick={handleAddToCart}
                disabled={currentProduct.stockQuantity === 0}
                className="flex-1 bg-primary-600 hover:bg-primary-700 disabled:bg-neutral-300 disabled:cursor-not-allowed text-white font-medium py-3 px-6 rounded-lg transition-colors flex items-center justify-center space-x-2"
              >
                <ShoppingCartIcon className="h-5 w-5" />
                <span>{MESSAGES.BUTTONS.ADD_TO_CART}</span>
              </button>

              <button
                onClick={() => setIsFavorite(!isFavorite)}
                className="w-12 h-12 border border-neutral-300 rounded-lg flex items-center justify-center hover:bg-neutral-50 transition-colors"
              >
                {isFavorite ? (
                  <HeartSolidIcon className="h-6 w-6 text-red-500" />
                ) : (
                  <HeartIcon className="h-6 w-6 text-neutral-600" />
                )}
              </button>
            </div>

            {/* Product Details */}
            <div className="border-t border-neutral-200 pt-6">
              <h3 className="text-lg font-semibold text-neutral-900 mb-4">Product Details</h3>
              <dl className="space-y-3">
                <div className="flex justify-between">
                  <dt className="text-sm font-medium text-neutral-600">Category</dt>
                  <dd className="text-sm text-neutral-900">{currentProduct.category.replace('_', ' ')}</dd>
                </div>
                <div className="flex justify-between">
                  <dt className="text-sm font-medium text-neutral-600">Currency</dt>
                  <dd className="text-sm text-neutral-900">{currentProduct.currency}</dd>
                </div>
                <div className="flex justify-between">
                  <dt className="text-sm font-medium text-neutral-600">Product ID</dt>
                  <dd className="text-sm text-neutral-900">{currentProduct.id}</dd>
                </div>
              </dl>
            </div>
          </div>
        </div>
      </div>
    </Layout>
  );
};