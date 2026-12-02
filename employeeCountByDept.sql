-- Employee count by department
SELECT Department.deptID as "Department ID", count(Employee.employeeID) as "Number of Employees"
from Employee, Department
where Employee.deptID = Department.deptID 
GROUP BY department.deptID;