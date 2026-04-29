package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import java.util.List;


public interface StudentService {

    Student       createStudent(Student student);
    List<Student> getAllStudents();
    Student       getStudentById(int id);
    Student       updateStudent(int id, Student student);
    void          deleteStudent(int id);
}
