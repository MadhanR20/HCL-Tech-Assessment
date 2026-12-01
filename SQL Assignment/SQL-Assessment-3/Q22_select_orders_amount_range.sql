-- Question 22: Find Orders Within Amount Range

SELECT order_id, customer_name, total_amount
FROM orders
WHERE order_year = 2025
  AND total_amount BETWEEN 2000 AND 10000;
