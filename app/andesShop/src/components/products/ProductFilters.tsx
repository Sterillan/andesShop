import React, { useState, useEffect } from 'react';
import { useAppDispatch, useAppSelector } from '../../hooks/redux';
import { setFilters, clearFilters, fetchCategories } from '../../store/productsSlice';
import { ProductSearchFilters } from '../../types';
import { MESSAGES } from '../../constants/messages';

export const ProductFilters: React.FC = () => {
  const dispatch = useAppDispatch();
  const { categories, filters } = useAppSelector((state) => state.products);

  const [localFilters, setLocalFilters] = useState<ProductSearchFilters>({
    name: '',
    category: undefined,
    minPrice: undefined,
    maxPrice: undefined,
    currency: 'USD',
  });

  useEffect(() => {
    dispatch(fetchCategories());
  }, [dispatch]);

  useEffect(() => {
    setLocalFilters(filters);
  }, [filters]);

  const handleInputChange = (field: keyof ProductSearchFilters, value: any) => {
    setLocalFilters(prev => ({
      ...prev,
      [field]: value === '' ? undefined : value,
    }));
  };

  const handleApplyFilters = () => {
    const cleanFilters = Object.fromEntries(
      Object.entries(localFilters).filter(([_, value]) => value !== undefined && value !== '')
    );
    dispatch(setFilters(cleanFilters));
  };

  const handleClearFilters = () => {
    setLocalFilters({
      name: '',
      category: undefined,
      minPrice: undefined,
      maxPrice: undefined,
      currency: 'USD',
    });
    dispatch(clearFilters());
  };

  return (
    <div className="bg-white rounded-xl shadow-sm border border-neutral-200 p-6">
      <h3 className="text-lg font-semibold text-neutral-900 mb-4">Filters</h3>

      <div className="space-y-4">
        {/* Search by Name */}
        <div>
          <label className="block text-sm font-medium text-neutral-700 mb-2">
            Product Name
          </label>
          <input
            type="text"
            value={localFilters.name || ''}
            onChange={(e) => handleInputChange('name', e.target.value)}
            placeholder={MESSAGES.PRODUCTS.SEARCH_PLACEHOLDER}
            className="w-full px-3 py-2 border border-neutral-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
          />
        </div>

        {/* Category Filter */}
        <div>
          <label className="block text-sm font-medium text-neutral-700 mb-2">
            Category
          </label>
          <select
            value={localFilters.category || ''}
            onChange={(e) => handleInputChange('category', e.target.value)}
            className="w-full px-3 py-2 border border-neutral-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
          >
            <option value="">All Categories</option>
            {categories.map((category) => (
              <option key={category} value={category}>
                {category.replace('_', ' ')}
              </option>
            ))}
          </select>
        </div>

        {/* Price Range */}
        <div>
          <label className="block text-sm font-medium text-neutral-700 mb-2">
            Price Range
          </label>
          <div className="grid grid-cols-2 gap-3">
            <div>
              <input
                type="number"
                value={localFilters.minPrice || ''}
                onChange={(e) => handleInputChange('minPrice', parseFloat(e.target.value))}
                placeholder="Min Price"
                min="0"
                step="0.01"
                className="w-full px-3 py-2 border border-neutral-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
              />
            </div>
            <div>
              <input
                type="number"
                value={localFilters.maxPrice || ''}
                onChange={(e) => handleInputChange('maxPrice', parseFloat(e.target.value))}
                placeholder="Max Price"
                min="0"
                step="0.01"
                className="w-full px-3 py-2 border border-neutral-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
              />
            </div>
          </div>
        </div>

        {/* Currency */}
        <div>
          <label className="block text-sm font-medium text-neutral-700 mb-2">
            Currency
          </label>
          <select
            value={localFilters.currency || 'USD'}
            onChange={(e) => handleInputChange('currency', e.target.value)}
            className="w-full px-3 py-2 border border-neutral-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
          >
            <option value="USD">USD ($)</option>
            <option value="EUR">EUR (€)</option>
            <option value="GBP">GBP (£)</option>
            <option value="COP">COP ($)</option>
          </select>
        </div>

        {/* Action Buttons */}
        <div className="flex space-x-3 pt-4">
          <button
            onClick={handleApplyFilters}
            className="flex-1 bg-primary-600 hover:bg-primary-700 text-white font-medium py-2 px-4 rounded-lg transition-colors"
          >
            {MESSAGES.BUTTONS.APPLY_FILTERS}
          </button>
          <button
            onClick={handleClearFilters}
            className="flex-1 bg-neutral-200 hover:bg-neutral-300 text-neutral-700 font-medium py-2 px-4 rounded-lg transition-colors"
          >
            {MESSAGES.BUTTONS.CLEAR_FILTERS}
          </button>
        </div>
      </div>
    </div>
  );
};