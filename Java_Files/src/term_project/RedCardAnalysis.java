package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class RedCardAnalysis {
	public static void main(String[] args) {
		
		Connection conn;
		try {
			// 1. Driver loading and DB connection
			conn =
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "");
			System.out.println("Connection Success");
			
			// 2. Write SQL query
			String proc = "CREATE PROCEDURE red_card_analysis() "
					+ "BEGIN "
						+ "SELECT ROUND(AVG(orderTotal), 2) AS 'Red Card Average' "
						+ "FROM Orders O "
						+ "JOIN RedCard R USING (custID) "
						+ "WHERE O.custID = R.custID; "

						+ "SELECT ROUND(AVG(orderTotal), 2) AS 'Non Red Card Average' "
						+ "FROM Orders O "
						+ "LEFT JOIN RedCard R ON O.custID = R.custID "
						+ "WHERE R.custID IS NULL; "
	
						+ "SELECT MAX(orderTotal) AS 'Red Card Max' "
						+ "FROM Orders O "
						+ "JOIN RedCard R USING (custID) "
						+ "WHERE O.custID = R.custID; "
	
						+ "SELECT MAX(orderTotal) AS 'Non Red Card Max' "
						+ "FROM Orders O "
						+ "LEFT JOIN RedCard R ON O.custID = R.custID "
						+ "WHERE R.custID IS NULL; "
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
	
	public static void call_red_card_analysis() {
		Connection conn;
		String call;
		
		try {
			conn = 
			DriverManager.getConnection("jdbc:mysql://localhost:3306/gg", "root", "SlayRay@23");
			System.out.println("Connection Success");
			
			call = "CALL red_card_analysis();";
			
			Statement stmt = conn.createStatement();
			
			ResultSet callResults = stmt.executeQuery(call);
			
			PrintData.printData(callResults);
		} catch (SQLException e) {
			System.out.println("Error : " + e);
		}
	}
}
