select * from salesman;

-- q1
create or replace view V1 
as select salesman_id, salesman_name, 
city from salesman where city = 'New York';
show tables;
select * from myView1;

-- q2
create or replace view v2 
as select * 
from salesman 
where commission > 0.13;
select * from v2;

-- q3
create or replace view v3 
as select count(customer_id) 
as CustCount, grade 
from customer group by grade;
select * from v3;

-- q4
use shikdb;
CREATE VIEW orders_summary AS
SELECT 
    order_date,
    COUNT(DISTINCT customer_id) AS unique_customers,
    AVG(amount) AS avg_purchase,
    SUM(amount) AS total_purchase
FROM orders
GROUP BY order_date;
select * from orders_summary; 


-- q5
create index cityIDX on customer(city);
show indexes from customer;

-- q6
-- to add new column 'country' in customer
-- alter table customer add column country varchar(20);
-- update customer set country = 'USA' where city = 'New York';
-- update customer set country = 'UK' where city = 'London';
-- update customer set country = 'France' where city = 'Paris';
-- update customer set country = 'Germany' where city = 'Berlin';
-- select * from customer;
create index idx_comb on customer(city, country);
show indexes from customer;

-- q7
create table student(roll int, sname varchar(20), course varchar(20));
insert into student (roll, sname, course) 
values (1, 'Shikhar', 'PGDAC'),
		(2, 'Rohit', 'PGDAC'),
		(3, 'Shivam', 'PGDBA'),
        (4, 'Satyam', 'PGDAI');
select * from student;

-- applying autoincrement to roll column
alter table student modify column roll int AUTO_INCREMENT primary key;
desc student;

-- q8
select salesman_name, city
from salesman
where city = 'London'
union
select customer_name, city
from customer
where city = 'London';


-- q9
select salesman_id, null as customer_id
from orders
union
select null as salesman_id, customer_id
from orders;


-- q10
use cdac;
select distinct 
salary 
from 
employees 
order by 
salary 
desc 
limit 1 offset 3;