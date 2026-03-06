select employee_id, first_name, last_name, phone_number from employees
where phone_number != null and employee_id in (105, 106, 107);

select employee_id, first_name, last_name, hire_date 
from employees 
where hire_date 
between '1991-01-01' and '1995-05-31';

select employee_id, first_name, last_name, hire_date
from employees
where email = null;

select employee_id,first_name, last_name, salary, 0.02*salary as commission 
from employees where salary > 15000;