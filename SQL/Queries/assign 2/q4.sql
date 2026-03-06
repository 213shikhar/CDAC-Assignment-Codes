create table students(id int, sname varchar(20), age int, grade int);
insert into students(id, sname, age, grade)
values(1, "Emma", 18, 90),
(2, "Liam", 17, 85),
(3, "Olivia", 19, 78);
select * from students where age<18 or grade>85;