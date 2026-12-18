select un.unique_id, n.name from employees as n
    left join employeeuni as un on un.id = n.id;