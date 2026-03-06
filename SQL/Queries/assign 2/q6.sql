create table products(id int, pname varchar(20), category varchar(20));
insert into products(id, pname, category)
values 	(1, 'Laptop', 'Electronics'),
		(2, 'Smartphone', 'Electronics'),
        (3, 'Chair', 'Furniture');
select * from products where category = 'Electronics';


select pname from products where pname like 'S%';