package termProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class mostSoldItemsByLocation {

	public static void main(String[] args) {
		
		Connection conn;
		
		try
		{
			//1. Driver loading and DB connection
			conn =
					DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "ill3wed!Sum");
					System.out.println("Connection Success");
					
			//2. Write SQL queries
			//Most Sold Items total and per location
			String proc = "CREATE PROCEDURE mostSoldItemsByLocation() "
					+ "BEGIN "
						+ "declare i int default 1; " 
						+ "declare locationCount int; "
						+ "select count(locID) "
						+ "into locationCount "
						+ "from Locations; "
						+ "select orderDetails.locID as 'Location With Most Sold Items', count(orderDetails.orderNum) as 'Items Sold' "
						+ "from Stock, orderDetails "
						+ "where Stock.itemNum = orderDetails.itemNum and stock.locID = orderDetails.locID "
						+ "group by stock.locID "
						+ "order by count(stock.itemNum) desc "
						+ "limit 1; "
						+ "while(i<=locationCount) do "
						+ "select orderDetails.locID as 'Location With Most Sold Items', count(orderDetails.orderNum) as 'Items Sold' "
						+ "from Stock, orderDetails "
						+ "where Stock.itemNum = orderDetails.itemNum and stock.locID = orderDetails.locID and stock.locID = i "
						+ "group by stock.locID; "
						+ "set i = i + 1; "
						+ "END while; "
					+ "END; ";
			
			
			Statement stmt = conn.createStatement();
			
			boolean storedProcResults = stmt.execute(proc);

			System.out.print("mostSoldItemsByLocation ran successfully");
			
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
	
	public static void callMostSoldItems() {
		Connection conn;
		String call;
		
		try {
			conn = 
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "ill3wed!Sum");
			System.out.println("Connection Success");
			
			call = "CALL mostSoldItemsByLocation();";
			
			Statement stmt = conn.createStatement();
			
			ResultSet callResults = stmt.executeQuery(call);
			
		} catch (SQLException e) {
			System.out.println("Error : " + e);
		}
	}
	
}
