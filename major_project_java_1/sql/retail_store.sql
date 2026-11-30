DROP DATABASE IF EXISTS retail_store;
CREATE DATABASE retail_store;
USE retail_store;

-- Table 1: products
CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    price DOUBLE NOT NULL CHECK (price > 0),
    stock_quantity INT NOT NULL DEFAULT 0 CHECK (stock_quantity >= 0),
    supplier VARCHAR(100) NOT NULL
);

-- Table 2: customers
CREATE TABLE customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE,
    city VARCHAR(50) NOT NULL
);

-- Table 3: sales
CREATE TABLE sales (
    sale_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    sale_date DATE NOT NULL,
    total_amount DOUBLE NOT NULL CHECK (total_amount >= 0),
    payment_mode VARCHAR(30) NOT NULL DEFAULT 'Cash' CHECK (payment_mode IN ('Cash', 'UPI', 'Card')),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

-- Table 4: sale_items
CREATE TABLE sale_items (
    sale_item_id INT PRIMARY KEY AUTO_INCREMENT,
    sale_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL CHECK (quantity > 0),
    price DOUBLE NOT NULL CHECK (price > 0),
    subtotal DOUBLE NOT NULL CHECK (subtotal >= 0),
    FOREIGN KEY (sale_id) REFERENCES sales(sale_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

-- Table 5: stock_history
CREATE TABLE stock_history (
    history_id INT PRIMARY KEY AUTO_INCREMENT,
    product_id INT NOT NULL,
    change_type VARCHAR(30) NOT NULL CHECK (change_type IN ('STOCK_IN', 'SALE')),
    quantity INT NOT NULL CHECK (quantity > 0),
    change_date DATE NOT NULL,
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

-- Insert 20 Products
INSERT INTO products (product_name, category, price, stock_quantity, supplier) VALUES
('Wireless Mouse', 'Electronics', 750.00, 35, 'LogiTech Distributors'),
('Mechanical Keyboard', 'Electronics', 2400.00, 18, 'RedDragon India'),
('USB-C Fast Charger', 'Electronics', 1100.00, 8, 'Anker Supplies'),
('Bluetooth Earbuds', 'Electronics', 1999.00, 22, 'Boat Lifestyle'),
('LED Smart Bulb 9W', 'Electronics', 350.00, 50, 'Philips Lighting'),
('Basmati Rice 5kg', 'Groceries', 620.00, 40, 'India Gate Foods'),
('Sunflower Cooking Oil 1L', 'Groceries', 145.00, 60, 'Fortune Agro'),
('Organic Honey 500g', 'Groceries', 320.00, 7, 'Dabur India'),
('Almonds 500g', 'Groceries', 480.00, 25, 'Nutraj Traders'),
('Green Tea Bags (25s)', 'Groceries', 180.00, 30, 'Tetley Beverages'),
('Stainless Steel Water Bottle', 'Household', 450.00, 28, 'Milton Homeware'),
('Non-Stick Frying Pan', 'Household', 890.00, 6, 'Prestige Kitchens'),
('Microfiber Floor Mop', 'Household', 650.00, 15, 'Gala Cleaning'),
('Laundry Detergent 2kg', 'Household', 390.00, 45, 'Surf Excel Corp'),
('Airtight Storage Container Set', 'Household', 520.00, 20, 'Tupperware Supplies'),
('Men Cotton Casual Shirt', 'Clothing', 1250.00, 16, 'Allen Solly Retail'),
('Women Denim Jeans', 'Clothing', 1850.00, 9, 'Levis Apparel'),
('Unisex Sports Socks (3 Pair)', 'Clothing', 299.00, 55, 'Jockey India'),
('Winter Fleece Hoodie', 'Clothing', 1600.00, 12, 'Puma Apparels'),
('Classic Leather Belt', 'Clothing', 799.00, 5, 'Woodland Accessories');

-- Insert 10 Customers
INSERT INTO customers (customer_name, phone, email, city) VALUES
('Arjun Reddy', '9848011101', 'arjun.reddy@gmail.com', 'Hyderabad'),
('Priya Sharma', '9848011102', 'priya.sharma@gmail.com', 'Bangalore'),
('Karthik Nair', '9848011103', 'karthik.nair@gmail.com', 'Chennai'),
('Sneha Verma', '9848011104', 'sneha.verma@gmail.com', 'Pune'),
('Rahul Mehta', '9848011105', 'rahul.mehta@gmail.com', 'Mumbai'),
('Divya Krishnan', '9848011106', 'divya.k@gmail.com', 'Bangalore'),
('Vikram Singh', '9848011107', 'vikram.singh@gmail.com', 'Delhi'),
('Ananya Rao', '9848011108', 'ananya.rao@gmail.com', 'Hyderabad'),
('Rohan Das', '9848011109', 'rohan.das@gmail.com', 'Kolkata'),
('Meera Joshi', '9848011110', 'meera.joshi@gmail.com', 'Chennai');

-- Insert 30 Sales Records
INSERT INTO sales (customer_id, sale_date, total_amount, payment_mode) VALUES
(1, '2026-10-01', 1500.00, 'UPI'),
(2, '2026-10-02', 2400.00, 'Card'),
(3, '2026-10-03', 1240.00, 'Cash'),
(4, '2026-10-04', 1999.00, 'UPI'),
(5, '2026-10-05', 1050.00, 'Cash'),
(6, '2026-10-06', 1100.00, 'UPI'),
(7, '2026-10-07', 890.00, 'Card'),
(8, '2026-10-08', 1250.00, 'UPI'),
(9, '2026-10-09', 1850.00, 'Card'),
(10, '2026-10-10', 960.00, 'Cash'),
(1, '2026-10-12', 1600.00, 'Card'),
(2, '2026-10-14', 900.00, 'UPI'),
(3, '2026-10-15', 799.00, 'Cash'),
(4, '2026-10-16', 1300.00, 'UPI'),
(5, '2026-10-18', 780.00, 'Cash'),
(6, '2026-10-20', 1040.00, 'UPI'),
(7, '2026-10-22', 2400.00, 'Card'),
(8, '2026-10-24', 598.00, 'Cash'),
(9, '2026-10-26', 640.00, 'UPI'),
(10, '2026-10-28', 435.00, 'Cash'),
(1, '2026-11-01', 1999.00, 'UPI'),
(2, '2026-11-03', 1250.00, 'Card'),
(3, '2026-11-05', 1850.00, 'UPI'),
(4, '2026-11-07', 750.00, 'Cash'),
(5, '2026-11-09', 1100.00, 'Card'),
(6, '2026-11-12', 890.00, 'UPI'),
(7, '2026-11-15', 1600.00, 'Card'),
(8, '2026-11-18', 620.00, 'Cash'),
(9, '2026-11-21', 540.00, 'UPI'),
(10, '2026-11-25', 900.00, 'UPI');

-- Insert Corresponding Sale Items
INSERT INTO sale_items (sale_id, product_id, quantity, price, subtotal) VALUES
(1, 1, 2, 750.00, 1500.00),
(2, 2, 1, 2400.00, 2400.00),
(3, 6, 2, 620.00, 1240.00),
(4, 4, 1, 1999.00, 1999.00),
(5, 5, 3, 350.00, 1050.00),
(6, 3, 1, 1100.00, 1100.00),
(7, 12, 1, 890.00, 890.00),
(8, 16, 1, 1250.00, 1250.00),
(9, 17, 1, 1850.00, 1850.00),
(10, 9, 2, 480.00, 960.00),
(11, 19, 1, 1600.00, 1600.00),
(12, 11, 2, 450.00, 900.00),
(13, 20, 1, 799.00, 799.00),
(14, 13, 2, 650.00, 1300.00),
(15, 14, 2, 390.00, 780.00),
(16, 15, 2, 520.00, 1040.00),
(17, 2, 1, 2400.00, 2400.00),
(18, 18, 2, 299.00, 598.00),
(19, 8, 2, 320.00, 640.00),
(20, 7, 3, 145.00, 435.00),
(21, 4, 1, 1999.00, 1999.00),
(22, 16, 1, 1250.00, 1250.00),
(23, 17, 1, 1850.00, 1850.00),
(24, 1, 1, 750.00, 750.00),
(25, 3, 1, 1100.00, 1100.00),
(26, 12, 1, 890.00, 890.00),
(27, 19, 1, 1600.00, 1600.00),
(28, 6, 1, 620.00, 620.00),
(29, 10, 3, 180.00, 540.00),
(30, 11, 2, 450.00, 900.00);

-- Insert Stock History (Initial Stock-In + Sales Deductions)
INSERT INTO stock_history (product_id, change_type, quantity, change_date) VALUES
(1, 'STOCK_IN', 38, '2026-09-25'),
(2, 'STOCK_IN', 20, '2026-09-25'),
(3, 'STOCK_IN', 10, '2026-09-25'),
(4, 'STOCK_IN', 24, '2026-09-25'),
(5, 'STOCK_IN', 53, '2026-09-25'),
(1, 'SALE', 2, '2026-10-01'),
(2, 'SALE', 1, '2026-10-02'),
(6, 'SALE', 2, '2026-10-03'),
(4, 'SALE', 1, '2026-10-04'),
(5, 'SALE', 3, '2026-10-05'),
(3, 'SALE', 1, '2026-10-06'),
(12, 'SALE', 1, '2026-10-07'),
(16, 'SALE', 1, '2026-10-08'),
(17, 'SALE', 1, '2026-10-09'),
(9, 'SALE', 2, '2026-10-10'),
(19, 'SALE', 1, '2026-10-12'),
(11, 'SALE', 2, '2026-10-14'),
(20, 'SALE', 1, '2026-10-15'),
(13, 'SALE', 2, '2026-10-16'),
(14, 'SALE', 2, '2026-10-18'),
(15, 'SALE', 2, '2026-10-20'),
(2, 'SALE', 1, '2026-10-22'),
(18, 'SALE', 2, '2026-10-24'),
(8, 'SALE', 2, '2026-10-26'),
(7, 'SALE', 3, '2026-10-28'),
(4, 'SALE', 1, '2026-11-01'),
(16, 'SALE', 1, '2026-11-03'),
(17, 'SALE', 1, '2026-11-05'),
(1, 'SALE', 1, '2026-11-07'),
(3, 'SALE', 1, '2026-11-09'),
(12, 'SALE', 1, '2026-11-12'),
(19, 'SALE', 1, '2026-11-15'),
(6, 'SALE', 1, '2026-11-18'),
(10, 'SALE', 3, '2026-11-21'),
(11, 'SALE', 2, '2026-11-25');