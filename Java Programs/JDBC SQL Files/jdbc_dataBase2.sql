create database lddDB;
use lddDB;
-- if creating a new table just know that now you have a feedback column as well.
create table user(Name varchar(20), Password varchar(20), Email varchar(20) primary key);
select * from user;
alter table user add column Feedback varchar(70);

create table admin(Name varchar(20), Password varchar(20), Email varchar(20) primary key);
select * from admin;