package com.example.studentapi.service;

import com.example.studentapi.entity.Student;
import com.example.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * The `@Service` annotation registers this class as a Spring Service bean.
 * This class contains the business logic for managing students and acts as a bridge
 * between the API Controller layer and the database Repository layer.
 */
@Service
public class StudentService {

    // Repository reference to communicate with the database
    private final StudentRepository studentRepository;

    /**
     * Constructor injection is the recommended way to inject dependencies in Spring.
     * Note: Since Spring 4.3, if a bean has only one constructor, the `@Autowired` 
     * annotation is optional and Spring automatically injects the dependency.
     */
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * 1. Create/Save Student (POST /students)
     * Business Logic: Check if a student with the same email already exists.
     * If yes, throw an exception. Otherwise, save the student to the database.
     */
    public Student saveStudent(Student student) {
        Optional<Student> existingStudent = studentRepository.findByEmail(student.getEmail());
        if (existingStudent.isPresent()) {
            throw new RuntimeException("Email already taken: " + student.getEmail());
        }
        return studentRepository.save(student);
    }

    /**
     * 2. Get All Students (GET /students)
     * Fetches all rows from the students table.
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * 3. Get Student By ID (GET /students/{id})
     * Fetches a student by their ID. If not found, throws a RuntimeException.
     */
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    }

    /**
     * 4. Update Student Details (PUT /students/{id})
     * Business Logic:
     * - Find the student by ID first.
     * - Check if the new email is already used by another student.
     * - Update the values and save the updated student entity.
     */
    public Student updateStudent(Long id, Student studentDetails) {
        // Step 1: Check if the student exists
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));

        // Step 2: Check if the new email is already taken by another student
        Optional<Student> studentWithSameEmail = studentRepository.findByEmail(studentDetails.getEmail());
        if (studentWithSameEmail.isPresent() && !studentWithSameEmail.get().getId().equals(id)) {
            throw new RuntimeException("Email already taken: " + studentDetails.getEmail());
        }

        // Step 3: Update fields
        existingStudent.setFirstName(studentDetails.getFirstName());
        existingStudent.setLastName(studentDetails.getLastName());
        existingStudent.setEmail(studentDetails.getEmail());
        existingStudent.setAge(studentDetails.getAge());

        // Step 4: Save the updated entity
        return studentRepository.save(existingStudent);
    }

    /**
     * 5. Delete Student (DELETE /students/{id})
     * Business Logic: Check if the student exists, then delete them.
     */
    public void deleteStudent(Long id) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
        studentRepository.delete(existingStudent);
    }
}
