-- Tạo bảng Product
CREATE TABLE products (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    price DECIMAL(10,2) NOT NULL
);

-- Tạo bảng Customer
CREATE TABLE customers (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL
);

-- Tạo bảng Order
CREATE TABLE orders (
    id SERIAL PRIMARY KEY,
    customer_id INT REFERENCES customers(id) ON DELETE CASCADE,
    order_date DATE NOT NULL DEFAULT CURRENT_DATE,
    total_amount DECIMAL(10,2) NOT NULL
);

-- Insert dữ liệu mẫu
INSERT INTO products (name, price) VALUES 
('Laptop Dell', 15000000),
('Chuột không dây', 450000),
('Bàn phím cơ', 1200000);

INSERT INTO customers (name, email) VALUES 
('Nguyễn Văn A', 'vana@gmail.com'),
('Trần Thị B', 'thib@gmail.com');

-- Kiểm tra bảng orders
SELECT * FROM orders;

-- Kiểm tra bảng customers
SELECT * FROM customers;

-- Kiểm tra bảng products
SELECT * FROM products;