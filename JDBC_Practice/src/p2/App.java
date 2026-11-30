package p2;

import java.sql.SQLException;

public class App {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		StudentDAO dao = new StudentDAO();
		
		dao.addData(1, "Satyam", 78.20);
		dao.readData();
		dao.removeData(1);
		
		System.out.println("--------------------");
		dao.readData();
		
		dao.updateData(4,"Ram",78.20);
		System.out.println("--------------------");
		dao.readData();
		
		
		
	}

}
