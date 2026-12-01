/*
Query #1
Items to restock per location
Restock grocery under 90, tech under 30, clothing under 75
*/
DELIMITER $$
CREATE PROCEDURE item_restock(IN locID_in INT)
BEGIN
	# set minimum invetory variables
	DECLARE grocery_min INT DEFAULT 90;
    DECLARE tech_min INT DEFAULT 30;
    DECLARE clothing_min INT DEFAULT 75;
    
    DECLARE itemNum_var int;
    DECLARE locID_var int;
    DECLARE qty_var int;
    DECLARE deptID_var int;
    DECLARE row_not_found INT DEFAULT FALSE;
    
    # Step 1: Delcare a cursor
    DECLARE restock_cursor CURSOR FOR
		SELECT itemNum, locID, qty, deptID
        FROM stock;
        
	# Step 2: Error handler
    DECLARE CONTINUE HANDLER FOR NOT FOUND
		SET row_not_found = TRUE;
        
	# Step 3. Open the cursor
    OPEN restock_cursor;
    
    # Step 4. Fetch data
    WHILE row_not_found = FALSE DO
		FETCH restock_cursor INTO itemNum_var, locID_var, qty_var, deptID_var;
        
        IF locID_var = locID_in THEN
			IF (deptID_var = 1) THEN
				IF qty_var < grocery_min THEN
					SELECT itemNum_Var, locID_var, qty_var, deptID_var;
				END IF;
			ELSEIF (deptID_var = 2) THEN
				IF qty_var < tech_min THEN
					SELECT itemNum_Var, locID_var, qty_var, deptID_var;
				END IF;
			ELSE
				IF qty_var < clothing_min THEN
					SELECT itemNum_Var, locID_var, qty_var, deptID_var;
				END IF;
			END IF;
		END IF;
	END WHILE;
    
    # Step 5. Close the cursor
    CLOSE restock_cursor;
END $$
DELIMITER ;

call item_restock(2);