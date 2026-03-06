use shikdb;
show tables;
create table salesman(salesman_id int, salesman_name varchar(20), city varchar(20), commission double);
insert into salesman(salesman_id, salesman_name, city, commission) 
values (1, "Jhon", "New York", 0.15),
		(2, "Alice", "London", 0.12),
		(3, "Bob", "Paris", 0.10),
		(4, "David", "Berlin", 0.08);
        
select * from salesman;

create table customer(customer_id int, customer_name varchar(20), city varchar(20), grade int, salesman_id int);
insert into customer(customer_id, customer_name, city, grade, salesman_id)
values (101, "Sam", "New York", 2, 1),
		(102, "Eva", "London", 1, 2),
		(103, "Charlie", "Paris", 3, 3),
        (104, "Daniel", "Berlin", 2, 4),
		(105, "Steve", "New York", 1, 1);

select * from customer;

create table orders(order_id int, order_date date, amount double, customer_id int, salesman_id int);
insert into orders(order_id, order_date, amount, customer_id, salesman_id)
values (5001, '2024-01-15', 1000.00, 101, 1),
(5002, '2024-02-20', 1500.00, 102, 2),
(5003, '2024-03-10', 2000.00, 103, 3),
(5004, '2024-04-05', 1200.00, 104, 4),
(5005, '2024-05-15', 2500.00, 101, 1);

select * from orders;

-- q1
select o.*, c.customer_name, s.salesman_name 
from orders o inner join customer c 
on (o.customer_id = c.customer_id) inner join salesman s
on (c.salesman_id = s.salesman_id);

-- q2
select c.*, s.* from customer c inner join salesman s on(c.salesman_id = s.salesman_id);

-- q3
select o.*, c.* from orders o right join customer c on (o.customer_id = c.customer_id);

-- q4
select s.*, c.* from salesman s right join customer c on (s.salesman_id = c.salesman_id);

-- q5
select c.customer_name, o.amount 
from customer c inner join orders o 
on (c.customer_id = o.customer_id) 
where o.amount > 2000.00;

-- q6
select s.salesman_id, s.salesman_name, 
sum(o.amount) as sales 
from salesman s 
inner join orders o 
on (s.salesman_id = o.salesman_id) 
group by s.salesman_id, s.salesman_name;

-- q7
SELECT c.customer_id, c.customer_name, 
MAX(o.amount) AS highest_order
FROM customer c
JOIN orders o ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name;

-- q8
use shikdb;
select c.customer_id, c.customer_name, c.city, o.order_id 
from customer c 
left join orders o 
on (o.customer_id = c.customer_id) 
where order_id is null;
select * from salesman;
-- q9
select c.customer_id, count(o.order_id) 
as orderCount 
from customer c 
left join orders o 
on(o.customer_id = c.customer_id) 
group by c.customer_id;

-- q10
select o.order_id, s.salesman_id, 
o.amount, s.commission, 
(o.amount*s.commission) as 
commEarned from orders o 
inner join salesman s 
on (o.salesman_id = s.salesman_id);