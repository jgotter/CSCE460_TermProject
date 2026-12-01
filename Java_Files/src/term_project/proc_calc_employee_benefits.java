package term_project;

import term_project.PrintData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class proc_calc_employee_benefits {

	public static void main(String[] args) {
		Connection conn;
		try {
			conn =
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "Jojo1313$");
			System.out.println("Connection Success");
			
			String proc = "CREATE PROCEDURE calc_employee_benefits(empID VARCHAR(45)) "
					+ "BEGIN "
					+ "DECLARE fullTimeHours INT; "
					+ "DECLARE empStatus VARCHAR(20); "
					+ "SET fullTimeHours = 35; "
					+ "CASE WHEN empID IS NULL THEN "
						+ "SELECT "
							+ "employeeID, CONCAT(firstName, ' ', lastName) AS FullName, "
							+ "CASE WHEN hoursPerWeek >= fullTimeHours "
								+ "THEN 'Full Time' "
								+ "ELSE 'Part Time' "
							+ "END AS 'Employee Status', "
							+ "CASE WHEN hoursPerWeek - 40 > 0 "
								+ "THEN hoursPerWeek - 40 "
								+ "ELSE 0 "
							+ "END AS 'OverTime Hours' "
						+ "FROM employee; "
					+ "ELSE "
						+ "SELECT "
							+ "employeeID, CONCAT(firstName, ' ', lastName) AS FullName,"
							+ "CASE WHEN hoursPerWeek >= fullTimeHours "
								+ "THEN 'Full Time' "
								+ "ELSE 'Part Time' "
							+ "END AS 'Employee Status', "
							+ "CASE WHEN hoursPerWeek - 40 > 0 "
								+ "THEN hoursPerWeek - 40 "
								+ "ELSE 0 "
							+ "END AS 'OverTime Hours' "
						+ "FROM employee "
						+ "WHERE employeeID = empID; "
					+ "END CASE; "
					+ "END; ";

			Statement stmt = conn.createStatement();
						
			boolean storedProcResults = stmt.execute(proc);
			
			System.out.println("Stored Proc Ran Successfully");
						
			if (stmt != null)
				stmt.close();
			if (conn != null)
				conn.close();
		} catch(Exception e) {
			System.out.println("Error: "+e);
		}
	}
	
	public static void call_calc_employee_benefits(String empId) {
		Connection conn;
		String call;
		try {
			conn =
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "");
			System.out.println("Connection Success");
			
			if(empId != "") {
				call = "CALL calc_employee_benefits('" + empId + "');";
			} else {
				call = "CALL calc_employee_benefits(NULL);";
			}
			
			Statement stmt = conn.createStatement();
			
			ResultSet callResults = stmt.executeQuery(call);
			
			PrintData.printData(callResults);
			
		} catch(SQLException e) {
			System.out.println("Error : " + e);
		}
	}
	
	public static void call_calc_employee_benefits() {
		call_calc_employee_benefits("");
	}
	
}
