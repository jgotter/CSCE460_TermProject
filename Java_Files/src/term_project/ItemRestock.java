package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ItemRestock {
	public static void main(String[] args) {
		
		Connection conn;
		try {
			// 1. Driver loading and DB connection
			conn =
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "");
			System.out.println("Connection Success");
			
			// 2. Write SQL query
			String proc = "CREATE PROCEDURE item_restock(IN locID_in INT) "
					+ "BEGIN "
						+ "DECLARE grocery_min INT DEFAULT 90; "
						+ "DECLARE tech_min INT DEFAULT 30; "
						+ "DECLARE clothing_min INT DEFAULT 75; "
						
						+ "DECLARE itemNum_var int; "
						+ "DECLARE locID_var int; "
						+ "DECLARE qty_var int; "
						+ "DECLARE deptID_var int; "
						+ "DECLARE row_not_found INT DEFAULT FALSE; "
						+ "DECLARE restock_cursor CURSOR FOR "
						
						+ "SELECT itemNum, locID, qty, deptID "
						+ "FROM stock; "
						
						+ "DECLARE CONTINUE HANDLER FOR NOT FOUND "
						+ "SET row_not_found = TRUE; "
						
						+ "OPEN restock_cursor; "

						+ "WHILE row_not_found = FALSE DO "
							+ "FETCH restock_cursor INTO itemNum_var, locID_var, qty_var, deptID_var; "
							+ "IF locID_var = locID_in THEN "
								+ "IF (deptID_var = 1) THEN "
									+ "IF qty_var < grocery_min THEN "
										+ "SELECT itemNum_Var, locID_var, qty_var, deptID_var; "
									+ "END IF; "
								+ "ELSEIF (deptID_var = 2) THEN "
									+ "IF qty_var < tech_min THEN "
										+ "SELECT itemNum_Var, locID_var, qty_var, deptID_var; "
									+ "END IF; "
								+ "ELSE "
									+ "IF qty_var < clothing_min THEN "
										+ "SELECT itemNum_Var, locID_var, qty_var, deptID_var; "
									+ "END IF; "
								+ "END IF; "
							+ "END IF; "
						+ "END WHILE; "

						+ "CLOSE restock_cursor; "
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
	
	public static void call_item_restock(int locID) {
		Connection conn;
		String call;
		
		try {
			conn = 
			DriverManager.getConnection("jdbc:mysql://localhost:3306/gg", "root", "SlayRay@23");
			System.out.println("Connection Success");
			
			call = "CALL item_restock('" + locID + "');";
			
			Statement stmt = conn.createStatement();
			
			ResultSet callResults = stmt.executeQuery(call);
			
			PrintData.printData(callResults);
		} catch (SQLException e) {
			System.out.println("Error : " + e);
		}
	}
}