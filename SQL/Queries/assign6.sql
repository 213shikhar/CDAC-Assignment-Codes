-- select * from 
SELECT first_name, last_name, salary, department_id, job_id
FROM employees
WHERE job_id = (
    SELECT job_id FROM employees WHERE employee_id = 203
);

SELECT first_name, last_name, salary, department_id
FROM employees
WHERE salary IN (
    SELECT MIN(salary) FROM employees GROUP BY department_id
);

SELECT employee_id, 
first_name, last_name
FROM employees
WHERE salary >
(SELECT AVG(salary) FROM employees);

SELECT e.first_name, e.last_name, e.employee_id, e.salary
FROM employees e
JOIN employees m ON e.manager_id = m.employee_id
WHERE m.first_name = 'Pataballa';

SELECT e.department_id, e.first_name, 
e.last_name, e.job_id, d.department_name
FROM employees e
INNER JOIN departments d ON e.department_id = d.department_id
WHERE d.department_name = 'Finance';

SELECT * FROM employees WHERE salary = 3000 AND manager_id = 121;
select * from employees;

SELECT * FROM employees WHERE employee_id IN (134, 159, 183);

SELECT * FROM employees WHERE salary BETWEEN 1000 AND 3000;

SELECT * FROM employees WHERE salary BETWEEN (SELECT MIN(salary) FROM employees) AND 5000;
use cdac;

select employee_id, last_name, department_id, manager_id 
from employees where department_id not in 
(select department_id 
from employees 
where manager_id between 100 and 200);

select department_id from employees where manager_id between 100 and 200;

SELECT *
FROM employees
WHERE department_id NOT IN (
    SELECT DISTINCT department_id
    FROM employees
    WHERE manager_id BETWEEN 100 AND 200
);

select *from employees where salary = (select max(salary) from employees where salary < (select max(salary) from employees));

select first_name, last_name, hire_date from employees
where department_id in
(select department_id 
from employees 
where first_name='Neena') 
and first_name <> 'Neena';


select first_name, employee_id from employees where first_name like '%T%';

select employee_id, first_name, last_name 
from employees 
where department_id in 
(select department_id from employees 
where first_name like '%T%');

select employee_id, first_name, last_name, salary 
from employees where salary > (select avg(salary) 
from employees) 
and department_id in (select department_id 
from employees where first_name like '%J%');
select * from jobs;

select * from locations;
select * from departments;
select e.employee_id, e.first_name, e.last_name, j.job_title from employees e inner join jobs j on (e.job_id = j.job_id);

select e.employee_id, e.first_name,
e.last_name, j.job_title 
from employees e inner join departments d 
on (e.department_id = d.department_id) 
inner join locations l on (d.location_id = l.location_id) 
inner join jobs j on 
(e.job_id = j.job_id) where l.city='Toronto';

select department_id, avg(salary) from employees group by department_id;

select employee_id, first_name, 
last_name, salary 
from employees 
where salary > any (select avg(salary) 
from employees group by department_id);

select first_name, 
last_name, department_id 
from employees e 
where exists 
(select 1 from employees 
where salary > 3700 
and 
department_id = e.department_id);