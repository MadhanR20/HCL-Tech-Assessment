-- Question 40: GROUP BY and SUM

SELECT product_name, ROUND(SUM(amount), 2) AS total_sales
FROM sales
GROUP BY product_name;
