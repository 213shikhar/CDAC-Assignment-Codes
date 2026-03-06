select first_name, last_name, salary, salary*0.12 as PF
from employees;
select employee_id, first_name, last_name, salary
from employees
order by salary;
select * from employees;

select sum(salary) as total_salary
from employees;

select employee_id, first_name, last_name, salary from employees
where salary between 10000 and 20000;

select employee_id, first_name, last_name, salary, department_id from employees
where department_id in (3,4,5);