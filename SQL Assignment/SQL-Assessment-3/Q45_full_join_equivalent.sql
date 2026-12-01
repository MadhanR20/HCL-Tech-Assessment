-- Question 45: FULL JOIN Equivalent in MySQL

-- MySQL has no FULL JOIN: combine a LEFT JOIN and a RIGHT JOIN with UNION
SELECT c.customer_id, c.customer_name, o.order_id, o.amount
FROM customers c
LEFT JOIN orders o
       ON c.customer_id = o.customer_id

UNION

SELECT c.customer_id, c.customer_name, o.order_id, o.amount
FROM customers c
RIGHT JOIN orders o
        ON c.customer_id = o.customer_id;
