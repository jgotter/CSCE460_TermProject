package termProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class customersMissingContactInformation {

	public static void main(String[] args) {
		
		Connection conn;
		
		try
		{
			//1. Driver loading and DB connection
			conn =
					DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "ill3wed!Sum");
					System.out.println("Connection Success");
					
					//Customers missing contact information -> Example: missing phone number
					String proc = "CREATE PROCEDURE customersMissingContactInformation() "
							+ "BEGIN "
								+ "declare custMissingInfo varchar(45); "
								+ "declare i int default 1; "
								+ "SELECT count(custID) as 'Customer ID' "
								+ "into custMissingInfo "
								+ "from Customers "
								+ "where phoneNum IS NULL; "
								+ "if(custMissingInfo = 0) then "
									+ "select 'No customers missing information.' as 'Return Message'; "
								+ "else "
									+ "SELECT custID as 'Customers missing information' "
									+ "from Customers "
									+ "where phoneNum IS NULL; "
								+ "end if; "
							+ "END; ";
					
		
			
			Statement stmt = conn.createStatement();
			
			boolean storedProcResults = stmt.execute(proc);
			
			System.out.print("customersMissingContactInformation ran successfully");
			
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
	
	public static void callCustMissingInfo() {
		Connection conn;
		String call;
		
		try {
			conn = 
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "ill3wed!Sum");
			System.out.println("Connection Success");
			
			call = "CALL customersMissingContactInformation();";
			
			Statement stmt = conn.createStatement();
			
			ResultSet callResults = stmt.executeQuery(call);
			
		} catch (SQLException e) {
			System.out.println("Error : " + e);
		}
	}
	
}



