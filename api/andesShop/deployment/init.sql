-- Database initialization script for PostgreSQL

-- Create additional indexes for performance
CREATE INDEX IF NOT EXISTS idx_users_email ON users(email);
CREATE INDEX IF NOT EXISTS idx_users_username ON users(username);
CREATE INDEX IF NOT EXISTS idx_users_active ON users(active);

CREATE INDEX IF NOT EXISTS idx_products_name ON products(name);
CREATE INDEX IF NOT EXISTS idx_products_category ON products(category);
CREATE INDEX IF NOT EXISTS idx_products_price ON products(price);
CREATE INDEX IF NOT EXISTS idx_products_active ON products(active);

CREATE INDEX IF NOT EXISTS idx_orders_customer_id ON orders(customer_id);
CREATE INDEX IF NOT EXISTS idx_orders_status ON orders(status);
CREATE INDEX IF NOT EXISTS idx_orders_created_at ON orders(created_at);

CREATE INDEX IF NOT EXISTS idx_order_items_order_id ON order_items(order_id);
CREATE INDEX IF NOT EXISTS idx_order_items_product_id ON order_items(product_id);

-- Insert sample data for development
INSERT INTO users (id, username, email, password_hash, role, user_type, active, created_at, updated_at) 
VALUES 
    ('550e8400-e29b-41d4-a716-446655440000', 'admin', 'admin@ecommerce.com', '$2a$10$dummy.hash.for.development', 'ADMIN', 'ADMIN', true, NOW(), NOW()),
    ('550e8400-e29b-41d4-a716-446655440001', 'customer1', 'customer1@test.com', '$2a$10$dummy.hash.for.development', 'CUSTOMER', 'CUSTOMER', true, NOW(), NOW()),
    ('550e8400-e29b-41d4-a716-446655440002', 'customer2', 'customer2@test.com', '$2a$10$dummy.hash.for.development', 'CUSTOMER', 'CUSTOMER', true, NOW(), NOW())
ON CONFLICT (id) DO NOTHING;

-- Insert admin permissions
INSERT INTO admin_permissions (admin_id, permission)
VALUES 
    ('550e8400-e29b-41d4-a716-446655440000', 'MANAGE_PRODUCTS'),
    ('550e8400-e29b-41d4-a716-446655440000', 'MANAGE_USERS'),
    ('550e8400-e29b-41d4-a716-446655440000', 'VIEW_ORDERS'),
    ('550e8400-e29b-41d4-a716-446655440000', 'MANAGE_ORDERS')
ON CONFLICT DO NOTHING;

-- Insert sample products
INSERT INTO products (id, name, description, price, currency, category, stock_quantity, active, created_at, updated_at)
VALUES
    ('660e8400-e29b-41d4-a716-446655440000', 'Laptop Dell XPS 13', 'High-performance ultrabook with Intel i7 processor', 1299.99, 'USD', 'ELECTRONICS', 10, true, NOW(), NOW()),
    ('660e8400-e29b-41d4-a716-446655440001', 'iPhone 15 Pro', 'Latest Apple smartphone with advanced camera system', 999.99, 'USD', 'ELECTRONICS', 25, true, NOW(), NOW()),
    ('660e8400-e29b-41d4-a716-446655440002', 'Nike Air Max 270', 'Comfortable running shoes with Air Max technology', 129.99, 'USD', 'SPORTS', 50, true, NOW(), NOW()),
    ('660e8400-e29b-41d4-a716-446655440003', 'Levi''s 501 Jeans', 'Classic straight-fit denim jeans', 59.99, 'USD', 'CLOTHING', 100, true, NOW(), NOW()),
    ('660e8400-e29b-41d4-a716-446655440004', 'The Clean Code Book', 'Essential reading for software developers', 45.99, 'USD', 'BOOKS', 30, true, NOW(), NOW())
ON CONFLICT (id) DO NOTHING;