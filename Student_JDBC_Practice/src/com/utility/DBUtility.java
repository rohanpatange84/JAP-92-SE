package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtility {
	private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";
	private static final String URL = "jdbc:mysql://localhost:3306/jap92";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "7666";

	public static Connection getConnection() {

		Connection con = null;
		try {
			Class.forName(DRIVER_CLASS);
			con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

		} catch (Exception e) {
			System.out.println("While Connection..." + e);
		}

		return con;

	}

}
