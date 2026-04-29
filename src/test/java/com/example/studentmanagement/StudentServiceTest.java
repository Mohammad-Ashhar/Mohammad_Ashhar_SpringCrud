package com.example.studentmanagement;

import com.example.studentmanagement.exception.StudentNotFoundException;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.service.StudentServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    @Test
    void createStudent_shouldReturnSavedStudent() {
        Student input  = new Student(null, "Alice", "alice@example.com", "CS");
        Student saved  = new Student(1,    "Alice", "alice@example.com", "CS");

        when(studentRepository.save(any(Student.class))).thenReturn(saved);

        Student result = studentService.createStudent(input);

        assertNotNull(result.getId());
        assertEquals("Alice", result.getName());
        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    void getAllStudents_shouldReturnList() {
        List<Student> list = Arrays.asList(
                new Student(1, "Alice", "alice@example.com", "CS"),
                new Student(2, "Bob",   "bob@example.com",   "Math")
        );
        when(studentRepository.findAll()).thenReturn(list);

        List<Student> result = studentService.getAllStudents();

        assertEquals(2, result.size());
    }

    @Test
    void getStudentById_shouldReturnStudent_whenFound() {
        Student s = new Student(1, "Alice", "alice@example.com", "CS");
        when(studentRepository.findById(1)).thenReturn(Optional.of(s));

        Student result = studentService.getStudentById(1);

        assertEquals("Alice", result.getName());
    }

    @Test
    void getStudentById_shouldThrowStudentNotFound_whenMissing() {
        when(studentRepository.findById(999)).thenReturn(Optional.empty());

        StudentNotFoundException ex = assertThrows(
                StudentNotFoundException.class,
                () -> studentService.getStudentById(999));

        assertTrue(ex.getMessage().contains("999"));
    }

    @Test
    void updateStudent_shouldThrowStudentNotFound_whenMissing() {
        when(studentRepository.findById(999)).thenReturn(Optional.empty());

        Student update = new Student(null, "X", "x@example.com", "Y");
        assertThrows(StudentNotFoundException.class,
                () -> studentService.updateStudent(999, update));

        verify(studentRepository, never()).update(anyInt(), any(Student.class));
    }

    @Test
    void deleteStudent_shouldThrowStudentNotFound_whenMissing() {
        when(studentRepository.deleteById(999)).thenReturn(false);

        assertThrows(StudentNotFoundException.class,
                () -> studentService.deleteStudent(999));
    }

    @Test
    void deleteStudent_shouldSucceed_whenExists() {
        when(studentRepository.deleteById(1)).thenReturn(true);

        assertDoesNotThrow(() -> studentService.deleteStudent(1));
        verify(studentRepository, times(1)).deleteById(1);
    }
}
