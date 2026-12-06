package p3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Delete {
	public static void main(String[] args) {

		int id = 5;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jap92", "root", "7666");
			String quary = "DELETE FROM STUDENT WHERE id =?";

			PreparedStatement ps = con.prepareStatement(quary);
			ps.setInt(1, id);

			int rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data DELETE SUCESS.....");
			}

		} catch (Exception e) {
			System.out.println("While DELETING Data...." + e);
		}

	}

}
