-- Question 9: Department and Employee Management

CREATE TABLE departments (
    department_id    INT PRIMARY KEY,
    department_name  VARCHAR(100) NOT NULL UNIQUE,
    location         VARCHAR(100)
);

CREATE TABLE employees (
    employee_id        INT PRIMARY KEY,
    employee_name      VARCHAR(100) NOT NULL,
    email              VARCHAR(150) NOT NULL UNIQUE,
    department_id      INT NOT NULL,
    salary             DECIMAL(10,2),
    employment_status  VARCHAR(20) DEFAULT 'Active',
    CHECK (salary >= 0),
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);
