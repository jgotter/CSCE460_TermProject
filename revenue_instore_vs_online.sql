DELIMITER $$
CREATE PROCEDURE revenue_instore_vs_online()
BEGIN
	SELECT
		O.onlineVSInStore AS 'Purchased via',
        SUM(orderTotal) AS Revenue
    FROM orders O
    INNER JOIN orderdetails OD
		ON OD.orderNum = O.orderNum
	INNER JOIN locations L
		ON OD.locID = L.locID
	GROUP BY O.onlineVSInStore;
END $$
DELIMITER ;