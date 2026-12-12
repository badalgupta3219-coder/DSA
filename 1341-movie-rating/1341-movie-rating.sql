# Write your MySQL query statement below
(SELECT name AS results
 FROM Users NATURAL JOIN MovieRating
 GROUP BY user_id
 ORDER BY COUNT(*) DESC, name
 LIMIT 1)
UNION ALL
(SELECT title AS results
 FROM Movies NATURAL JOIN MovieRating
 WHERE LEFT(created_at, 7) = '2020-02'
 GROUP BY movie_id
 ORDER BY AVG(rating) DESC, title
 LIMIT 1); 