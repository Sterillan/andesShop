import React, { useEffect } from 'react';
import { useAppDispatch, useAppSelector } from '../hooks/redux';
import { fetchProducts, searchProducts } from '../store/productsSlice';
import { Layout } from '../components/layout/Layout';
import { ProductFilters } from '../components/products/ProductFilters';
import { ProductGrid } from '../components/products/ProductGrid';

export const ProductsPage: React.FC = () => {
  const dispatch = useAppDispatch();
  const { products, filters, isLoading, error } = useAppSelector((state) => state.products);

  useEffect(() => {
    if (Object.keys(filters).length > 0) {
      dispatch(searchProducts(filters));
    } else {
      dispatch(fetchProducts());
    }
  }, [dispatch, filters]);

  return (
    <Layout>
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        {/* Page Header */}
        <div className="mb-8">
          <h1 className="text-3xl font-bold text-neutral-900 mb-2">Products</h1>
          <p className="text-neutral-600">
            Discover our wide selection of quality products at great prices.
          </p>
        </div>

        {/* Error Message */}
        {error && (
          <div className="bg-red-50 border border-red-200 text-red-600 px-4 py-3 rounded-lg mb-6">
            {error}
          </div>
        )}

        {/* Main Content */}
        <div className="grid grid-cols-1 lg:grid-cols-4 gap-8">
          {/* Sidebar with Filters */}
          <aside className="lg:col-span-1">
            <div className="sticky top-4">
              <ProductFilters />
            </div>
          </aside>

          {/* Products Grid */}
          <main className="lg:col-span-3">
            {/* Results Header */}
            <div className="flex justify-between items-center mb-6">
              <div>
                <p className="text-sm text-neutral-600">
                  {isLoading ? 'Loading...' : `${products.length} products found`}
                </p>
              </div>

              {/* Sort Options - Future implementation */}
              <div className="hidden sm:block">
                <select className="border border-neutral-300 rounded-lg px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-primary-500 focus:border-primary-500">
                  <option>Sort by: Featured</option>
                  <option>Price: Low to High</option>
                  <option>Price: High to Low</option>
                  <option>Name: A to Z</option>
                  <option>Name: Z to A</option>
                </select>
              </div>
            </div>

            {/* Products Grid */}
            <ProductGrid products={products} isLoading={isLoading} />
          </main>
        </div>
      </div>
    </Layout>
  );
};