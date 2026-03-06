select upper(first_name), upper(last_name)
from employees;

select employee_id, year(hire_date) from employees;


select employee_id, salary, format(salary, 0) 
as salaryFormated from employees;

select employee_id, phone_number, substr(phone_number, -4, 4) 
as lastFourPhone from employees;

select employee_id, concat(first_name, " ", last_name) 
as fullName, length(concat(first_name, " ", last_name))-1 
as fullNameLength from employees;

select employee_id, first_name, last_name , hire_date 
from employees where year(hire_date) < '1989';