WITH sales AS (
    SELECT
        j.product_id,
        j.units * e.price AS total,
        j.units
    FROM UnitsSold AS j
    JOIN Prices AS e
        ON e.product_id = j.product_id
        AND j.purchase_date BETWEEN e.start_date AND e.end_date
)
SELECT
    e.product_id,
    COALESCE(
        ROUND(SUM(s.total) / NULLIF(SUM(s.units), 0), 2),
        0
    ) AS average_price
FROM Prices AS e
LEFT JOIN sales AS s
    ON e.product_id = s.product_id
GROUP BY e.product_id;