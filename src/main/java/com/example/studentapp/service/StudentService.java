package com.example.studentapp.service;

import java.util.List;

import com.example.studentapp.dao.StudentDAO;
import com.example.studentapp.dao.StudentDaoImplementation;
import com.example.studentapp.model.Student;

public class StudentService {

	private StudentDAO studentDAO = new StudentDaoImplementation();

    public boolean addStudent(Student student) {
        return studentDAO.addStudent(student);
    }

    public boolean updateStudent(Student student) {
        return studentDAO.updateStudent(student);
    }

    public boolean deleteStudent(int id) {
        return studentDAO.deleteStudent(id);
    }

    public Student getStudentById(int id) {
        return studentDAO.getStudentById(id);
    }

    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }
}
