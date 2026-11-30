package p2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

	public static void addData(int id, String name, double marks) throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jap92", "root", "7666");

		String quary = "insert into student(id,name,marks)value(?,?,?)";

		PreparedStatement ps = con.prepareStatement(quary);

		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setDouble(3, marks);

		int rowCount = ps.executeUpdate();

		if (rowCount > 0) {
			System.out.println("Data ADD SUCESS...");
		}

	}

	public static void removeData(int id) throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jap92", "root", "7666");

		String quary = "delete from student where id = ?";

		PreparedStatement ps = con.prepareStatement(quary);

		ps.setInt(1, id);

		int rowCount = ps.executeUpdate();

		if (rowCount > 0) {
			System.out.println("Data DELETE SUCESS...");
		}

	}

	public static void readData() throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jap92","root","7666");

		String quary = "select id,name,marks from student;";

		PreparedStatement ps = con.prepareStatement(quary);

		ResultSet rs = ps.executeQuery();

		while (rs.next()) {
			System.out.println(rs.getInt(1) + " " + rs.getString(2)+" "+rs.getDouble(3));
		}

	}

	public static void updateData(int id, String name, double marks) throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jap92","root","7666");

		String quary = "update student set name=?,marks=? where id=?";

		PreparedStatement ps = con.prepareStatement(quary);

		ps.setString(1, name);
		ps.setDouble(2, marks);
		ps.setInt(3, id);
		
		int rowCount = ps.executeUpdate();
		
		if(rowCount>0) {
			System.out.println("Data UPDATE SUCESS...");
		}

	}

}
