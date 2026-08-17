package com.studentmanagement.student_management_system.service;

import com.studentmanagement.student_management_system.entity.Student;

import java.util.List;

public interface StudentService {
    public List<Student> getAllStudents();
    public Student saveStudent(Student student);
    public Student getById(int id);
    public void deleteById(int id);
}
