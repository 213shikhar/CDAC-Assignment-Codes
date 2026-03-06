DELIMITER $$
CREATE PROCEDURE check_even_odd(IN num INT)
BEGIN
    IF MOD(num, 2) = 0 THEN
        SELECT 'Even' AS result;
    ELSE
        SELECT 'Odd' AS result;
    END IF;
END $$
DELIMITER ;
CALL check_even_odd(7);
-- ---------------------------------------

-- q2
DELIMITER $$
CREATE PROCEDURE calc_factorial(IN n INT)
BEGIN
    DECLARE fact BIGINT DEFAULT 1;
    DECLARE i INT DEFAULT 1;
    WHILE i <= n DO
        SET fact = fact * i;
        SET i = i + 1;
    END WHILE;
    SELECT fact AS factorial;
END $$
DELIMITER ;
CALL calc_factorial(5);

-- q3
DELIMITER $$
CREATE PROCEDURE get_grade(IN marks INT)
BEGIN
    IF marks >= 90 THEN
        SELECT 'A' AS grade;
    ELSEIF marks >= 75 THEN
        SELECT 'B' AS grade;
    ELSEIF marks >= 60 THEN
        SELECT 'C' AS grade;
    ELSEIF marks >= 40 THEN
        SELECT 'D' AS grade;
    ELSE
        SELECT 'F' AS grade;
    END IF;
END $$
DELIMITER ;
CALL get_grade(82);

-- q4
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50),
    marks INT
);
DELIMITER $$
CREATE PROCEDURE add_student(IN sname VARCHAR(50), IN smarks INT)
BEGIN
    INSERT INTO students(name, marks) VALUES (sname, smarks);
    SELECT 'Student inserted successfully' AS message;
END $$
DELIMITER ;
CALL add_student('Alice', 88);

-- q5
DELIMITER $$
CREATE PROCEDURE multiplication_table(IN num INT)
BEGIN
    DECLARE i INT DEFAULT 1;
    WHILE i <= 10 DO
        SELECT CONCAT(num, ' x ', i, ' = ', num * i) AS table_row;
        SET i = i + 1;
    END WHILE;
END $$
DELIMITER ;
CALL multiplication_table(6);

-- q6
DELIMITER $$
CREATE PROCEDURE average_marks()
BEGIN
    DECLARE avg_marks DECIMAL(10,2);
    SELECT AVG(marks) INTO avg_marks FROM students;
    SELECT avg_marks AS average_marks;
END $$
DELIMITER ;
CALL average_marks();

-- q7
DELIMITER $$
CREATE PROCEDURE swap_numbers(INOUT a INT, INOUT b INT)
BEGIN
    DECLARE temp INT;
    SET temp = a;
    SET a = b;
    SET b = temp;
END $$
DELIMITER ;
SET @x = 10;
SET @y = 20;
CALL swap_numbers(@x, @y);
SELECT @x AS first, @y AS second;


-- q8
DELIMITER $$
CREATE PROCEDURE apply_discount(IN discount_percent INT, INOUT total_price DECIMAL(10,2))
BEGIN
    SET total_price = total_price - (total_price * discount_percent / 100);
END $$
DELIMITER ;
SET @price = 1000.00;
CALL apply_discount(10, @price);
SELECT @price AS discounted_price;
