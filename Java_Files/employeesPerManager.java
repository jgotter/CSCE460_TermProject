package termProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class employeesPerManager {

	public static void main(String[] args) {
		
		Connection conn;
		
		try
		{
			//1. Driver loading and DB connection
			conn =
					DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "ill3wed!Sum");
					System.out.println("Connection Success");
					
				String proc = "CREATE PROCEDURE employeesPerManager() "
						+ "BEGIN "
							+ "declare i int default 1; "
							+ "declare managerCount int; "
							+ "declare labelLoop varchar(45); "
							+ "select concat('Employees under Manager E0000', i) "
							+ "into labelLoop; "
							+ "select count(employeeID) "
							+ "into managerCount "
							+ "from Employee "
							+ "where employeeID in ( "
							+ "select managerID "
							+ "from Employee); "
							+ "SELECT managerID as 'Manager ID', count(employeeID) "
							+ "from Employee "
							+ "where managerID is not null "
							+ "group by managerID; "
							+ "while(i <= managerCount) do "
								+ "SELECT employeeID as 'Employees Under Manager' "
								+ "from Employee "
								+ "where managerID is not null and managerID = concat('E0000', i); "
								+ "set i = i + 1; "
							+ "end while; "
						+ "END; ";
		
			
			Statement stmt = conn.createStatement();

			boolean storedProcResults = stmt.execute(proc);
			
			System.out.print("employeesPerManager ran successfully");
			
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
	
	public static void callEmployeesPerManager() {
		Connection conn;
		String call;
		
		try {
			conn = 
			DriverManager.getConnection("jdbc:mysql://localhost:3306/target", "root", "ill3wed!Sum");
			System.out.println("Connection Success");
			
			call = "CALL employeesPerManager();";
			
			Statement stmt = conn.createStatement();
			
			ResultSet callResults = stmt.executeQuery(call);
			
		} catch (SQLException e) {
			System.out.println("Error : " + e);
		}
	}
	
}

