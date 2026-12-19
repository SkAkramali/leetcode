WITH ranked AS (
    SELECT
        d.name AS Department,
        e.name AS Employee,
        e.salary AS Salary,
        DENSE_RANK() OVER (
            PARTITION BY d.id
            ORDER BY e.salary DESC
        ) AS salary_rank
    FROM employee e
    JOIN department d
        ON e.departmentId = d.id
)
SELECT Department, Employee, Salary
FROM ranked
WHERE salary_rank = 1;