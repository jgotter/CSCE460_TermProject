package term_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class proc_revenue_per_location {

	public static void main(String[] args) {
		Connection conn;
		try {
			conn =
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "");
			System.out.println("Connection Success");
			
			String proc = "CREATE PROCEDURE revenue_per_location(location VARCHAR(45)) "
					+ "BEGIN "
					+ "CASE WHEN location IS NULL THEN "
						+ "SELECT "
							+ "L.locName AS Location, "
							+ "SUM(orderTotal) AS Revenue "
						+ "FROM orders O "
						+ "INNER JOIN orderdetails OD "
							+ "ON OD.orderNum = O.orderNum "
						+ "INNER JOIN locations L "
							+ "ON OD.locID = L.locID "
						+ "GROUP BY L.locName; "
					+ "ELSE "
						+ "SELECT "
							+ "L.locName AS Location, "
							+ "SUM(orderTotal) AS Revenue "
						+ "FROM orders O "
						+ "INNER JOIN orderdetails OD "
							+ "ON OD.orderNum = O.orderNum "
						+ "INNER JOIN locations L "
							+ "ON OD.locID = L.locID "
						+ "GROUP BY L.locName "
							+ "HAVING L.locName LIKE location;"
					+ "END CASE; "
					+ "END;";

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
	
	public static void call_revenue_per_location(String location) {
		Connection conn;
		String call;
		try {
			conn =
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "Jojo1313$");
			System.out.println("Connection Success");
			
			if(location != "") {
				call = "CALL revenue_per_location('" + location + "');";
			} else {
				call = "CALL revenue_per_location(NULL);";
			}
			
			Statement stmt = conn.createStatement();
			
			ResultSet callResults = stmt.executeQuery(call);
			
			PrintData.printData(callResults);
			
		} catch(SQLException e) {
			System.out.println("Error : " + e);
		}
	}
	
	public static void call_revenue_per_location() {
		call_revenue_per_location("");
	}
	
}