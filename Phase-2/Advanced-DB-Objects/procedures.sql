CREATE OR REPLACE PROCEDURE confirm_order_and_deduct_stock(
    p_order_id INT,
    p_new_status VARCHAR(30) DEFAULT 'processing'
)
LANGUAGE plpgsql
AS $$
DECLARE
    v_current_status VARCHAR(30);
    v_insufficient_gift VARCHAR(100);
BEGIN
    IF p_new_status NOT IN ('pending', 'processing', 'shipped', 'delivered', 'cancelled') THEN
        RAISE EXCEPTION 'Invalid order status: %. Allowed values: pending, processing, shipped, delivered, cancelled.', p_new_status;
    END IF;

    SELECT order_status INTO v_current_status
    FROM orders
    WHERE order_id = p_order_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Order ID % not found.', p_order_id;
    END IF;

    IF v_current_status <> 'pending' THEN
        RAISE EXCEPTION 'Order ID % has already been processed (current status: %).', p_order_id, v_current_status;
    END IF;

    SELECT g.gift_name INTO v_insufficient_gift
    FROM order_item oi
    JOIN gift g ON oi.gift_id = g.gift_id
    WHERE oi.order_id = p_order_id
      AND g.stock_quantity < oi.quantity
    LIMIT 1;

    IF v_insufficient_gift IS NOT NULL THEN
        RAISE EXCEPTION 'Insufficient stock for gift: %', v_insufficient_gift;
    END IF;

    UPDATE gift g
    SET stock_quantity = g.stock_quantity - oi.quantity
    FROM order_item oi
    WHERE g.gift_id = oi.gift_id
      AND oi.order_id = p_order_id;

    UPDATE orders
    SET order_status = p_new_status
    WHERE order_id = p_order_id;

    RAISE NOTICE 'Order % updated to % and stock quantities deducted successfully.', p_order_id, p_new_status;
END;
$$;