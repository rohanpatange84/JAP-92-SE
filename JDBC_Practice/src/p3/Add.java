package p3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Add {
	public static void main(String[] args) {

		int id = 5;
		String name = "Sandip";
		double marks = 45;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jap92", "root", "7666");

			String quary = "INSERT INTO STUDENT(id,name,marks) VALUES(?,?,?)";

			PreparedStatement ps = con.prepareStatement(quary);

			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setDouble(3, marks);

			int rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data ADD Sucess...");
			}

		} catch (Exception e) {
			System.out.println("While ADDING....");
		}
		
		

	}

}
