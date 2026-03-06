create database newShikDB;
use newshikdb;
CREATE TABLE Department (
    DEPT_ID INTEGER PRIMARY KEY,
    NAME VARCHAR(100),
    LOCATION VARCHAR(100)
);

CREATE TABLE Employee (
    ID INTEGER PRIMARY KEY,
    NAME VARCHAR(100),
    SALARY INTEGER,
    DEPT_ID INTEGER,
    FOREIGN KEY (DEPT_ID) REFERENCES Department(DEPT_ID)
);

-- Insert sample departments
INSERT INTO Department (DEPT_ID, NAME, LOCATION) VALUES
(1, 'HR', 'Mumbai'),
(2, 'IT', 'Pune'),
(3, 'Finance', 'Delhi'),
(4, 'Marketing', 'Bangalore');

-- Insert sample employees
INSERT INTO Employee (ID, NAME, SALARY, DEPT_ID) VALUES
(101, 'Amit', 50000, 1),
(102, 'Neha', 60000, 2),
(103, 'Rahul', 65000, 2),
(104, 'Priya', 55000, 3),
(105, 'Suresh', 70000, 2);

-- q1. Write a query to print the respective Department Name and number of employees for all 
--     departments in the Department table (even unstaffed ones).
SELECT d.NAME AS department_name, COUNT(e.ID) AS employee_count
FROM Department d
LEFT JOIN Employee e ON d.DEPT_ID = e.DEPT_ID
GROUP BY d.NAME;