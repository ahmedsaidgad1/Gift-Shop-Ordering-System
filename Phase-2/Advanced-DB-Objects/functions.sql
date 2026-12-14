CREATE OR REPLACE FUNCTION calculate_order_total(p_order_id INT)
RETURNS NUMERIC(10, 2)
LANGUAGE plpgsql
AS $$
DECLARE
    v_subtotal NUMERIC(10, 2) := 0;
    v_discount_amount NUMERIC(10, 2) := 0;
    v_delivery_fee NUMERIC(10, 2) := 0;
    v_discount_value NUMERIC(10, 2);
    v_discount_type VARCHAR(20);
    v_min_order NUMERIC(10, 2);
    v_total NUMERIC(10, 2);
BEGIN
    IF NOT EXISTS (SELECT 1 FROM orders WHERE order_id = p_order_id) THEN
        RAISE EXCEPTION 'Order ID % does not exist.', p_order_id;
    END IF;

    SELECT COALESCE(SUM(unit_price * quantity), 0)
    INTO v_subtotal
    FROM order_item
    WHERE order_id = p_order_id;

    SELECT c.discount_value, c.discount_type, COALESCE(c.minimum_order_amount, 0)
    INTO v_discount_value, v_discount_type, v_min_order
    FROM orders o
    LEFT JOIN coupon c ON o.coupon_id = c.coupon_id
    WHERE o.order_id = p_order_id;

    IF v_discount_value IS NOT NULL AND v_subtotal >= v_min_order THEN
        IF v_discount_type = 'percentage' THEN
            v_discount_amount := v_subtotal * (v_discount_value / 100.0);
        ELSE
            v_discount_amount := v_discount_value;
        END IF;
    END IF;

    IF v_discount_amount > v_subtotal THEN
        v_discount_amount := v_subtotal;
    END IF;

    SELECT COALESCE(delivery_fee, 0)
    INTO v_delivery_fee
    FROM delivery
    WHERE order_id = p_order_id;

    v_total := (v_subtotal - v_discount_amount) + COALESCE(v_delivery_fee, 0);

    RETURN ROUND(v_total, 2);
END;
$$;