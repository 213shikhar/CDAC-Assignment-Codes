-- create database NewDB;
use NewDB;

create table student(rollNo int, name varchar(20), marks int);
select*from student;

create table employee(empid int primary key, ename varchar(20), salary int);
select * from employee;

drop table employee;

-- CHECKING PORT NUMBER
-- show variables like 'port';

-- Creating a procedures

delimiter ##
create procedure p1()
begin
	select "Hello Procedure" as result;
end ##

call p1();

delete procedure p1();
-- ---------------------------------------------------
delimiter ##
create procedure p2(in a int, in b int)
begin
	select a+b as result;
end ##

call p2(23, 5);
-- ---------------------------------------------------

delimiter ##
create procedure p6(in eid int, out en varchar(20))
begin 
	select ename into en
    from employee
    where empid = eid
    limit 1;
end
delimiter ##

call p6(213, @ename);
-- ------------------------

show databases;
