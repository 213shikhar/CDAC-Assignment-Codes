create database hms;
use hms;
create table userHMS (FullName varchar(50), Username varchar(10) primary key, Email varchar(20), Role varchar(10), Password varchar(20));
select * from userHMS;