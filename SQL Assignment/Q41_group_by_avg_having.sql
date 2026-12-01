-- Question 41: GROUP BY, AVG and HAVING

SELECT department, ROUND(AVG(salary), 2) AS average_salary
FROM employees
GROUP BY department
HAVING AVG(salary) > 60000;
