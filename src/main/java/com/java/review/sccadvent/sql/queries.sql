--Get a list of employees who are not managers.
select e.*
from employee e
where e.manager_id is not null;

--Get a list of managers, their direct report count, and sum of direct report salary.
select e2.name,
       count(e1.employee_id) AS direct_report_count,
       sum(e1.salary) AS sum_of_direct_report_salary
from employee e1
join employee e2
on e1.manager_id = e2.employee_id
group by e2.employee_id, e2.name;

--Get a list of departments and their employee counts
select e.department, count(e.employee_id)
from employee e
group by e.department;
