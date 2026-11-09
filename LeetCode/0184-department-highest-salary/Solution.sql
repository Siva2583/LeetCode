# Write your MySQL query statement below
select d.name as Department,e.name as Employee,e.salary as Salary
from Employee e
join Department d
on e.departmentId = d.id
join(
    select departmentId,max(salary) as maxsal
    from Employee 
    group by departmentId
) max_salary
on e.departmentId = max_salary.departmentId
and e.salary = max_salary.maxsal