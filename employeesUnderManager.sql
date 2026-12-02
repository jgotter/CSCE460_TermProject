-- Get employees under a manager
SELECT employeeID, managerID
from Employee
where managerID is not null;