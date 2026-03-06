use cdac;
select employee_id, email, substr(email, INSTR(email, '@') + 1)
as emailMasked from employees;

select lpad(MAX(salary), 8, '0')
as maxSalZeroes,
lpad(MIN(salary), 8, '0')
as minSalZeroes from employees;

select 
concat(email, '@example.com')
as newEmail
from employees;


select employee_id, first_name,
monthname(hire_date)
as hire_month
from employees;


SELECT employee_id, email,
left(email, length(email) - 3)
as modified_email from employees;

select first_name
from employees
where first_name = upper(first_name);

select employee_id, phone_number,
right(phone_number, 4) as lastFourDigits
from employees;

select street_address,
substring_index(street_address, ' ', -1) as last_word
from locations;

