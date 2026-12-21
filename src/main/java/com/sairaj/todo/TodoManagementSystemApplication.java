package com.sairaj.todo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


/*
 * @SpringBootApplication is a meta-annotation that combines three annotations:
 * 1. @SpringBootConfiguration (@Configuration): Marks this class as a source of bean definitions.
 * 2. @EnableAutoConfiguration: Automatically configures Spring beans based on JARs in the classpath (e.g., Tomcat, Spring MVC, JPA).
 * 3. @ComponentScan: Scans this package (com.susha_todo...) and its sub-packages for @Component, @Service, @Repository, and @Controller classes.
 */

@SpringBootApplication // Spring Boot Annotation.

public class TodoManagementSystemApplication {

    public static void main(String[] args) //This is the standard Java entry point. Java starts executing the application here.
    {
        // This starts the Spring application.
        //During startup, Spring Boot prepares the application context,
        // creates and connects the required Spring-managed objects (Beans),
        // and starts the embedded web server when web dependencies are present.
        SpringApplication.run(TodoManagementSystemApplication.class, args);
        // This is true for Spring Boot, while Spring has manual way of doing this
    }

}
