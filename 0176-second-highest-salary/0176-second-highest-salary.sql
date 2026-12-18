WITH highest AS (
    SELECT MAX(salary) AS salary
    FROM employee
)
SELECT (
    SELECT MAX(salary)
    FROM employee
    WHERE salary < (SELECT salary FROM highest)
) AS SecondHighestSalary;