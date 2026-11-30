-- Oracle 11g compatible script
-- Connect to the target Oracle schema before running this script.
-- Oracle does not support MySQL's CREATE DATABASE or USE commands.
-- Create/connect to the SPRINGDB schema separately if required.

CREATE TABLE myemp (
    empno    NUMBER(10)       NOT NULL,
    name     VARCHAR2(15),
    salary   BINARY_DOUBLE,
    address  VARCHAR2(15),
    CONSTRAINT pk_myemp PRIMARY KEY (empno)
);

INSERT INTO myemp (empno, name, salary, address)
VALUES (100, 'Shantanu', 30000, 'hyderabad');

INSERT INTO myemp (empno, name, salary, address)
VALUES (101, 'Rajiv', 30000, 'hyderabad');

INSERT INTO myemp (empno, name, salary, address)
VALUES (102, 'Shankar', 30000, 'bengaluru');

INSERT INTO myemp (empno, name, salary, address)
VALUES (103, 'Madhu', 30000, 'hyderabad');

INSERT INTO myemp (empno, name, salary, address)
VALUES (104, 'Kannan', 30000, 'Dhanbad');

INSERT INTO myemp (empno, name, salary, address)
VALUES (105, 'Vimal', 30000, 'chennai');

INSERT INTO myemp (empno, name, salary, address)
VALUES (106, 'Rupa', 30000, 'bhopal');

INSERT INTO myemp (empno, name, salary, address)
VALUES (107, 'Pavan', 30000, 'hyderabad');

INSERT INTO myemp (empno, name, salary, address)
VALUES (108, 'Kalyan', 30000, 'chennai');

INSERT INTO myemp (empno, name, salary, address)
VALUES (109, 'Bhavesh', 30000, 'hyderabad');

INSERT INTO myemp (empno, name, salary, address)
VALUES (110, 'Arun', 30000, 'pune');

INSERT INTO myemp (empno, name, salary, address)
VALUES (111, 'Kanti', 30000, 'hyderabad');

INSERT INTO myemp (empno, name, salary, address)
VALUES (112, 'Suraj', 30000, 'pune');

COMMIT;
