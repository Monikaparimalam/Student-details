package com;
	import java.sql.*;
	import java.util.*;

	public class StudentDAO {

	    public void addStudent(Student s) {
	        String query = "INSERT INTO students(name, age, city) VALUES(?,?,?)";
	        try (Connection conn = DBConnection.getConnection1();
	             PreparedStatement ps = conn.prepareStatement(query)) {
	            ps.setString(1, s.getName());
	            ps.setInt(2, s.getAge());
	            ps.setString(3, s.getCity());
	            ps.executeUpdate();
	            System.out.println("✅ Student Added Successfully!");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public List<Student> getAllStudents() {
	        List<Student> list = new ArrayList<>();
	        String query = "SELECT * FROM students";
	        try (Connection conn = DBConnection.getConnection1();
	             Statement st = conn.createStatement();
	             ResultSet rs = st.executeQuery(query)) {
	            while (rs.next()) {
	                list.add(new Student(
	                    rs.getInt("id"),
	                    rs.getString("name"),
	                    rs.getInt("age"),
	                    rs.getString("city")
	                ));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }

	    public void updateStudent(int id, String name, int age, String city) {
	        String query = "UPDATE students SET name=?, age=?, city=? WHERE id=?";
	        try (Connection conn = DBConnection.getConnection2();
	             PreparedStatement ps = conn.prepareStatement(query)) {
	            ps.setString(1, name);
	            ps.setInt(2, age);
	            ps.setString(3, city);
	            ps.setInt(4, id);
	            ps.executeUpdate();
	            System.out.println("✅ Student Updated Successfully!");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public void deleteStudent(int id) {
	        String query = "DELETE FROM students WHERE id=?";
	        try (Connection conn = DBConnection.getConnection3();
	             PreparedStatement ps = conn.prepareStatement(query)) {
	            ps.setInt(1, id);
	            ps.executeUpdate();
	            System.out.println("✅ Student Deleted Successfully!");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}

