package termProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class employeesPerDepartment {

	public static void main(String[] args) {
		
		Connection conn;
		
		try
		{
			//1. Driver loading and DB connection
			conn =
					DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "ill3wed!Sum");
					System.out.println("Connection Success");
					
					//Employee count by department
					String proc = "CREATE PROCEDURE employeesPerDepartment() "
							+ "BEGIN "
							+ "create or replace view employeesPerDepartmentView as "
								+ "SELECT Department.deptID as 'Department ID', count(Employee.employeeID) as 'Number of Employees' "
								+ "from Employee, Department "
								+ "where Employee.deptID = Department.deptID "
								+ "GROUP BY department.deptID; "
							+ "SELECT * FROM employeesPerDepartmentView; "
							+ "END; ";
		
			
			Statement stmt = conn.createStatement();

			boolean storedProcResults = stmt.execute(proc);
			
			System.out.print("employeesPerDepartment ran successfully");
			
			if (stmt != null)
			{
				stmt.close();
			}
			if (conn != null)
			{
				conn.close();
			}
		}
		catch(Exception e)
		{
			System.out.println("Error: "+e);
		}
	}
	
	public static void callEmployeesPerDepartment() {
		Connection conn;
		String call;
		
		try {
			conn = 
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "ill3wed!Sum");
			System.out.println("Connection Success");
			
			call = "CALL employeesPerDepartment();";
			
			Statement stmt = conn.createStatement();
			
			ResultSet callResults = stmt.executeQuery(call);
			
		} catch (SQLException e) {
			System.out.println("Error : " + e);
		}
	}
	
}


