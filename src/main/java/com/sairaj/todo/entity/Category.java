
package com.sairaj.todo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

//@Entity This annotation tells JPA:
        //"This Java class represents an entity that should be managed for database persistence."
       // Without it, Hibernate will not treat this class as a JPA entity.
@Entity
//This specifies the database table name.
//        Our Java class is called Category, but we explicitly want the database table to be called categories.
@Table(name = "categories")

public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //It tells the persistence provider to use database-generated identity values for the primary key.
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    // nullable = false	Name cannot be NULL
    // unique = true	Duplicate names are not allowed
    // length = 100	Maximum column length is 100 characters
    private String name;

    @Column(length = 500)
    private String description;


    // Why private datatype
// This is an example of encapsulation in Java OOP.
// We do not normally allow unrestricted access to an object's internal data.
// Instead, we provide methods called getters and setters.


// Default constructor required by JPA
    public Category() {
    }

    // Parameterized constructor
    public Category(String name, String description)
//    JPA providers such as Hibernate require an accessible no-argument constructor to instantiate entity objects.
//    We have also added a parameterized constructor for convenience when creating objects ourselves.

    {
        this.name = name;
        this.description = description;
    }

    // Getter and Setter for id
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for description
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
