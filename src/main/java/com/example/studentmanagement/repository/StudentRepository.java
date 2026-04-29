package com.example.studentmanagement.repository;

import com.example.studentmanagement.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    Student           save(Student student);
    List<Student>     findAll();
    Optional<Student> findById(int id);
    Student           update(int id, Student student);
    boolean           deleteById(int id);
}
