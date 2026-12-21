WITH confirmedcount AS (
    SELECT
        c.user_id,
        COUNT(*) AS confirmed
    FROM confirmations AS c
    WHERE c.action = 'confirmed'
    GROUP BY c.user_id
),

sample AS (
    SELECT
        user_id,
        COUNT(*) AS total
    FROM confirmations
    GROUP BY user_id
)

SELECT
    s.user_id,
    ROUND(
        COALESCE(c.confirmed, 0) / COALESCE(t.total, 1),
        2
    ) AS confirmation_rate
FROM signups AS s
LEFT JOIN confirmedcount AS c
    ON s.user_id = c.user_id
LEFT JOIN sample AS t
    ON s.user_id = t.user_id;