
WITH productCount AS (
    SELECT
        sell_date,
        COUNT(DISTINCT product) AS num_sold
    FROM Activities
    GROUP BY sell_date
)

SELECT
    p.sell_date,
    p.num_sold,
    (
        SELECT GROUP_CONCAT(DISTINCT c.product ORDER BY c.product)
        FROM Activities AS c
        WHERE c.sell_date = p.sell_date
    ) AS products
FROM productCount AS p
ORDER BY p.sell_date;
