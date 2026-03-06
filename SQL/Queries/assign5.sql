select manager_id, min(salary) as lowSal from employess where manger_id is not null group by manager_id;

select department_id,
avg(salary) as avg_salary 
from employees
group by department_id
having count(employee_id) > 2;

select salary from employees where employee_id = 206;

select first_name, last_name, salary
from employees where salary >
(select salary from employees 
where employee_id = 206);

select job_id from employees where employee_id = 203;

select job_id, first_name, last_name, salary, department_id 
from employees where job_id in (select job_id from employees where employee_id = 203);
use cdac;
SELECT e.employee_id, e.first_name, e.last_name, e.department_id, e.hire_date
FROM employees e
WHERE e.hire_date = (
    SELECT MIN(hire_date)
    FROM employees
    WHERE department_id = e.department_id
);

SELECT manager_id, MIN(salary) AS lowest_salary
FROM employees
WHERE manager_id IS NOT NULL
GROUP BY manager_id;

