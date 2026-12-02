package termProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class SQLQuery {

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
			String str1 = "SELECT Stock.locID as 'Location', count(Stock.itemNum) as 'Items Sold' "
					+ "from Stock, OrderDetails "
					+ "where Stock.itemNum = OrderDetails.itemNum AND "
					+ "Stock.locID = OrderDetails.locID "
					+ "group by Stock.locID "
					+ "order by count(Stock.itemNum) desc;";
			
			//Get employees under a manager
			String  str2 = "SELECT employeeID, managerID "
					+ "from Employee "
					+ "where managerID is not null; ";
			
			//Employee count by department
			String str3 = "SELECT Department.deptID as 'Department ID', count(Employee.employeeID) as 'Number of Employees' "
					+ "from Employee, Department "
					+ "where Employee.deptID = Department.deptID "
					+ "GROUP BY department.deptID; ";
			
			//Customers missing contact information -> Ex. Missing phone number
			String  str4 = "SELECT custID as 'Customer ID' "
					+ "from Customers "
					+ "where phoneNum IS NULL;";
			
			Statement stmt = conn.createStatement();
			
			boolean loop = true;
			while(loop) {
				System.out.print("====Question #1====\n");
				ResultSet rs1 = stmt.executeQuery(str1);
				while(rs1.next())
				{
					String location = rs1.getString("Location");
					String itemsSold = rs1.getString("Items Sold");
					
					System.out.println("Location: " + location);
					System.out.println("Items Sold: " + itemsSold);
				}
				
				System.out.print("====Question #2====\n");
				ResultSet rs2 = stmt.executeQuery(str2);
				while(rs2.next())
				{
					String employeeID = rs2.getString("employeeID");
					String managerID = rs2.getString("managerID");
					
					System.out.println("Employee ID: " + employeeID);
					System.out.println("Manager ID: " + managerID);
				}

				System.out.print("====Question #3====\n");
				ResultSet rs3 = stmt.executeQuery(str3);
				while(rs3.next())
				{
					String deptID = rs3.getString("Department ID");
					String employeeNum = rs3.getString("Number of Employees");
					
					System.out.println("Department: " + deptID);
					System.out.println("Number of Employees: " + employeeNum);
				}
				
				System.out.print("====Question #4====\n");
				ResultSet rs4 = stmt.executeQuery(str4);
				while(rs4.next())
				{
					String custID = rs4.getString("Customer ID");
					
					System.out.println("Customer missing phone number: " + custID);
				}
				loop=false;
			}
		}
		catch(Exception e)
		{
			System.out.println("Error: "+e);
		}

	}
}
