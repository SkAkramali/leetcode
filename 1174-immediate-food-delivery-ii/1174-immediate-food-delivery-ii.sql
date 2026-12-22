
WITH sample AS (
    SELECT
        customer_id,
        MIN(order_date) AS first_order_date
    FROM Delivery
    GROUP BY customer_id
)

SELECT
    ROUND(
        COUNT(
            CASE
                WHEN d.customer_pref_delivery_date = d.order_date
                THEN 1
            END
        ) * 100.0 / COUNT(*),
        2
    ) AS immediate_percentage

FROM Delivery AS d
JOIN sample AS s
    ON d.customer_id = s.customer_id
    AND d.order_date = s.first_order_date;
