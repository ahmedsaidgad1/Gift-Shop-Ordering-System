CREATE INDEX IF NOT EXISTS idx_orders_customer_status
ON orders (customer_id, order_status);

CREATE INDEX IF NOT EXISTS idx_gift_category_price
ON gift (category_id, price);