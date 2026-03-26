package com.cambridge.jdbccrud;

	import java.sql.*;

	public class StudentDAO {

	    private String url = "jdbc:mysql://localhost:3306/student";
	    private String username = "root";
	    private String password = "Shashank@123";

	    // CREATE
	    public boolean addStudent(int id, String name, String email) {
	        boolean status = false;
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student","root","Shashank@123");

	            String query = "INSERT INTO student (id, name, email) VALUES (?, ?, ?)";
	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setInt(1, id);
	            ps.setString(2, name);
	            ps.setString(3, email);

	            int rows = ps.executeUpdate();
	            if (rows > 0) status = true;

	            ps.close();
	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return status;
	    }

	    // READ BY ID
	    public void getStudentById(int id) {
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection(url, username, password);

	            String query = "SELECT * FROM student WHERE id = ?";
	            PreparedStatement ps = con.prepareStatement(query);
	            ps.setInt(1, id);

	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                System.out.println("ID: " + rs.getInt("id"));
	                System.out.println("Name: " + rs.getString("name"));
	                System.out.println("Email: " + rs.getString("email"));
	            }

	            rs.close();
	            ps.close();
	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // READ ALL
	    public void getAllStudents() {
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student","root","Shashank@123");

	            String query = "SELECT * FROM student";
	            Statement stmt = con.createStatement();
	            ResultSet rs = stmt.executeQuery(query);

	            while (rs.next()) {
	                System.out.println("------------------");
	                System.out.println("ID: " + rs.getInt("id"));
	                System.out.println("Name: " + rs.getString("name"));
	                System.out.println("Email: " + rs.getString("email"));
	            }

	            rs.close();
	            stmt.close();
	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // UPDATE
	    public boolean updateStudentEmail(int id, String newEmail) {
	        boolean status = false;
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection(url, username, password);

	            String query = "UPDATE student SET email = ? WHERE id = ?";
	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setString(1, newEmail);
	            ps.setInt(2, id);

	            int rows = ps.executeUpdate();
	            if (rows > 0) status = true;

	            ps.close();
	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return status;
	    }

	    // DELETE
	    public boolean deleteStudent(int id) {
	        boolean status = false;
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student","root", "Shashank@123");

	            String query = "DELETE FROM student WHERE id = ?";
	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setInt(1, id);

	            int rows = ps.executeUpdate();
	            if (rows > 0) status = true;

	            ps.close();
	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return status;
	    }
	}


