package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DBConnection {
	static Scanner s=new Scanner(System.in);
	public static void main (String [] args) throws SQLException {
		Connection conn = null;
		PreparedStatement stmt = conn.prepareStatement("SELECT * FROM student");
		try {
			System.out.print("Enter student id: ");
	        int id = s.nextInt();
	        System.out.print("Enter student name: ");
	        String name = s.next();
	        System.out.print("Enter age: ");
	        int age = s.nextInt();
	        System.out.print("Enter city: ");
	        String city = s.next();
			//1)load or register Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// 2)establish Connection
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_db","root","root");
//			System.out.println("Connection is Established ");
			// 3) Create Statement 
			PreparedStatement ps=c.prepareStatement("insert into movie values(?,?,?)");
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setInt(3, age);
			ps.setString(4,city);
			System.out.print("Data is saved");
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			
			
		}
	
	}

	public static Connection getConnection1() {
		// TODO Auto-generated method stub
		return null;
	}

	public static Connection getConnection2() {
		// TODO Auto-generated method stub
		return null;
	}

	public static Connection getConnection3() {
		// TODO Auto-generated method stub
		return null;
	}
}

