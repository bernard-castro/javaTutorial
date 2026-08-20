
--1. Type of Triangle

select case 
        when A+B<=C or A+C<B or B+C<A then 'Not A Triangle'
        when A=B and B=C then 'Equilateral'
        when A=B or B=C or A=C then 'Isosceles'
        else 'Scalene'
       end
from TRIANGLES


--2. The PADS

SELECT concat(NAME, "(", substr(OCCUPATION,1,1), ")") FROM OCCUPATIONS ORDER BY NAME ASC;

SELECT concat("There are a total of ", count(OCCUPATION), " ", lower(occupation), "s.") 
FROM OCCUPATIONS 
GROUP BY OCCUPATION 
ORDER BY count(OCCUPATION), OCCUPATION ASC;


--3. Occupations

SET @dRow = 0, @pRow = 0, @sRow = 0, @aRow = 0;

SELECT MIN(Doctor), MIN(Professor), MIN(Singer), MIN(Actor)
FROM (
    SELECT  CASE Occupation    
                WHEN 'Doctor'       THEN @dRow := @dRow + 1
                WHEN 'Professor'    THEN @pRow := @pRow + 1
                WHEN 'Singer'       THEN @sRow := @sRow + 1
                WHEN 'Actor'        THEN @aRow := @aRow + 1
            END AS row,
            IF (Occupation = 'Doctor', Name, NULL) AS Doctor,
            IF (Occupation = 'Professor', Name, NULL) AS Professor,
            IF (Occupation = 'Singer', Name, NULL) AS Singer,
            IF (Occupation = 'Actor', Name, NULL) AS Actor
    FROM    OCCUPATIONS
    ORDER BY Name
) a
GROUP BY row;


--4. Binary Tree Nodes

SELECT CASE
	WHEN P IS NULL THEN CONCAT(N, ' Root')
	WHEN N IN (SELECT DISTINCT P FROM BST) THEN CONCAT(N, ' Inner')
	ELSE CONCAT(N, ' Leaf')
	END
FROM BST
ORDER BY N ASC



