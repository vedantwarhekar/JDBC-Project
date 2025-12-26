package com.example.studentapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.studentapp.model.Student;
import com.example.studentapp.util.DBConnection;

public class StudentDaoImplementation implements  StudentDAO{

	private Connection conn = DBConnection.getConnection();
	
	@Override
	public boolean addStudent(Student student) {
		String sql = "INSERT INTO students (name,email,age) VALUES (?,?,?)";
		try(PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1,student.getName());
			ps.setString(2, student.getEmail());
			ps.setInt(3, student.getAge());
			return ps.executeUpdate() > 0;
		}catch(SQLException e)
		{
			e.printStackTrace();
			return false;
		}
	}
	
	@Override
	public boolean updateStudent(Student student)
	{
		String sql = "UPDATE students SET name=?, email=?, age=? WHERE id=?";
		try(PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1, student.getName());
			ps.setString(2, student.getEmail());
			ps.setInt(3,student.getAge());
			ps.setInt(4, student.getId());
			return ps.executeUpdate() > 0;
		}catch(SQLException e)
		{
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean deleteStudent(int id) {
		String sql = "DELETE FROM students where id=?";
		try(PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		}catch(SQLException e)
		{
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Student getStudentById(int id) {
		String sql = "SELECT * FROM students WHERE id=?";
		try(PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age")
                );
			}
		}catch(SQLException e)
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Student> getAllStudents() {
		 List<Student> list = new ArrayList<>();
	        String sql = "SELECT * FROM students";
	        try (PreparedStatement ps = conn.prepareStatement(sql)) {
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                list.add(new Student(
	                        rs.getInt("id"),
	                        rs.getString("name"),
	                        rs.getString("email"),
	                        rs.getInt("age")
	                ));
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return list;
	}
}
