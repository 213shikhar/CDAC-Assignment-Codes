select employee_id, first_name, last_name, job_id, manager_id from employees	
where job_id in (9,10,13,19) and manager_id in (101,102,103);

select*from employees;

select employee_id, first_name,last_name,salary,
0.02*(select salary from employees where salary > 15000) as commission from employees;