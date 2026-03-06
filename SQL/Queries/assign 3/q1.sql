select employee_id, first_name, last_name, salary, manager_id from employees
where manager_id
between 101 and 110;

select employee_id, first_name, last_name, salary from employees
where last_name like '%j%'
	or last_name like '%k%'
    or last_name like '%l%'
order by last_name asc;