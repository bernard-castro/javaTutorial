/* In PostgreSQL, a WITH RECURSIVE Common Table Expression (CTE) allows you to loop
   through hierarchical parent-child data—such as organizational charts, file directories,
   or product categories—until all nested levels are retrieved.
*/

CREATE TABLE employees
(
    id         INT PRIMARY KEY,
    name       VARCHAR(50),
    manager_id INT REFERENCES employees (id)
);

INSERT INTO employees (id, name, manager_id)
VALUES (1, 'Alice (CEO)', NULL),  -- Top level
       (2, 'Bob (VP)', 1),        -- Bob reports to Alice
       (3, 'Charlie (VP)', 1),    -- Charlie reports to Alice
       (4, 'David (Manager)', 2), -- David reports to Bob
       (5, 'Emma (Intern)', 4); -- Emma reports to David

SELECT *
FROM employees;

DROP TABLE employees;


WITH RECURSIVE org_chart
                   AS (
        -- STEP 1: Anchor Member (The starting point)
        SELECT *, 1 AS level
        --SELECT id, name, manager_id, 1 AS level
        FROM employees
        WHERE id = 1
        --WHERE manager_id is null

        UNION ALL

        -- STEP 2: Recursive Member (The loop)
        SELECT e.*, oc.level + 1
        --SELECT e.id, e.name, e.manager_id, oc.level + 1
        FROM employees e
                 INNER JOIN org_chart oc ON e.manager_id = oc.id)
-- STEP 3: Execute and output results
SELECT *
FROM org_chart;


------------------------


CREATE TABLE categories
(
    id        INT PRIMARY KEY,
    parent_id INT REFERENCES categories (id),
    name      TEXT
);

INSERT INTO categories
VALUES (1, NULL, 'Electronics'), -- Electronics
       (2, 1, 'Smartphones'),    -- Smartphones
       (3, 2, 'iPhone'),         -- iPhone
       (4, 2, 'Android'),        -- Android
       (5, 1, 'Laptops'),        -- Laptops
       (6, 5, 'MacBook'),        -- MacBook
       (7, 5, 'ThinkPad'); -- ThinkPad

SELECT *
FROM categories;

DROP TABLE categories;

WITH RECURSIVE product_chart AS (
    -- STEP 1: Anchor Member (The starting point)
    SELECT *, 1 AS level
    --SELECT id, parent_id, name, 1 AS level
    FROM categories
    WHERE id = 1 -- Starting root node
    --WHERE parent_id is null -- Starting root node

    UNION ALL

    -- STEP 2: Recursive Member (The loop)
    SELECT c.*, pc.level + 1
    --SELECT c.id, c.parent_id, c.name, pc.level + 1
    FROM categories c
             JOIN product_chart pc ON c.parent_id = pc.id)
-- STEP 3: Execute and output results
SELECT *
FROM product_chart;

