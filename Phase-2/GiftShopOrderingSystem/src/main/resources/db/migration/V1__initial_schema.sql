CREATE TABLE category (
    category_id SERIAL PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT
);

CREATE TABLE customer (
    customer_id SERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    street VARCHAR(150),
    city VARCHAR(50),
    postal_code VARCHAR(20),
    registration_date DATE DEFAULT CURRENT_DATE
);

CREATE TABLE customer_phone (
    customer_id INT NOT NULL REFERENCES customer(customer_id) ON DELETE CASCADE,
    phone_number VARCHAR(20) NOT NULL,
    PRIMARY KEY (customer_id, phone_number)
);

CREATE TABLE gift (
    gift_id SERIAL PRIMARY KEY,
    gift_name VARCHAR(100) NOT NULL,
    description TEXT,
    price NUMERIC(10, 2) NOT NULL CHECK (price > 0),
    stock_quantity INT NOT NULL DEFAULT 0 CHECK (stock_quantity >= 0),
    is_customizable BOOLEAN DEFAULT FALSE,
    category_id INT NOT NULL REFERENCES category(category_id) ON DELETE RESTRICT
);

CREATE TABLE coupon (
    coupon_id SERIAL PRIMARY KEY,
    coupon_code VARCHAR(50) NOT NULL UNIQUE,
    discount_type VARCHAR(20) NOT NULL CHECK (discount_type IN ('percentage', 'fixed')),
    discount_value NUMERIC(10, 2) NOT NULL CHECK (discount_value > 0),
    minimum_order_amount NUMERIC(10, 2) DEFAULT 0,
    start_date DATE NOT NULL,
    expiry_date DATE NOT NULL,
    usage_limit INT DEFAULT 100
);

CREATE TABLE orders (
    order_id SERIAL PRIMARY KEY,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(30) NOT NULL DEFAULT 'pending',
    total_amount NUMERIC(10, 2) DEFAULT 0.00,
    customer_id INT NOT NULL REFERENCES customer(customer_id) ON DELETE RESTRICT,
    coupon_id INT REFERENCES coupon(coupon_id) ON DELETE SET NULL
);

CREATE TABLE order_item (
    order_item_id SERIAL PRIMARY KEY,
    quantity INT NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(10, 2) NOT NULL,
    order_id INT NOT NULL REFERENCES orders(order_id) ON DELETE CASCADE,
    gift_id INT NOT NULL REFERENCES gift(gift_id) ON DELETE RESTRICT
);

CREATE TABLE customization (
    customization_id SERIAL PRIMARY KEY,
    custom_message VARCHAR(255),
    wrapping_style VARCHAR(50),
    extra_cost NUMERIC(10, 2) DEFAULT 0.00,
    order_item_id INT NOT NULL UNIQUE REFERENCES order_item(order_item_id) ON DELETE CASCADE
);

CREATE TABLE payment (
    payment_id SERIAL PRIMARY KEY,
    payment_method VARCHAR(50) NOT NULL,
    payment_status VARCHAR(30) NOT NULL DEFAULT 'pending',
    payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    amount_paid NUMERIC(10, 2) NOT NULL,
    order_id INT NOT NULL UNIQUE REFERENCES orders(order_id) ON DELETE CASCADE
);

CREATE TABLE delivery (
    delivery_id SERIAL PRIMARY KEY,
    delivery_address VARCHAR(255) NOT NULL,
    delivery_status VARCHAR(30) NOT NULL DEFAULT 'preparing',
    estimated_date DATE,
    delivered_date DATE,
    order_id INT NOT NULL UNIQUE REFERENCES orders(order_id) ON DELETE CASCADE
);