package com.example.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;
import com.example.model.*;

public class StudentDao {
	
	String jdbcURL = "jdbc:mysql://localhost:3306/student2025";
	String jdbcUsername = "root" , jdbcPassword="Rutuja@123";
	String jdbcDriver = "com.mysql.cj.jdbc.Driver";
	
	public StudentDao()
	{
		try
		{
			Class.forName(jdbcDriver);
		}
		catch(ClassNotFoundException e)
		{
			e.printStackTrace();
		}
	}
	
	public void insertStudent(Student s) throws SQLException
	{
		String sql="insert into student(name,email,course,phone) values(?,?,?,?)";
	
	try(Connection conn = DriverManager.getConnection(jdbcURL,jdbcUsername,jdbcPassword);
			PreparedStatement stmt = conn.prepareStatement(sql))
	{
		
	    stmt.setString(1,s.getName());
	    stmt.setString(2,s.getEmail());
	    stmt.setString(3,s.getCourse());
	    stmt.setString(4,s.getPhone());
	    stmt.executeUpdate();
		
	   }
    }
	

			public void updateStudent(Student s) throws SQLException {
			    String sql = "UPDATE student SET name=?, email=?, course=?, phone=? WHERE id=?";
			    try (Connection conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
			         PreparedStatement stmt = conn.prepareStatement(sql)) {
			        stmt.setString(1, s.getName());
			        stmt.setString(2, s.getEmail());
			        stmt.setString(3, s.getCourse());
			        stmt.setString(4, s.getPhone());
			        stmt.setInt(5, s.getId());
			        stmt.executeUpdate();
			    }
			}

			public void deleteStudent(int id) throws SQLException {
			    String sql = "DELETE FROM student WHERE id=?";
			    try (Connection conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
			         PreparedStatement stmt = conn.prepareStatement(sql)) {
			        stmt.setInt(1, id);
			        stmt.executeUpdate();
			    }
			}
	

	
   
	public List<Student> listAllStudents() throws SQLException{

		List<Student> list = new ArrayList<>();

		String sql="SELECT * FROM student";

		try(Connection cn= DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
				Statement st=cn.createStatement();
				ResultSet rs= st.executeQuery(sql)){
			while(rs.next()) {
				Student s= new Student();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				s.setCourse(rs.getString("course"));
				s.setPhone(rs.getString("phone"));
				list.add(s);
			}
		}
		return list;
	}


public Student getStudent(int id) throws SQLException {
    Student student = null;
    String sql = "SELECT * FROM student WHERE id = ?";
    try (Connection conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            student = new Student();
            student.setId(rs.getInt("id"));
            student.setName(rs.getString("name"));
            student.setEmail(rs.getString("email"));
            student.setCourse(rs.getString("course"));
            student.setPhone(rs.getString("phone"));
        }
    }
    return student;
}
}
