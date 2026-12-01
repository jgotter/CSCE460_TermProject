/*
Average and Max Sale of Red Card vs. Non Red Card Customer
*/
DELIMITER $$
CREATE PROCEDURE red_card_analysis()
BEGIN
	# get the average sales for a Red Card Customer
	SELECT ROUND(AVG(orderTotal), 2) AS 'Red Card Average'
    FROM Orders O
    JOIN RedCard R USING (custID)
    WHERE O.custID = R.custID;
    
    # get the average sales for a Non Red Card Customer
	SELECT ROUND(AVG(orderTotal), 2) AS 'Non Red Card Average'
	FROM Orders O
	LEFT JOIN RedCard R ON O.custID = R.custID
	WHERE R.custID IS NULL;
    
    # get the max sales for a Red Card Customer
	SELECT MAX(orderTotal) AS 'Red Card Max'
    FROM Orders O
    JOIN RedCard R USING (custID)
    WHERE O.custID = R.custID;
    
    # get the average sales for a Non Red Card Customer
	SELECT MAX(orderTotal) AS 'Non Red Card Max'
	FROM Orders O
	LEFT JOIN RedCard R ON O.custID = R.custID
	WHERE R.custID IS NULL;
END $$
DELIMITER ;

call red_card_analysis();