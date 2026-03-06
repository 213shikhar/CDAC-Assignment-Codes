select *, d.department_name from employees inner join departments d;

select e.employee_id, e.first_name, 
e.last_name, d.department_name 
from employees e 
inner join departments d 
where d.department_name = 'IT';

select d.department_name, e.employee_id 
from departments d 
left join employees e 
on (e.department_id = d.department_id);

select e.employee_id from employees e 
left join departments d 
on(e.department_id = d.department_id) 
where d.department_id is null;

select max(e.salary), d.department_id
from employees e 
inner join departments d 
on (e.department_id = d.department_id) 
where e.salary < 
(select max(e.salary) 
from employees e) 
group by d.department_id;

select count(employee_id) 
as numEmployee, d.department_name 
from employees e inner join departments d 
on(e.department_id = d.department_id)
group by d.department_name;

select distinct d.department_name, 
count(e.employee_id)
from departments d 
inner join employees e 
on(d.department_id = e.department_id) where e.employee_id=null
group by d.department_name;

select e.employee_id, e.salary,
d.department_name 
from employees e
inner join departments d 
on (e.department_id = d.department_id) 
where salary > (select avg(e.salary) 
from employees e inner join departments d 
on (e.department_id = d.department_id));

select d.department_name, 
avg(e.salary) 
from employees e 
inner join departments d 
on(d.department_id = e.department_id) 
group by d.department_name;

select * from dependents;
select * from employees;
select * from departments;

select d.department_id, 
d.department_name, 
e.first_name as managerName from departments d 
inner join employees e 
on (d.department_id = e.department_id) 
where e.employee_id in 
(select distinct manager_id 
from employees where manager_id 
is not null);

select d.department_name, 
concat(e.first_name, " ", e.last_name) 
as managerName, e.manager_id, l.city 
from departments d left join employees e 
on (d.department_id = e.department_id) 
left join locations l on (d.location_id=l.location_id) 
where e.employee_id in 
(select distinct employee_id from employees 
where manager_id is not null);

SELECT DISTINCT d.department_name,
       m.first_name,
       m.last_name,
       m.hire_date,
       m.salary
FROM employees m
JOIN employees e
  ON m.employee_id = e.manager_id         
JOIN departments d
  ON m.department_id = d.department_id
WHERE TIMESTAMPDIFF(YEAR, m.hire_date, CURDATE()) > 15;

SELECT j.job_title,
       AVG(e.salary) AS avg_salary
FROM employees e
JOIN jobs j
  ON e.job_id = j.job_id
GROUP BY j.job_title;