package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.model.Student;
import com.utility.DBUtility;

public class StudentDAO {

	public static void addStudent(Student s1) {

		String quary = "INSERT INTO student(id,name,marks)VALUE(?,?,?)";
		try (Connection con = DBUtility.getConnection(); PreparedStatement ps = con.prepareStatement(quary);) {

			ps.setInt(1, s1.getId());
			ps.setString(2, s1.getName());
			ps.setDouble(3, s1.getMarks());

			int rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data ADD SUCESS...");
			}

		} catch (Exception e) {
			System.out.println("While ADDING...." + e);
		}

	}

	public static void removeStudent(int id) {
		String quary = "DELETE FROM student WHERE id=?";

		try (Connection con = DBUtility.getConnection(); PreparedStatement ps = con.prepareStatement(quary)) {

			ps.setInt(1, id);

			int rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data REMOVE SUCESS...");
			}

		} catch (Exception e) {
			System.out.println("While REMOVEING...." + e);
		}

	}

	public static void updateStudent(Student s1) {

		String quary = "UPDATE STUDENT SET name=?,marks=? WHERE id = ?";

		try (Connection con = DBUtility.getConnection(); PreparedStatement ps = con.prepareStatement(quary)) {

			ps.setString(1, s1.getName());
			ps.setDouble(2, s1.getMarks());
			ps.setInt(3, s1.getId());

			int rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data UPDATE SUCESS...");
			}

		} catch (Exception e) {
			System.out.println("While UPDATING....");
		}
	}

	public static void readStudent() {
		String quary = "SELECT * FROM student";

		try (Connection con = DBUtility.getConnection();
				PreparedStatement ps = con.prepareStatement(quary);
				ResultSet rs = ps.executeQuery()) {
			System.out.println("---------------------------");
			System.out.println(String.format("%-5s %-10s %-5s", "ID", "NAME", "MARKS"));
			System.out.println("---------------------------");
			while (rs.next()) {
				System.out.println(
						String.format("%-5d %-10s %-5f", rs.getInt("id"), rs.getString("name"), rs.getDouble("marks")));
			}
			System.out.println("---------------------------");
		} catch (Exception e) {
			System.out.println("While READING...." + e);
		}
	}

}
