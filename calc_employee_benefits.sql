DELIMITER $$
CREATE PROCEDURE calc_employee_benefits(empID VARCHAR(45))
BEGIN
	DECLARE fullTimeHours INT;
    DECLARE empStatus VARCHAR(20);
    
    SET fullTimeHours = 35;

	CASE WHEN empID IS NULL
		THEN 
			SELECT
				employeeID,
				CONCAT(firstName, ' ', lastName) AS FullName,
                CASE WHEN hoursPerWeek >= fullTimeHours 
					THEN 'Full Time'
					ELSE 'Part Time'
                END AS 'Employee Status',
                CASE WHEN hoursPerWeek - 40 > 0
					THEN hoursPerWeek - 40
                    ELSE 0
				END AS 'OverTime Hours'
            FROM employee;
		ELSE
			SELECT
				employeeID,
				CONCAT(firstName, ' ', lastName) AS FullName,
                CASE WHEN hoursPerWeek >= fullTimeHours 
					THEN 'Full Time'
					ELSE 'Part Time'
                END AS 'Employee Status',
                CASE WHEN hoursPerWeek - 40 > 0
					THEN hoursPerWeek - 40
                    ELSE 0
				END AS 'OverTime Hours'
            FROM employee
            WHERE employeeID = empID;
	END CASE;
END $$
DELIMITER ;
/*
Example Use Cases
	
Get all Employee's
	CALL calc_employee_benefits(NULL);
Get Specific Employee
	CALL calc_employee_benefits('E00005');
*/