ALTER TABLE orders ADD COLUMN delivery_notes VARCHAR(255);
ALTER TABLE gift ADD COLUMN sku_code VARCHAR(30);

CREATE INDEX idx_orders_customer_status ON orders(customer_id, status);
CREATE INDEX idx_gift_category ON gift(category_id);

CREATE OR REPLACE VIEW vw_order_summary AS
SELECT 
    o.order_id,
    c.first_name || ' ' || c.last_name AS customer_name,
    c.email,
    o.order_date,
    o.status AS order_status,
    o.total_amount,
    o.delivery_notes,
    p.payment_method,
    p.payment_status,
    d.delivery_status
FROM orders o
JOIN customer c ON o.customer_id = c.customer_id
LEFT JOIN payment p ON o.order_id = p.order_id
LEFT JOIN delivery d ON o.order_id = d.order_id;

CREATE MATERIALIZED VIEW mv_category_sales_report AS
SELECT 
    cat.category_id,
    cat.category_name,
    COUNT(DISTINCT o.order_id) AS total_orders,
    COALESCE(SUM(oi.quantity), 0) AS total_units_sold,
    COALESCE(SUM(oi.quantity * oi.unit_price), 0.00) AS total_revenue
FROM category cat
LEFT JOIN gift g ON cat.category_id = g.category_id
LEFT JOIN order_item oi ON g.gift_id = oi.gift_id
LEFT JOIN orders o ON oi.order_id = o.order_id AND o.status <> 'cancelled'
GROUP BY cat.category_id, cat.category_name;

CREATE OR REPLACE FUNCTION calculate_order_total(p_order_id INT)
RETURNS NUMERIC(10, 2)
LANGUAGE plpgsql
AS $$
DECLARE
    v_total NUMERIC(10, 2);
BEGIN
    SELECT COALESCE(SUM((oi.quantity * oi.unit_price) + COALESCE(cust.extra_cost, 0)), 0.00)
    INTO v_total
    FROM order_item oi
    LEFT JOIN customization cust ON oi.order_item_id = cust.order_item_id
    WHERE oi.order_id = p_order_id;

    RETURN v_total;
END;
$$;

CREATE OR REPLACE PROCEDURE sp_confirm_order(p_order_id INT)
LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE orders
    SET status = 'confirmed',
        total_amount = calculate_order_total(p_order_id)
    WHERE order_id = p_order_id;

    UPDATE gift g
    SET stock_quantity = g.stock_quantity - oi.quantity
    FROM order_item oi
    WHERE oi.order_id = p_order_id
      AND oi.gift_id = g.gift_id;
END;
$$;