WITH sample AS (
    SELECT
        e.machine_id,
        s.timestamp - e.timestamp AS times
    FROM Activity e
    JOIN Activity s
        ON e.machine_id = s.machine_id
        AND e.process_id = s.process_id
    WHERE e.activity_type = 'start'
      AND s.activity_type = 'end'
)
SELECT
    machine_id,
    ROUND(AVG(times), 3) AS processing_time
FROM sample
GROUP BY machine_id;