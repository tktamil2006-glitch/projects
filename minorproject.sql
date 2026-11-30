CREATE DATABASE shopping_management;

USE shopping_management;

CREATE TABLE products (

    product_id INT PRIMARY KEY,

    product_name VARCHAR(100) NOT NULL,

    category VARCHAR(50) NOT NULL,

    price DECIMAL(10,2) NOT NULL CHECK (price > 0),

    stock_quantity INT DEFAULT 0 CHECK (stock_quantity >= 0),

    supplier VARCHAR(100),

    created_date DATE

);

CREATE TABLE customers (

    customer_id INT PRIMARY KEY,

    customer_name VARCHAR(100) NOT NULL,

    email VARCHAR(100) UNIQUE NOT NULL,

    city VARCHAR(50),

    age INT CHECK (age >= 18),

    registration_date DATE

);

CREATE TABLE sales (

    sale_id INT PRIMARY KEY,

    customer_id INT,

    product_id INT,

    quantity INT NOT NULL CHECK (quantity > 0),

    total_amount DECIMAL(10,2) NOT NULL,

    payment_mode VARCHAR(30) DEFAULT 'UPI',

    sale_date DATE,

    FOREIGN KEY (customer_id) REFERENCES customers(customer_id),

    FOREIGN KEY (product_id) REFERENCES products(product_id)

);

SHOW DATABASES;

USE shopping_management;

SHOW TABLES;

DESCRIBE products;

DESCRIBE customers;

DESCRIBE sales;

INSERT INTO products VALUES

(1, 'Smartphone', 'Electronics', 24000.00, 15, 'Apex Tech Solutions', '2026-08-01'),

(2, 'Smartwatch', 'Electronics', 4500.00, 20, 'Apex Tech Solutions', '2026-08-02'),

(3, 'Laptop', 'Electronics', 55000.00, 8, 'Global Tech Distributors', '2026-08-03'),

(4, 'Headphones', 'Electronics', 3200.00, 12, 'SoundWave Tech', '2026-08-04'),

(5, 'Tablet', 'Electronics', 18000.00, 4, 'Global Tech Distributors', '2026-08-05'),

(6, 'Wireless Mouse', 'Accessories', 850.00, 30, 'Prime Tech Gear', '2026-08-06'),

(7, 'Mechanical Keyboard', 'Accessories', 2800.00, 14, 'Prime Tech Gear', '2026-08-07'),

(8, 'Phone Case', 'Accessories', 450.00, 40, 'Urban Styles', '2026-08-08'),

(9, 'Study Table', 'Furniture', 8500.00, 6, 'WoodCraft Interiors', '2026-08-09'),

(10, 'Office Chair', 'Furniture', 6500.00, 9, 'WoodCraft Interiors', '2026-08-10'),

(11, 'Sofa', 'Furniture', 22000.00, 3, 'Royal Home Living', '2026-08-11'),

(12, 'Denim Jacket', 'Clothing', 2400.00, 18, 'Metro Fashion', '2026-08-12'),

(13, 'Cotton T-Shirt', 'Clothing', 750.00, 35, 'Metro Fashion', '2026-08-13'),

(14, 'Microwave', 'Appliances', 9500.00, 4, 'HomeEase Appliances', '2026-08-14');

INSERT INTO products (product_id, product_name, category, price, supplier, created_date)

VALUES (15, 'Toaster', 'Appliances', 1600.00, 'HomeEase Appliances', '2026-08-15');

INSERT INTO customers VALUES

(101, 'Madhan', 'madhan@gmail.com', 'Bangalore', 24, '2026-07-01'),

(102, 'Arjun', 'arjun@gmail.com', 'Chennai', 27, '2026-07-03'),

(103, 'Ananya', 'ananya@gmail.com', 'Mysore', 22, '2026-07-05'),

(104, 'Kishore', 'kishore@gmail.com', 'Hyderabad', 29, '2026-07-07'),

(105, 'Jahnavi', 'jahnavi@gmail.com', 'Bangalore', 25, '2026-07-09'),

(106, 'Abhi', 'abhi@gmail.com', 'Chennai', 21, '2026-07-11'),

(107, 'Ganga', 'ganga@gmail.com', 'Mysore', 28, '2026-07-13'),

(108, 'Priya', 'priya@gmail.com', 'Mumbai', 32, '2026-07-15'),

