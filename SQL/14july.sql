create database studentmanagementsystem;
use studentmanagementsystem;
create table employee(
	emp_id int,
    name varchar(30),
    department varchar(30),
    salary float,
    city varchar(30),
    age int);
insert into employee values(101,"amit","IT",60000,"pune",24);
insert into employee values(102,"priya","HR",45000,"mumbai",27);
insert into employee values(103,"rahul","IT",75000,"pune",30);
insert into employee values(104,"neha","sales",50000,"nashik",25);
insert into employee values(105,"karan","IT",80000,"mumbai",29);
select * from employee;
select name,salary from employee;
select * from employee where salary>50000;
select * from employee where department = "IT";
select * from employee where age <28;
select * from employee order by salary ;
select * from employee order by age desc;
select * from employee order by salary desc limit 3;
select name,salary from employee where city ="pune" order by salary desc;
select * from employee where salary>45000 order by salary desc limit 2;