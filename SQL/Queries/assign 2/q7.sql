select * from employees;
select employee_id, first_name, last_name, salary, salary+(salary*0.10) as newSalary from employees;
select first_name as "First Name", last_name as "Last Name" from employees;
select distinct department_id from employees;
select * from employees order by first_name desc;