(109, 'Ravi', 'ravi@gmail.com', 'Bangalore', 35, '2026-07-17'),

(110, 'Sneha', 'sneha@gmail.com', 'Chennai', 23, '2026-07-19'),

(111, 'Vikram', 'vikram@gmail.com', 'Pune', 31, '2026-07-21'),

(112, 'Raju', 'raju@gmail.com', 'Mysore', 26, '2026-07-23'),

(113, 'Akash', 'akash@gmail.com', 'Hyderabad', 24, '2026-07-25'),

(114, 'Divya', 'divya@gmail.com', 'Bangalore', 27, '2026-07-27');

INSERT INTO customers (customer_id, customer_name, email, city, age)

VALUES (115, 'Karthik', 'karthik@gmail.com', 'Chennai', 30);

INSERT INTO sales VALUES

(1, 101, 1, 1, 24000.00, 'UPI', '2026-09-01'),

(2, 102, 3, 1, 55000.00, 'Credit Card', '2026-09-03'),

(3, 103, 6, 4, 3400.00, 'UPI', '2026-09-06'),

(4, 101, 2, 2, 9000.00, 'Debit Card', '2026-09-08'),

(5, 104, 9, 1, 8500.00, 'Net Banking', '2026-09-10'),

(6, 105, 4, 3, 9600.00, 'UPI', '2026-09-12'),

(7, 106, 8, 5, 2250.00, 'Cash', '2026-09-15'),

(8, 107, 12, 2, 4800.00, 'UPI', '2026-09-18'),

(9, 108, 11, 1, 22000.00, 'Credit Card', '2026-09-20'),

(10, 102, 7, 2, 5600.00, 'Credit Card', '2026-09-22'),

(11, 109, 5, 2, 36000.00, 'Credit Card', '2026-09-25'),

(12, 110, 13, 6, 4500.00, 'UPI', '2026-09-28'),

(13, 103, 2, 2, 9000.00, 'UPI', '2026-10-02'),

(14, 111, 10, 2, 13000.00, 'Debit Card', '2026-10-05'),

(15, 112, 6, 3, 2550.00, 'Cash', '2026-10-08'),

(16, 101, 3, 1, 55000.00, 'Credit Card', '2026-10-10'),

(17, 104, 4, 2, 6400.00, 'UPI', '2026-10-12'),

(18, 105, 8, 3, 1350.00, 'UPI', '2026-10-15'),

(19, 113, 1, 2, 48000.00, 'Credit Card', '2026-10-18'),

(20, 106, 7, 2, 5600.00, 'Debit Card', '2026-10-21'),

(21, 107, 2, 3, 13500.00, 'UPI', '2026-10-25'),

(22, 108, 12, 2, 4800.00, 'Credit Card', '2026-11-01'),

(23, 110, 4, 2, 6400.00, 'UPI', '2026-11-05'),

(24, 112, 13, 4, 3000.00, 'Cash', '2026-11-10');

INSERT INTO sales (sale_id, customer_id, product_id, quantity, total_amount, sale_date)

VALUES (25, 113, 6, 2, 1700.00, '2026-11-15');

SELECT * FROM products;

SELECT * FROM customers;

SELECT * FROM sales;

SELECT * FROM products;

SELECT product_name, price FROM products;

SELECT DISTINCT category FROM products;

SELECT * FROM products WHERE price > 5000;

SELECT * FROM products WHERE price < 2000;

SELECT * FROM products WHERE category = 'Electronics';

SELECT * FROM products WHERE stock_quantity < 10;

SELECT * FROM products WHERE category = 'Electronics' AND price > 10000;

SELECT * FROM products WHERE category = 'Electronics' OR category = 'Furniture';

SELECT * FROM products WHERE NOT category = 'Clothing';

SELECT * FROM products WHERE product_name LIKE 'S%';

SELECT * FROM products WHERE product_name LIKE '%e';

SELECT * FROM products WHERE product_name LIKE '%Phone%';

SELECT * FROM customers WHERE customer_name LIKE 'A%';

SELECT * FROM customers WHERE city IN ('Bangalore', 'Chennai', 'Mysore');

SELECT * FROM products WHERE price BETWEEN 1000 AND 10000;

SELECT * FROM customers WHERE age BETWEEN 20 AND 30;

SELECT * FROM products WHERE supplier LIKE '%Tech%';

