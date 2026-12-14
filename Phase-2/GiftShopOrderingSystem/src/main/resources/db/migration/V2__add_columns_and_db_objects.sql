ALTER TABLE orders ADD COLUMN delivery_notes VARCHAR(255);
ALTER TABLE gift ADD COLUMN sku_code VARCHAR(30);

CREATE INDEX idx_orders_customer_status ON orders(customer_id, status);

CREATE OR REPLACE VIEW vw_order_summary AS
SELECT 
    o.order_id, 
    c.first_name || ' ' || c.last_name AS customer_name, 
    o.status, 
    o.total_amount,
    o.delivery_notes
FROM orders o
JOIN customer c ON o.customer_id = c.customer_id;

CREATE OR REPLACE FUNCTION calculate_order_total(p_order_id INT)
RETURNS NUMERIC(10, 2)
LANGUAGE plpgsql
AS $$
DECLARE
    v_total NUMERIC(10, 2);
BEGIN
    SELECT COALESCE(SUM((oi.quantity * oi.unit_price) + COALESCE(cust.extra_cost, 0)), 0)
    INTO v_total
    FROM order_item oi
    LEFT JOIN customization cust ON oi.order_item_id = cust.order_item_id
    WHERE oi.order_id = p_order_id;

    RETURN v_total;
END;
$$;