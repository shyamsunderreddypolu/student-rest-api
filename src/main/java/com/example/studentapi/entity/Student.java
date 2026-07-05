package com.example.studentapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * The `@Entity` annotation specifies that this class is a JPA entity
 * and will be mapped to a database table.
 * 
 * The `@Table` annotation allows us to define the specific table name
 * in our MySQL database. If not specified, Spring/Hibernate defaults to the class name.
 */
@Entity
@Table(name = "students")
public class Student {

    /**
     * `@Id` marks this field as the Primary Key of the table.
     * 
     * `@GeneratedValue(strategy = GenerationType.IDENTITY)` indicates that 
     * the database will automatically generate the ID using the auto-increment feature.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * `@Column` maps the Java property to the table column name and properties.
     * nullable = false means this column cannot contain null values.
     */
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    /**
     * unique = true ensures that no two students can share the same email address.
     */
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "age", nullable = false)
    private Integer age;

    /**
     * Default No-Args Constructor.
     * Required by JPA/Hibernate to instantiate the object when fetching from the database.
     */
    public Student() {
    }

    /**
     * Parameterized Constructor (without id, as it is auto-incremented by the database).
     * Used for creating new Student instances to save in the database.
     */
    public Student(String firstName, String lastName, String email, Integer age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
    }

    // ===================================================================
    // Getters and Setters
    // ===================================================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    // ===================================================================
    // toString Method (Optional, useful for logging and debugging)
    // ===================================================================
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                '}';
    }
}
