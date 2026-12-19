with topthreesalaries as (
    select d.name as Department,
        e.name as Employee, 
        e.salary as Salary,
        dense_rank() over(partition by d.id order by salary desc) as srank
        from employee as e
        join department as d on d.id = e.departmentId
)

select Department, 
    Employee,
    Salary
    from topthreesalaries
    where srank <= 3;