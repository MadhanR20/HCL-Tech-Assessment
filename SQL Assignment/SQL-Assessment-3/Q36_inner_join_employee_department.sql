-- Question 36: INNER JOIN

SELECT e.employee_name, d.department_name
FROM employees e
INNER JOIN departments d
        ON e.department_id = d.department_id;
