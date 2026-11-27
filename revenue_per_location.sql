DELIMITER $$
CREATE PROCEDURE revenue_per_location()
BEGIN
	SELECT
		L.locName AS Location,
        SUM(orderTotal) AS Revenue
    FROM orders O
    INNER JOIN orderdetails OD
		ON OD.orderNum = O.orderNum
	INNER JOIN locations L
		ON OD.locID = L.locID
	GROUP BY L.locName;
END $$
DELIMITER ;
    