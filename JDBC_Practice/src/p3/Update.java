package p3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


public class Update {
	public static void main(String[] args) {

		int id = 5;
		String name = "Rahul";
		double marks = 75;
		
		

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jap92","root","7666");
			String quary = "UPDATE student SET name = ?,marks=? WHERE id=?";

			PreparedStatement ps = con.prepareStatement(quary);

			ps.setString(1, name);
			ps.setDouble(2, marks);
			ps.setInt(3, id);

			int rowCount = ps.executeUpdate();
			
			if (rowCount > 0) {
				System.out.println("Data UPDATE SUCESS....");
			}

		} catch (Exception e) {
			System.out.println("While UPDATING DATA...."+e);
		}

	}

}
