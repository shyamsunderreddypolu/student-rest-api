package com.example.studentapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The `@SpringBootApplication` annotation is the heart of a Spring Boot project.
 * It is a convenience annotation that combines three essential annotations:
 * 
 * 1. `@Configuration`: Declares this class as a source of bean definitions.
 * 2. `@EnableAutoConfiguration`: Tells Spring Boot to automatically configure the beans and environment 
 *    based on the libraries we added in `pom.xml` (like setting up JDBC database connection pools automatically).
 * 3. `@ComponentScan`: Directs Spring to scan the current package (`com.example.studentapi`) and all of its 
 *    sub-packages (`entity`, `repository`, `service`, `controller`) for components, services, repositories, and controllers.
 */
@SpringBootApplication
public class StudentApiApplication {

    public static void main(String[] args) {
        // Starts the entire Spring Boot framework, boot-straps Tomcat web server, and deploys our code.
        SpringApplication.run(StudentApiApplication.class, args);
    }
}
