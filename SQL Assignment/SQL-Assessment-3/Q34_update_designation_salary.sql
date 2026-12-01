-- Question 34: Update Employee Designation and Salary

UPDATE employees
SET designation = 'Senior Software Engineer',
    salary      = ROUND(salary * 1.12, 2)
WHERE designation = 'Software Engineer'
  AND experience_years >= 5;