SELECT * FROM products ORDER BY price ASC;

SELECT * FROM products ORDER BY price DESC;

SELECT * FROM products ORDER BY price DESC LIMIT 5;

SELECT * FROM products ORDER BY price ASC LIMIT 5;

SELECT * FROM customers ORDER BY customer_name ASC;

SELECT * FROM sales ORDER BY sale_date DESC, sale_id DESC LIMIT 10;

SELECT * FROM products ORDER BY stock_quantity ASC;

UPDATE products SET price = 52000.00 WHERE product_id = 3;

UPDATE products SET price = price * 1.10 WHERE category = 'Electronics';

UPDATE products SET stock_quantity = 25 WHERE product_id = 2;

UPDATE customers SET city = 'Bangalore' WHERE customer_id = 103;

UPDATE customers SET email = 'madhan.k@gmail.com' WHERE customer_id = 101;

UPDATE sales SET payment_mode = 'UPI' WHERE sale_id = 5;

DELETE FROM products WHERE product_id = 15;

SELECT * FROM sales WHERE customer_id = 115;

DELETE FROM customers WHERE customer_id = 115;

DELETE FROM sales WHERE sale_date < '2026-09-05';

ALTER TABLE products ADD discount_percentage DECIMAL(5,2) DEFAULT 0.00;

ALTER TABLE customers ADD mobile_number VARCHAR(15);

ALTER TABLE products MODIFY supplier VARCHAR(150);

ALTER TABLE products RENAME COLUMN created_date TO product_added_date;

ALTER TABLE products ADD product_status VARCHAR(20) DEFAULT 'Active';

ALTER TABLE products DROP COLUMN product_status;

DESCRIBE products;

DESCRIBE customers;

SELECT COUNT(*) AS total_products FROM products;

SELECT COUNT(*) AS total_customers FROM customers;

SELECT COUNT(*) AS total_sales FROM sales;

SELECT SUM(total_amount) AS total_revenue FROM sales;

SELECT AVG(price) AS average_product_price FROM products;

SELECT MAX(price) AS most_expensive_price FROM products;

SELECT MIN(price) AS cheapest_price FROM products;

SELECT MAX(total_amount) AS highest_sales_amount FROM sales;

SELECT SUM(quantity) AS total_quantity_sold FROM sales;

SELECT AVG(total_amount) AS average_sales_value FROM sales;

SELECT category, COUNT(*) AS total_products FROM products GROUP BY category;

SELECT category, AVG(price) AS average_price FROM products GROUP BY category;

SELECT category, SUM(stock_quantity) AS total_stock FROM products GROUP BY category;

SELECT p.category, SUM(s.total_amount) AS total_revenue FROM products p INNER JOIN sales s ON p.product_id = s.product_id GROUP BY p.category;

SELECT payment_mode, COUNT(*) AS transaction_count FROM sales GROUP BY payment_mode;

SELECT p.product_id, p.product_name, SUM(s.quantity) AS total_quantity_sold FROM products p INNER JOIN sales s ON p.product_id = s.product_id GROUP BY p.product_id, p.product_name;

SELECT category, COUNT(*) AS total_products FROM products GROUP BY category HAVING COUNT(*) > 3;

SELECT p.product_id, p.product_name, SUM(s.quantity) AS total_quantity_sold FROM products p INNER JOIN sales s ON p.product_id = s.product_id GROUP BY p.product_id, p.product_name HAVING SUM(s.quantity) > 5;

SELECT payment_mode, COUNT(*) AS transaction_count FROM sales GROUP BY payment_mode HAVING COUNT(*) > 5;

SELECT c.customer_name, s.sale_id, s.product_id, s.quantity, s.total_amount, s.payment_mode, s.sale_date FROM customers c INNER JOIN sales s ON c.customer_id = s.customer_id;

SELECT p.product_name, s.quantity, s.sale_date FROM products p INNER JOIN sales s ON p.product_id = s.product_id;

SELECT c.customer_name, p.product_name, s.total_amount FROM sales s INNER JOIN customers c ON s.customer_id = c.customer_id INNER JOIN products p ON s.product_id = p.product_id;

SELECT c.customer_name, p.product_name FROM customers c INNER JOIN sales s ON c.customer_id = s.customer_id INNER JOIN products p ON s.product_id = p.product_id;

