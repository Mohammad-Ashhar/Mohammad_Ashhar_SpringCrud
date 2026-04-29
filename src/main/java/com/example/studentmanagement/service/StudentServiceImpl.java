package com.example.studentmanagement.service;

import com.example.studentmanagement.exception.StudentNotFoundException;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    @Override
    @Transactional
    public Student createStudent(Student student) {
        student.setId(null); 
        return studentRepository.save(student);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }


    @Override
    @Transactional(readOnly = true)
    public Student getStudentById(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }


    @Override
    @Transactional
    public Student updateStudent(int id, Student student) {
        studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        Student updated = studentRepository.update(id, student);
        if (updated == null) {
            throw new StudentNotFoundException(id);
        }
        return updated;
    }

    @Override
    @Transactional
    public void deleteStudent(int id) {
        boolean deleted = studentRepository.deleteById(id);
        if (!deleted) {
            throw new StudentNotFoundException(id);
        }
    }
}
