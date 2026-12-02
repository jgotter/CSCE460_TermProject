package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Returnable {
	public static void main(String[] args) {

		Connection conn;
		try {
			// 1. Driver loading and DB connection
			conn =
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "");
			System.out.println("Connection Success");
			
			// 2. Write SQL query
			String proc = "CREATE PROCEDURE returnable(IN orderNum_in INT, "
			+ "IN itemNum_in INT) "
			+ "BEGIN "
				+ "DECLARE grocery_max INT DEFAULT 2; "
				+ "DECLARE tech_max INT DEFAULT 30; "
				+ "DECLARE clothing_max INT DEFAULT 60; "
				+ "DECLARE max_var INT; "
			
				+ "DECLARE orderDate_var DATE; "
				+ "DECLARE days_diff INT; "
				+ "DECLARE deptID_var INT; "
				+ "DECLARE itemNum_test INT; "
				+ "DECLARE today DATE DEFAULT CURDATE(); "
				+ "DECLARE returnable_var INT DEFAULT 0; "
			
				+ "SELECT orderDate  "
				+ "INTO orderDate_var "
				+ "FROM Orders "
				+ "WHERE orderNum = orderNum_in; "
			
				+ "SELECT itemNum "
				+ "INTO itemNum_test "
				+ "FROM OrderDetails "
				+ "where orderNum = orderNum_in and itemNum = itemNum_in; "
		
				+ "IF (orderDate_var IS NULL) THEN "
					+ "SELECT \"Invalid order number.\" AS 'Return Message'; "
				+ "ELSEIF (itemNum_test IS NULL) THEN "
					+ "SELECT \"Invalid item number.\" AS 'Return Message'; "
				+ "ELSE "
			
					+ "SET days_diff = DATEDIFF(today, orderDate_var); "
				
					+ "SELECT MAX(deptID) INTO deptID_var "
					+ "FROM stock "
					+ "WHERE itemNum = itemNum_in; "
				
					+ "IF (deptID_var = 1) THEN "
						+ "SET max_var = grocery_max; "
					+ "ELSEIF (deptID_var = 2) THEN "
						+ "SET max_var = tech_max; "
					+ "ELSE "
						+ "SET max_var = clothing_max; "
					+ "END IF; "
				
					+ "IF days_diff <= max_var THEN "
						+ "SET returnable_var = 1; "
					+ "END IF; "
				
					+ "IF returnable_var = 1 THEN "
						+ "SELECT \"This item can be returned.\" AS 'Return Message'; "
					+ "ELSE "
						+ "SELECT CONCAT(\"This return is past \", max_var, \" days. This item cannot be returned.\") AS 'Return Message'; "
					+ "END IF; "
				+ "END IF; "
			
			+ "END; ";	
			
			Statement stmt = conn.createStatement();
			
			boolean storedProcResults = stmt.execute(proc);
			
			System.out.println("Stored Proc Ran Successfully!");
			
			if (stmt != null)
					stmt.close();
			if (conn != null)
				conn.close();
		 
		} catch(Exception e) {
			System.out.println("Error: "+e);
		}
	}
	
	public static void call_returnable(int orderNum, int itemNum) {
	Connection conn;
	String call;
	
		try {
			conn = 
			DriverManager.getConnection("jdbc:mysql://localhost:3306/gg", "root", "SlayRay@23");
			System.out.println("Connection Success");
			
			call = "CALL returnable(" + orderNum + ", " + itemNum + ");";
			
			Statement stmt = conn.createStatement();
			
			ResultSet callResults = stmt.executeQuery(call);
			
			PrintData.printData(callResults);
		} catch (SQLException e) {
			System.out.println("Error : " + e);
		}
	}
}
