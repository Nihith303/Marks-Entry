use college;
create table marks(
	student_name varchar(50),
    reg_no bigint primary key,
    python tinyint default 0,
    java tinyint default 0,
    dbms tinyint default 0
);
drop table marks;
select * from marks;
truncate table marks;
set sql_safe_updates = 0;
insert into marks values ("Chandu", 99220040696, 89, 98, 74), ("Vineeth", 99220040529, 70, 78, 86), ("Siva", 99220040459, 67, 78, 74);
drop view nihith;
create view nihith as select avg(python) as Average_Python, avg(java) as Average_Java, avg(dbms) as Average_Dbms from marks;
delete from marks where reg_no = 9922040551;