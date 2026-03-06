use cdac;
select*from jobs;
select*from employees;
select*from departments;
select*from locations;
-- q2
select e.first_name, e.last_name, 
j.job_title, d.department_id, l.city
from employees e inner join jobs j 
on (e.job_id = j.job_id) 
inner join departments d 
on (j.job_id = e.job_id) 
inner join locations l on 
(l.location_id = d.location_id)
 where city = 'London';