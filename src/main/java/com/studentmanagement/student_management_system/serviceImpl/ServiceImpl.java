package com.studentmanagement.student_management_system.serviceImpl;

import com.studentmanagement.student_management_system.entity.Student;
import com.studentmanagement.student_management_system.repository.StudentRepository;
import com.studentmanagement.student_management_system.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceImpl implements StudentService {
    @Autowired
    private StudentRepository studentRepository;

     @Override

    public List<Student> getAllStudents(){
        List<Student> list =  studentRepository.findAll();
        return list;

    }
    @Override
    public Student saveStudent(Student student){
         return studentRepository.save(student);
    }

    @Override
    public Student getById(int id){
         return studentRepository.findById(id)
                 .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
     }
     @Override
    public void deleteById(int id){
         studentRepository.deleteById(id);
     }

}
