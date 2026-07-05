package com.example.studentapi.controller;

import com.example.studentapi.entity.Student;
import com.example.studentapi.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * The `@RestController` annotation combines `@Controller` and `@ResponseBody`.
 * It flags this class as a REST Controller, meaning that return values from methods
 * will be automatically converted to JSON format and written into the HTTP response body.
 * 
 * The `@RequestMapping("/students")` defines the base URL prefix for all API routes in this controller.
 * In this case, all endpoints will start with `/students`.
 */
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    /**
     * Dependency injection of StudentService via constructor.
     */
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * 1. CREATE Student (POST /students)
     * `@PostMapping` maps HTTP POST requests to this method.
     * `@RequestBody` deserializes the incoming JSON body from the client into a Student object.
     * 
     * ResponseEntity represents the entire HTTP response (headers, body, and status code).
     * If saving is successful, we return the saved Student object and HTTP Status 201 (Created).
     * If an error occurs (like a duplicate email), we catch it and return the error message with HTTP Status 400 (Bad Request).
     */
    @PostMapping
    public ResponseEntity<?> createStudent(@RequestBody Student student) {
        try {
            Student savedStudent = studentService.saveStudent(student);
            return new ResponseEntity<>(savedStudent, HttpStatus.CREATED); // 201 Created
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST); // 400 Bad Request
        }
    }

    /**
     * 2. GET ALL Students (GET /students)
     * `@GetMapping` maps HTTP GET requests to this method.
     * Returns a list of all students with HTTP Status 200 (OK).
     */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.OK); // 200 OK
    }

    /**
     * 3. GET Student By ID (GET /students/{id})
     * `{id}` is a template variable in the path.
     * `@PathVariable` binds the `{id}` placeholder from the URL (e.g., /students/1) 
     * to the `Long id` method parameter.
     * 
     * If the student is found, returns the Student object and 200 OK.
     * If not found, returns the error message and HTTP Status 404 (Not Found).
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        try {
            Student student = studentService.getStudentById(id);
            return new ResponseEntity<>(student, HttpStatus.OK); // 200 OK
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND); // 404 Not Found
        }
    }

    /**
     * 4. UPDATE Student (PUT /students/{id})
     * `@PutMapping` maps HTTP PUT requests to this method, which is used to update resources.
     * 
     * Binds the URL ID placeholder and reads the new JSON details from the request body.
     * Returns the updated Student and 200 OK if successful, or 400 Bad Request if error occurs.
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        try {
            Student updatedStudent = studentService.updateStudent(id, studentDetails);
            return new ResponseEntity<>(updatedStudent, HttpStatus.OK); // 200 OK
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST); // 400 Bad Request
        }
    }

    /**
     * 5. DELETE Student (DELETE /students/{id})
     * `@DeleteMapping` maps HTTP DELETE requests to this method.
     * 
     * Deletes the student from the database and returns a success message.
     * If the student is not found, returns 404 Not Found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        try {
            studentService.deleteStudent(id);
            return new ResponseEntity<>("Student deleted successfully with ID: " + id, HttpStatus.OK); // 200 OK
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND); // 404 Not Found
        }
    }
}
