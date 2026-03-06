select employee_id, first_name, last_name, salary, 
round(salary, -3) as rounded_salary
from employees;


select employee_id, first_name, last_name, hire_date,
date_format(hire_date, '%W, %M %d, %Y') as formatted_hire_date
from employees;



select employee_id, first_name, last_name, phone_number, replace (phone_number, '124', '999') 
as updatePhone from employees
where phone_number like'%124%';

select employee_id, first_name 
from employees 
where length(first_name)>=8;