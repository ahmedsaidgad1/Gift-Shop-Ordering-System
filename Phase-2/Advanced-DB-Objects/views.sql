-- 1. Standard View: Simplifies complex multi-table joins for complete order details
CREATE OR REPLACE VIEW vw_order_full_details AS
SELECT 
    o.order_id,
    o.order_date,
    o.order_status,
    c.first_name || ' ' || c.last_name AS customer_name,
    c.email AS customer_email,
    c.city AS customer_city,
    cp.coupon_code,
    p.payment_method,
    p.payment_status,
    d.delivery_status,
    d.tracking_number,
    calculate_order_total(o.order_id) AS final_order_total
FROM orders o
JOIN customer c ON o.customer_id = c.customer_id
LEFT JOIN coupon cp ON o.coupon_id = cp.coupon_id
LEFT JOIN payment p ON o.order_id = p.order_id
LEFT JOIN delivery d ON o.order_id = d.order_id;

-- 2. Materialized View: Aggregates sales and revenue reporting data per gift category
DROP MATERIALIZED VIEW IF EXISTS mv_category_sales_report;

CREATE MATERIALIZED VIEW mv_category_sales_report AS
SELECT 
    cat.category_id,
    cat.category_name,
    COUNT(DISTINCT g.gift_id) AS total_gifts_in_category,
    COALESCE(SUM(oi.quantity), 0) AS total_units_sold,
    COALESCE(SUM(oi.unit_price * oi.quantity), 0.00) AS total_gross_revenue
FROM category cat
LEFT JOIN gift g ON cat.category_id = g.category_id
LEFT JOIN order_item oi ON g.gift_id = oi.gift_id
GROUP BY cat.category_id, cat.category_name
ORDER BY total_gross_revenue DESC;