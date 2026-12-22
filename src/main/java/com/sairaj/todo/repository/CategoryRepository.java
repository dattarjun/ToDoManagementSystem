package com.sairaj.todo.repository; // Identifies the package in which this interface belongs.

import com.sairaj.todo.entity.Category; // We need to tell the repository which entity it will manage.
import org.springframework.data.jpa.repository.JpaRepository; // This imports the Spring Data JPA interface that provides standard database operations.

// Repository contract for Category database operations (Spring auto-generates the SQL implementation)
// - public: Accessible by other classes (e.g., CategoryService)
// - interface: Blueprint with no method bodies; Spring creates the real class behind the scenes
// - extends JpaRepository: Inherits standard CRUD methods (save, findAll, findById, deleteById)
// - <Category, Long>: Manages the 'Category' entity, whose primary key ('private Long id') is of type Long
public interface CategoryRepository
        extends JpaRepository<Category, Long> {

}
