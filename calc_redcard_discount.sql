DELIMITER $$
CREATE PROCEDURE calc_redcard_savings()
BEGIN
	DECLARE discount DECIMAL(4,2);
    
    SET discount = 0.05;
    
	SELECT 
		O.custID,
        orderNum,
        orderTotal,
        ROUND(orderTotal * discount,2) AS "Discount Amount",
        ROUND(orderTotal - (orderTotal * discount),2) AS "Order Price After Discount"
	FROM orders AS O
    INNER JOIN customers AS C
		ON C.custID = O.custID
    RIGHT JOIN redcard AS R
		ON R.custID = C.custID;
END $$
DELIMITER ;