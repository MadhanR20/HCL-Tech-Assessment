-- Question 28: Increase Product Price

UPDATE products
SET price = ROUND(price * 1.08, 2)
WHERE category = 'Laptop';
