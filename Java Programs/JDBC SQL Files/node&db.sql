use nodedb;
show tables;
CREATE TABLE employees (id INT, name VARCHAR(20), age INT, city VARCHAR(20));
select * from employees;
insert into employees values (213, "shikhar", 22, "ghaziabad");

create database storeDB;
use storeDB;
CREATE TABLE product (id INT primary key, name VARCHAR(20), quantity INT, price int);
select * from product;
insert into product values (101, "mouse", 50, 599);
insert into product values (102, "phone", 500, 15599);