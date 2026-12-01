/*
Query #2
Returnable Item
Returnable time frames: Grocery - 2 days, Tech - 30 days, Clothing - 60 days
*/
DELIMITER $$
CREATE PROCEDURE returnable(IN orderNum_in INT,
IN itemNum_in INT)
BEGIN
	DECLARE grocery_max INT DEFAULT 2;
    DECLARE tech_max INT DEFAULT 30;
    DECLARE clothing_max INT DEFAULT 60;
    DECLARE max_var INT;
    
    DECLARE orderDate_var DATE;
    DECLARE days_diff INT;
    DECLARE deptID_var INT;
    DECLARE itemNum_test INT;
    DECLARE today DATE DEFAULT CURDATE();
    DECLARE returnable_var INT DEFAULT 0;	# 0 if not returnable, 1 if returnable
    
    # get the order date variable that matches the input
    SELECT orderDate 
    INTO orderDate_var
    FROM Orders
    WHERE orderNum = orderNum_in;
    
    # confirm the item num exists for the order
    SELECT itemNum
    INTO itemNum_test
    FROM OrderDetails
    where orderNum = orderNum_in and itemNum = itemNum_in;
    
    IF (orderDate_var IS NULL) THEN
		SELECT "Invalid order number." AS 'Return Message';
	ELSEIF (itemNum_test IS NULL) THEN
		SELECT "Invalid item number." AS 'Return Message';
	ELSE
		# get the difference between the two dates
		SET days_diff = DATEDIFF(today, orderDate_var);
        
        # get deptID for the item
		SELECT MAX(deptID) INTO deptID_var
		FROM stock
		WHERE itemNum = itemNum_in;
		
		# compare with the corresponding department ID to get returnable var
		IF (deptID_var = 1) THEN
			SET max_var = grocery_max;
		ELSEIF (deptID_var = 2) THEN
			SET max_var = tech_max;
		ELSE
			SET max_var = clothing_max;
		END IF;
		
		# determine if the item is returnable
		IF days_diff <= max_var THEN
			SET returnable_var = 1;
		END IF;
		
		# display message that the item can or can't be return
		IF returnable_var = 1 THEN
			SELECT "This item can be returned." AS 'Return Message';
		ELSE
			SELECT CONCAT("This return is past ", max_var, " days. This item cannot be returned.") AS 'Return Message';
		END IF;
    END IF;
    
END $$
DELIMITER ;

# can return
call returnable(11, 3006);

# can't return
call returnable(1, 1001);

# invalid order number
call returnable(14, 1001);

# invalid item number
call returnable(11, 1006);