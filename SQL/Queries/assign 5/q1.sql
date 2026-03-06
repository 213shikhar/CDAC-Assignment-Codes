select * from jobs;

select job_id 
from employees 
group by job_id;

select sum(salary)
from employees;

select min(salary)
from employees;

select max(max_salary)
as maxProgrammer from jobs 
where job_title='Programmer';

select max(salary), min(salary),
sum(salary), avg(salary) from employees;

select job_id, 
count(employee_id) 
from employees
group by job_id;


select max(salary),
min(salary),
(max(salary)-min(salary))
as difference 
from employees;

select department_id, 
sum(salary)
from employees 
group by department_id;

select department_id, job_id, sum(salary), max(salary),
min(salary), avg(salary) from employees 
where department_id = 9 group by job_id;

select job_id, max(salary) 
from employees where salary >= 4000 
group by job_id;

select avg(salary) from employees where count(department_id)>10;

select department_id, count(employee_id) from employees group by department_id;

select department_id, max(salary) 
from employees 
group by department_id;

select department_id, 
avg(salary), count(employee_id) 
from employees where department_id=9;