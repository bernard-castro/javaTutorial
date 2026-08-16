CREATE TABLE public.paas
(
    id               INT,
    "name"           VARCHAR(255)  NULL,
    price_per_second DECIMAL(3, 2) null,
    CONSTRAINT pk_pass_id PRIMARY KEY (id)
);

CREATE TABLE public.saas
(
    id               INT,
    "name"           VARCHAR(255)  NULL,
    price_per_second DECIMAL(3, 2) NULL,
    CONSTRAINT pk_sass_id PRIMARY KEY (id)
);

CREATE TABLE public.paas_usage
(
    service_id    INT,
    usage_seconds INT NULL
);

CREATE TABLE public.saas_usage
(
    service_id    INT,
    usage_seconds INT NULL
);

--paas
INSERT INTO public.paas(id, "name", price_per_second)
VALUES (1, 'Cloudify', 0.04),
       (2, 'AppScale', 0.02),
       (3, 'Heroku', 0.09);

--saas
INSERT INTO public.saas(id, "name", price_per_second)
VALUES (1, 'Cloudify', 0.10),
       (2, 'SaaSify', 0.09),
       (3, 'DataWave', 0.04);

--paas_usage
INSERT INTO public.paas_usage(service_id, usage_seconds)
VALUES (1, 2246),
       (1, 2696),
       (1, 3455),
       (2, 2429),
       (2, 2507),
       (2, 2689),
       (2, 2803),
       (2, 2858),
       (3, 1971),
       (3, 3223);

--saas_usage
INSERT INTO public.saas_usage(service_id, usage_seconds)
values (1, 3112),
       (1, 3390),
       (1, 3562),
       (1, 3592),
       (2, 2074),
       (2, 2074),
       (2, 2882),
       (3, 2150),
       (3, 2878),
       (3, 2881);


--PostgreSQL

SELECT u.service_type,
       u.service_name,
       --CONCAT('$', CAST(ROUND(u.price_per_second, 2) AS NUMERIC(10, 2))) AS price_per_second,
       --CONCAT('$', ROUND(u.price_per_second, 2)) AS price_per_second,
       --CONCAT('$', u.price_per_second::numeric(10, 2)) AS price_per_second,
       CONCAT('$', u.price_per_second)               AS price_per_second,
       --(u.total_seconds || ' seconds')::INTERVAL AS total_usage,
       (u.total_seconds * INTERVAL '1 sec')::time(0) AS total_usage,
       --CONCAT('$', CAST(ROUND(u.raw_total_cost, 2) AS NUMERIC(10, 2))) AS total_cost,
       --CONCAT('$', ROUND(u.raw_total_cost, 2)) AS total_cost,
       CONCAT('$', u.raw_total_cost)                 AS total_cost
FROM (SELECT 'PaaS'                                     AS service_type,
             p.name                                     AS service_name,
             p.price_per_second,
             SUM(pu.usage_seconds)                      AS total_seconds,
             SUM(pu.usage_seconds) * p.price_per_second AS raw_total_cost
      FROM paas p
               JOIN paas_usage pu ON p.id = pu.service_id
      GROUP BY p.id--, p.name, p.price_per_second

      UNION ALL

      SELECT 'SaaS'                                     AS service_type,
             s.name                                     AS service_name,
             s.price_per_second,
             SUM(su.usage_seconds)                      AS total_seconds,
             SUM(su.usage_seconds) * s.price_per_second AS raw_total_cost
      FROM saas s
               JOIN saas_usage su ON s.id = su.service_id
      GROUP BY s.id--, s.name, s.price_per_second
     ) u
ORDER BY u.raw_total_cost DESC;


DROP TABLE public.paas;
DROP TABLE public.saas;
DROP TABLE public.paas_usage;
DROP TABLE public.saas_usage;



-----------------------------------------------------
    
-- Solution
--MySQL

SELECT 'PaaS'                                             AS service_type,
       name                                               AS service_name,
       CONCAT('$', price_per_second)                      AS price_per_second,
       SEC_TO_TIME(SUM(usage_seconds))                    AS total_usage,
       CONCAT('$', SUM(price_per_second * usage_seconds)) AS total_cost
FROM paas p
         LEFT JOIN paas_usage pu ON service_id = id
GROUP BY service_type,
         service_name,
         price_per_second

UNION

SELECT 'SaaS'                                             AS service_type,
       name                                               AS service_name,
       CONCAT('$', price_per_second)                      AS price_per_second,
       SEC_TO_TIME(SUM(usage_seconds))                    AS total_usage,
       CONCAT('$', SUM(price_per_second * usage_seconds)) AS total_cost
FROM saas s
         LEFT JOIN saas_usage su ON service_id = id
GROUP BY service_type,
         service_name,
         price_per_second
ORDER BY CAST(SUBSTRING(total_cost FROM 2) AS DECIMAL) DESC;

------------------------------------------

-- Candidate's solution

--MySQL

SELECT u_tables.service_type,
       u_tables.service_name,
       CONCAT('$', CAST(ROUND(u_tables.price_per_second, 2) AS DECIMAL(10, 2))) AS price_per_second,
       SEC_TO_TIME(u_tables.total_seconds)                                      AS total_usage,
       CONCAT('$', CAST(ROUND(u_tables.raw_total_cost, 2) AS DECIMAL(10, 2)))   AS total_cost

FROM (SELECT 'PaaS'                                     AS service_type,
             p.name                                     AS service_name,
             p.price_per_second,
             SUM(pu.usage_seconds)                      AS total_seconds,
             SUM(pu.usage_seconds) * p.price_per_second AS raw_total_cost
      FROM paas p
               JOIN paas_usage pu ON p.id = pu.service_id
      GROUP BY p.id, p.name, p.price_per_second
      UNION ALL
      SELECT 'SaaS'                                     AS service_type,
             s.name                                     AS service_name,
             s.price_per_second,
             SUM(su.usage_seconds)                      AS total_seconds,
             SUM(su.usage_seconds) * s.price_per_second AS raw_total_cost
      FROM saas s
               JOIN saas_usage su ON s.id = su.service_id
      GROUP BY s.id, s.name, s.price_per_second) u_tables
ORDER BY u_tables.raw_total_cost DESC;


