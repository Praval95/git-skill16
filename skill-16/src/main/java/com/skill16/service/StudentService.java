package com.skill16.service;

import com.skill16.entity.Student;
import com.skill16.exception.StudentNotFoundException;
import com.skill16.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service layer for Student CRUD operations.
 * Handles business logic and database interactions.
 */
@Service
@RequiredArgsConstructor
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    /**
     * Retrieve all students from the database.
     *
     * @return List of all students
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Retrieve a student by ID.
     *
     * @param id the student ID
     * @return Student object if found
     * @throws StudentNotFoundException if student not found
     */
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student with ID " + id + " not found"));
    }

    /**
     * Create a new student.
     *
     * @param student the student object to save
     * @return saved Student object
     */
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    /**
     * Update an existing student.
     *
     * @param id the student ID to update
     * @param studentDetails the updated student details
     * @return updated Student object
     * @throws StudentNotFoundException if student not found
     */
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = getStudentById(id);
        
        if (studentDetails.getName() != null && !studentDetails.getName().isBlank()) {
            student.setName(studentDetails.getName());
        }
        
        if (studentDetails.getEmail() != null && !studentDetails.getEmail().isBlank()) {
            student.setEmail(studentDetails.getEmail());
        }
        
        if (studentDetails.getCourse() != null && !studentDetails.getCourse().isBlank()) {
            student.setCourse(studentDetails.getCourse());
        }
        
        return studentRepository.save(student);
    }

    /**
     * Delete a student by ID.
     *
     * @param id the student ID to delete
     * @throws StudentNotFoundException if student not found
     */
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        studentRepository.delete(student);
    }

}
