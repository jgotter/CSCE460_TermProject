package term_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class proc_calc_redcard_savings {

	public static void main(String[] args) {
		Connection conn;
		try {
			conn =
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "Jojo1313$");
			System.out.println("Connection Success");
			
			String proc = "CREATE PROCEDURE calc_redcard_savings() "
					+ "BEGIN "
					+ "DECLARE discount DECIMAL(4,2); "
					+ "SET discount = 0.05; "
					+ "SELECT "
						+ "O.custID, orderNum, orderTotal,"
						+ "ROUND(orderTotal * discount,2) AS 'Discount Amount', "
						+ "ROUND(orderTotal - (orderTotal * discount),2) AS 'Order Price After Discount' "
					+ "FROM orders AS O "
					+ "INNER JOIN customers AS C "
						+ "ON C.custID = O.custID "
					+ "RIGHT JOIN redcard AS R "
						+ "ON R.custID = C.custID; "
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
	
	public static void call_calc_redcard_savings() {
		Connection conn;
		try {
			conn =
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "");
			System.out.println("Connection Success");
			
			String call = "CALL calc_redcard_savings();";
			
			Statement stmt = conn.createStatement();
			
			ResultSet callResults = stmt.executeQuery(call);
			
			PrintData.printData(callResults);
			
		} catch(SQLException e) {
			System.out.println("Error : " + e);
		}
	}
	
}