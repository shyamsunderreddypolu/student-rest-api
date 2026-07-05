package com.example.studentapi.repository;

import com.example.studentapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * The `@Repository` annotation tells Spring that this interface is a repository component
 * representing the Data Access Layer (Repository Layer).
 * 
 * JpaRepository accepts two parameters:
 * 1. The Entity type (Student)
 * 2. The Primary Key type (Long)
 * 
 * Extending JpaRepository provides us with built-in methods like:
 * - save(Student) -> Create or Update a student
 * - findAll() -> Get all students
 * - findById(Long) -> Get a student by ID
 * - deleteById(Long) -> Delete a student by ID
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Custom Query Method: findByEmail.
     * Spring Data JPA uses "Query Methods" convention. It parses the method name 
     * 'findBy' + 'Email' and generates the SQL query automatically:
     * "SELECT * FROM students WHERE email = ?"
     * 
     * We wrap it in an `Optional<Student>` because a student with that email 
     * might or might not exist in the database.
     */
    Optional<Student> findByEmail(String email);
}
