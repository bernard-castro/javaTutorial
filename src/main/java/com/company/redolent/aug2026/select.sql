SELECT AVG(id)
FROM categories;

SELECT AVG(id)
FROM categories
GROUP BY parent_id;

SELECT 'average', AVG(id)
FROM categories
GROUP BY 1;-- 1 is the first column listed in the SELECT clause