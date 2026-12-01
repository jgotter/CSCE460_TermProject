package term_project;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

public class PrintData {
	public static void printData(ResultSet results) {
		System.out.println();
		try {
			ResultSetMetaData data = results.getMetaData();
		
			for(int i = 1; i <= data.getColumnCount(); i++) {
				System.out.print(data.getColumnName(i) + "\t");
			}
			System.out.println();
		
			while(results.next()) {
				for(int i = 1; i <= data.getColumnCount(); i++) {
					System.out.print(results.getString(i) + "\t");
				}
				System.out.println();
			}

		}catch(Exception e) {
			System.out.println("Error Printing : " + e);
		}
	}

}
