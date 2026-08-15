INSERT INTO employees (name, manager_id)
VALUES ('Alice', NULL), -- Root node
       ('Bob', 1),      -- Child of Alice
       ('Charlie', 1),  -- Child of Alice
       ('David', 2); -- Child of Bob

SELECT *
FROM employees;

WITH RECURSIVE employee_tree AS (
    -- Anchor member: Start with the root node (Alice)
    SELECT id, name, manager_id, 1 AS depth
    FROM employees
    WHERE manager_id IS NULL

    UNION ALL

    -- Recursive member: Find children of the previous level
    SELECT e.id, e.name, e.manager_id, et.depth + 1
    FROM employees e
             JOIN employee_tree et ON e.manager_id = et.id)
SELECT *
FROM employee_tree;


------------------------

CREATE TABLE categories
(
    id        INT PRIMARY KEY,
    parent_id INT REFERENCES categories (id),
    name      TEXT
);

INSERT INTO categories
VALUES (1, NULL, 'Electronics'),
       (2, 1, 'Smartphones'),
       (3, 1, 'Laptops'),
       (4, 2, 'iPhone'),
       (5, 2, 'Android'),
       (6, 3, 'MacBook'),
       (7, 3, 'Microsoft');

SELECT *
FROM categories;

WITH RECURSIVE tree_path AS (SELECT c1.id, c1.parent_id, c1.name, 1 AS depth
                             FROM categories c1
                             WHERE c1.id = 1 -- Starting root node

                             UNION ALL

                             SELECT c2.id, c2.parent_id, c2.name, tp.depth + 1
                             FROM categories c2
                                      JOIN tree_path tp ON c2.parent_id = tp.id)
SELECT *
FROM tree_path;










