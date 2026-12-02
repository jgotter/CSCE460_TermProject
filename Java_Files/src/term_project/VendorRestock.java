package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class VendorRestock {
	public static void main(String[] args) {
		
		Connection conn;
		try {
			// 1. Driver loading and DB connection
			conn =
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "");
			System.out.println("Connection Success");
			
			// 2. Write SQL query
			String proc = "CREATE PROCEDURE vendor_restock() "
					+ "BEGIN "
					+ "CREATE OR REPLACE VIEW vendor_restock_view AS "
						+ "SELECT V.vendorID, V.vendorName, V.vendorCity, V.vendorState, S.itemNum, S.locID "
						+ "FROM Vendors V "
						+ "JOIN Stock S USING (vendorID) "
						+ "WHERE (deptID = 1 AND qty < 90) "
							+ "OR (deptID = 2 and qty < 30) "
							+ "OR (deptID = 3 and qty < 75) "
						+ "ORDER BY vendorID, deptID; "
						+ "SELECT * FROM vendor_restock_view; "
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
	
	public static void call_vendor_restock() {
		Connection conn;
		String call;
		
		try {
			conn = 
			DriverManager.getConnection("jdbc:mysql://localhost:3306/gg", "root", "SlayRay@23");
			System.out.println("Connection Success");
			
			call = "CALL vendor_restock();";
			
			Statement stmt = conn.createStatement();
			
			ResultSet callResults = stmt.executeQuery(call);
			
			PrintData.printData(callResults);
		} catch (SQLException e) {
			System.out.println("Error : " + e);
		}
	}
}
