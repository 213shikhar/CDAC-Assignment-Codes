create table SALGRADE (HISAL int(10), LOSAL int(10), GRADE char);
describe SALGRADE;
-- adding to SALGRADE
insert into SALGRADE (HISAL, LOSAL, GRADE)
values	(1200000, 600000, "A"),
		(80000, 300000, "B");
        
select * from SALGRADE;

-- adding to DEPT
insert into DEPT(Deptno, Deptname, Loc) 
values 	(01, "Human Resource", 212),
		(02, "Marketing", 213),
		(02, "Finance", 012);
select * from DEPT;