SELECT c.customer_id, c.customer_name, s.sale_id, s.total_amount FROM customers c LEFT JOIN sales s ON c.customer_id = s.customer_id;

SELECT p.product_id, p.product_name, s.sale_id, s.quantity FROM products p LEFT JOIN sales s ON p.product_id = s.product_id;

SELECT s.sale_id, s.total_amount, s.payment_mode, s.sale_date, c.customer_id, c.customer_name, c.city FROM sales s RIGHT JOIN customers c ON s.customer_id = c.customer_id;

SELECT c.customer_name, p.product_name, p.category, s.quantity, s.payment_mode, s.total_amount FROM sales s INNER JOIN customers c ON s.customer_id = c.customer_id INNER JOIN products p ON s.product_id = p.product_id;

SELECT product_id, product_name, category, price, stock_quantity FROM products;

SELECT product_id, product_name, category, stock_quantity FROM products WHERE stock_quantity < 10;

SELECT category, COUNT(*) AS product_count FROM products GROUP BY category;

SELECT MAX(price) AS highest_priced_product, MIN(price) AS lowest_priced_product FROM products;

SELECT customer_id, customer_name, email, city, age, registration_date FROM customers;

SELECT s.sale_id, c.customer_name, p.product_name, s.quantity, s.total_amount, s.payment_mode, s.sale_date FROM sales s INNER JOIN customers c ON s.customer_id = c.customer_id INNER JOIN products p ON s.product_id = p.product_id;

SELECT SUM(total_amount) AS total_revenue_generated FROM sales;

SELECT payment_mode, COUNT(*) AS total_sales, SUM(total_amount) AS total_amount FROM sales GROUP BY payment_mode;

SELECT p.product_id, p.product_name, SUM(s.quantity) AS total_sold FROM products p INNER JOIN sales s ON p.product_id = s.product_id GROUP BY p.product_id, p.product_name ORDER BY total_sold DESC;

SELECT c.customer_id, c.customer_name, COUNT(s.sale_id) AS total_orders, SUM(s.total_amount) AS total_spent FROM customers c LEFT JOIN sales s ON c.customer_id = s.customer_id GROUP BY c.customer_id, c.customer_name;

SELECT p.product_id, p.product_name, SUM(s.total_amount) AS total_revenue FROM products p INNER JOIN sales s ON p.product_id = s.product_id GROUP BY p.product_id, p.product_name ORDER BY total_revenue DESC LIMIT 1;

SELECT c.customer_id, c.customer_name, s.total_amount AS purchase_value FROM customers c INNER JOIN sales s ON c.customer_id = s.customer_id ORDER BY s.total_amount DESC LIMIT 1;

SELECT p.product_id, p.product_name, p.category, p.price FROM products p LEFT JOIN sales s ON p.product_id = s.product_id WHERE s.sale_id IS NULL;

SELECT c.customer_id, c.customer_name, c.email, c.city FROM customers c LEFT JOIN sales s ON c.customer_id = s.customer_id WHERE s.sale_id IS NULL;

SELECT p.category, SUM(s.total_amount) AS total_revenue FROM products p INNER JOIN sales s ON p.product_id = s.product_id GROUP BY p.category ORDER BY total_revenue DESC LIMIT 1;

SELECT product_id, product_name, category, stock_quantity FROM products WHERE stock_quantity < 5;

SELECT payment_mode, SUM(total_amount) AS total_revenue FROM sales GROUP BY payment_mode;

SELECT p.product_id, p.product_name, SUM(s.quantity) AS total_quantity_sold FROM products p INNER JOIN sales s ON p.product_id = s.product_id GROUP BY p.product_id, p.product_name ORDER BY total_quantity_sold DESC LIMIT 5;

SELECT c.customer_id, c.customer_name, COUNT(DISTINCT s.product_id) AS distinct_products FROM customers c INNER JOIN sales s ON c.customer_id = s.customer_id GROUP BY c.customer_id, c.customer_name HAVING COUNT(DISTINCT s.product_id) > 1;

SELECT DATE_FORMAT(sale_date, '%Y-%m') AS sales_month, COUNT(sale_id) AS total_transactions, SUM(quantity) AS total_units_sold, SUM(total_amount) AS monthly_revenue FROM sales GROUP BY DATE_FORMAT(sale_date, '%Y-%m') ORDER BY sales_month ASC;

