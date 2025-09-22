import React, { useEffect } from 'react';
import { Link } from 'react-router-dom';
import { ShoppingBagIcon, ClockIcon } from '@heroicons/react/24/outline';
import { useAppDispatch, useAppSelector } from '../hooks/redux';
import { fetchOrderHistory } from '../store/ordersSlice';
import { Layout } from '../components/layout/Layout';
import { Order, OrderStatus } from '../types';
import { MESSAGES } from '../constants/messages';

export const OrdersPage: React.FC = () => {
  const dispatch = useAppDispatch();
  const { orders, isLoading, error } = useAppSelector((state) => state.orders);
  const { user, isAuthenticated } = useAppSelector((state) => state.auth);

  useEffect(() => {
    if (isAuthenticated && user) {
      dispatch(fetchOrderHistory(user.id));
    }
  }, [dispatch, isAuthenticated, user]);

  const formatPrice = (price: number, currency: string = 'USD') => {
    return new Intl.NumberFormat('en-US', {
      style: 'currency',
      currency: currency,
    }).format(price);
  };

  const formatDate = (dateString: string) => {
    return new Date(dateString).toLocaleDateString('en-US', {
      year: 'numeric',
      month: 'long',
      day: 'numeric',
      hour: '2-digit',
      minute: '2-digit',
    });
  };

  const getStatusColor = (status: OrderStatus) => {
    const colors: { [key in OrderStatus]: string } = {
      PENDING: 'bg-yellow-100 text-yellow-800',
      CONFIRMED: 'bg-blue-100 text-blue-800',
      SHIPPED: 'bg-purple-100 text-purple-800',
      DELIVERED: 'bg-green-100 text-green-800',
      CANCELLED: 'bg-red-100 text-red-800',
    };
    return colors[status] || 'bg-neutral-100 text-neutral-800';
  };

  if (!isAuthenticated) {
    return (
      <Layout>
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-16">
          <div className="text-center">
            <h1 className="text-3xl font-bold text-neutral-900 mb-4">
              Please Sign In
            </h1>
            <p className="text-neutral-600 mb-8">
              You need to be signed in to view your order history.
            </p>
            <Link
              to="/login"
              className="inline-flex items-center justify-center px-6 py-3 border border-transparent text-base font-medium rounded-lg text-white bg-primary-600 hover:bg-primary-700 transition-colors"
            >
              Sign In
            </Link>
          </div>
        </div>
      </Layout>
    );
  }

  if (isLoading) {
    return (
      <Layout>
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
          <div className="mb-8">
            <h1 className="text-3xl font-bold text-neutral-900 mb-2">Order History</h1>
            <p className="text-neutral-600">{MESSAGES.ORDERS.LOADING}</p>
          </div>

          <div className="space-y-6">
            {Array.from({ length: 3 }).map((_, index) => (
              <div key={index} className="bg-white rounded-xl shadow-sm border border-neutral-200 p-6 animate-pulse">
                <div className="flex justify-between items-start mb-4">
                  <div className="space-y-2">
                    <div className="h-4 bg-neutral-200 rounded w-32"></div>
                    <div className="h-3 bg-neutral-200 rounded w-24"></div>
                  </div>
                  <div className="h-6 bg-neutral-200 rounded w-20"></div>
                </div>
                <div className="space-y-3">
                  <div className="h-4 bg-neutral-200 rounded w-full"></div>
                  <div className="h-4 bg-neutral-200 rounded w-3/4"></div>
                </div>
              </div>
            ))}
          </div>
        </div>
      </Layout>
    );
  }

  if (error) {
    return (
      <Layout>
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-16">
          <div className="text-center">
            <h1 className="text-3xl font-bold text-neutral-900 mb-4">
              Error Loading Orders
            </h1>
            <p className="text-red-600 mb-8">{error}</p>
            <button
              onClick={() => user && dispatch(fetchOrderHistory(user.id))}
              className="inline-flex items-center justify-center px-6 py-3 border border-transparent text-base font-medium rounded-lg text-white bg-primary-600 hover:bg-primary-700 transition-colors"
            >
              Try Again
            </button>
          </div>
        </div>
      </Layout>
    );
  }

  if (orders.length === 0) {
    return (
      <Layout>
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-16">
          <div className="text-center">
            <div className="w-24 h-24 mx-auto mb-6 bg-neutral-100 rounded-full flex items-center justify-center">
              <ShoppingBagIcon className="w-12 h-12 text-neutral-400" />
            </div>
            <h1 className="text-3xl font-bold text-neutral-900 mb-4">
              {MESSAGES.ORDERS.NO_ORDERS}
            </h1>
            <p className="text-neutral-600 mb-8">
              You haven't placed any orders yet. Start shopping to see your order history here.
            </p>
            <Link
              to="/products"
              className="inline-flex items-center justify-center px-6 py-3 border border-transparent text-base font-medium rounded-lg text-white bg-primary-600 hover:bg-primary-700 transition-colors"
            >
              Start Shopping
            </Link>
          </div>
        </div>
      </Layout>
    );
  }

  return (
    <Layout>
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        <div className="mb-8">
          <h1 className="text-3xl font-bold text-neutral-900 mb-2">Order History</h1>
          <p className="text-neutral-600">
            {orders.length} {orders.length === 1 ? 'order' : 'orders'} found
          </p>
        </div>

        <div className="space-y-6">
          {orders.map((order: Order) => (
            <div key={order.id} className="bg-white rounded-xl shadow-sm border border-neutral-200 p-6">
              {/* Order Header */}
              <div className="flex flex-col sm:flex-row sm:justify-between sm:items-start mb-6">
                <div>
                  <h3 className="text-lg font-semibold text-neutral-900 mb-1">
                    Order #{order.id.slice(-8).toUpperCase()}
                  </h3>
                  <div className="flex items-center space-x-4 text-sm text-neutral-600">
                    <div className="flex items-center space-x-1">
                      <ClockIcon className="h-4 w-4" />
                      <span>{formatDate(order.createdAt)}</span>
                    </div>
                    <span>•</span>
                    <span>{order.orderItems.length} {order.orderItems.length === 1 ? 'item' : 'items'}</span>
                  </div>
                </div>

                <div className="mt-4 sm:mt-0 flex flex-col sm:items-end">
                  <span className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium ${getStatusColor(order.status)}`}>
                    {order.status}
                  </span>
                  <p className="text-lg font-bold text-neutral-900 mt-2">
                    {formatPrice(order.totalAmount, order.currency)}
                  </p>
                </div>
              </div>

              {/* Order Items */}
              <div className="space-y-3">
                {order.orderItems.map((item) => (
                  <div key={item.id} className="flex justify-between items-center py-3 border-b border-neutral-100 last:border-b-0">
                    <div className="flex-1">
                      <h4 className="font-medium text-neutral-900">{item.productName}</h4>
                      <p className="text-sm text-neutral-600">
                        Quantity: {item.quantity} × {formatPrice(item.unitPrice, order.currency)}
                      </p>
                    </div>
                    <div className="text-right">
                      <p className="font-medium text-neutral-900">
                        {formatPrice(item.totalPrice, order.currency)}
                      </p>
                    </div>
                  </div>
                ))}
              </div>

              {/* Order Actions */}
              <div className="mt-6 flex justify-between items-center pt-4 border-t border-neutral-200">
                <div className="text-sm text-neutral-600">
                  {order.status === 'DELIVERED' && (
                    <span className="text-green-600 font-medium">✓ Delivered</span>
                  )}
                  {order.status === 'SHIPPED' && (
                    <span className="text-blue-600 font-medium">🚚 In Transit</span>
                  )}
                  {order.status === 'PENDING' && (
                    <span className="text-yellow-600 font-medium">⏳ Processing</span>
                  )}
                </div>

                <div className="flex space-x-3">
                  <button className="text-primary-600 hover:text-primary-700 font-medium text-sm transition-colors">
                    View Details
                  </button>
                  {order.status === 'DELIVERED' && (
                    <button className="text-primary-600 hover:text-primary-700 font-medium text-sm transition-colors">
                      Reorder
                    </button>
                  )}
                </div>
              </div>
            </div>
          ))}
        </div>

        {/* Load More Button - Future implementation */}
        {orders.length >= 10 && (
          <div className="text-center mt-8">
            <button className="bg-neutral-200 hover:bg-neutral-300 text-neutral-700 font-medium py-2 px-6 rounded-lg transition-colors">
              Load More Orders
            </button>
          </div>
        )}
      </div>
    </Layout>
  );
};