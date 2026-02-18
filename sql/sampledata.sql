-- Categories 
INSERT INTO categories (name, description) VALUES 
('Electronics', 'Phones, laptops, and accessories'), 
('Clothing', 'Mens and womens apparel'), 
('Groceries', 'Daily essentials and food items'), 
('Furniture', 'Home and office furniture'); -- Products 
INSERT INTO products (product_code, name, unit_price, stock_quantity, category_id, brand) 
VALUES 
('PRD-001', 'Wireless Mouse', 599.00, 150, 1, 'Logitech'), 
('PRD-002', 'USB-C Hub', 1299.00, 80, 1, 'Anker'), 
('PRD-003', 'Cotton T-Shirt', 499.00, 300, 2, 'Jockey'), 
('PRD-004', 'Basmati Rice 5kg', 450.00, 200, 3, 'India Gate'), 
('PRD-005', 'Office Chair', 8999.00, 40, 4, 'Featherlite'); -- Customers 
INSERT INTO customers (customer_code, first_name, last_name, email, phone, city, state, 
pincode) VALUES 
('CUST-001', 'Rajesh', 'Kumar', 'rajesh@email.com', '9876543210', 'Hyderabad', 'Telangana', 
'500001'), 
('CUST-002', 'Priya', 'Sharma', 'priya@email.com', '9876543211', 'Vijayawada', 'Andhra 
Pradesh', '520001'), 
('CUST-003', 'Anil', 'Reddy', 'anil@email.com', '9876543212', 'Chennai', 'Tamil Nadu', 
'600001');
INSERT INTO orders (order_number, customer_id, status, total_amount, shipping_address, payment_mode, remarks) 
VALUES 
('ORD-001', 1, 'PENDING', 1798.00, 'Hyderabad, Telangana', 'COD', 'First order'),
('ORD-002', 2, 'PENDING', 499.00, 'Vijayawada, Andhra Pradesh', 'Card', 'Quick purchase');
INSERT INTO order_items (order_id, product_id, quantity, unit_price, line_total) 
VALUES 
(1, 1, 2, 599.00, 1198.00),
(1, 2, 1, 600.00, 600.00),
(2, 3, 1, 499.00, 499.00);