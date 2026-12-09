# Write your MySQL query statement below
select e.unique_id, emp.name from Employees emp LEFT Join EmployeeUNI e on emp.id = e.id;