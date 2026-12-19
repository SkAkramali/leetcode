WITH player_activity AS (
    SELECT
        player_id,
        event_date,
        MIN(event_date) OVER (
            PARTITION BY player_id
        ) AS first_login,

        LEAD(event_date) OVER (
            PARTITION BY player_id
            ORDER BY event_date
        ) AS next_login

    FROM Activity
),
qualified_players AS (
    SELECT DISTINCT player_id
    FROM player_activity
    WHERE event_date = first_login
      AND DATEDIFF(next_login, first_login) = 1
)
SELECT
    ROUND(
        (SELECT COUNT(*) FROM qualified_players) /
        (SELECT COUNT(DISTINCT player_id) FROM Activity),
        2
    ) AS fraction;