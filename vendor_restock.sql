/*
Query #3
Low stock items and what vendors to contact
Creates a view
Restock grocery under 90, tech under 30, clothing under 75
*/
DELIMITER $$
CREATE PROCEDURE vendor_restock()
BEGIN
	CREATE OR REPLACE VIEW vendor_restock_view AS
    SELECT V.vendorID, V.vendorName, V.vendorCity, V.vendorState, S.itemNum, S.locID
    FROM Vendors V
    JOIN Stock S USING (vendorID)
    WHERE (deptID = 1 AND qty < 90)
		OR (deptID = 2 and qty < 30)
        OR (deptID = 3 and qty < 75)
	ORDER BY vendorID, deptID;
    
    SELECT * FROM vendor_restock_view;
END $$
DELIMITER ;

call vendor_restock();