
package com.sairaj.todo.service;

import com.sairaj.todo.entity.Category;
import com.sairaj.todo.repository.CategoryRepository;
import com.sairaj.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final TaskRepository taskRepository;

    public CategoryService(
            CategoryRepository categoryRepository,
            TaskRepository taskRepository) {
        this.categoryRepository = categoryRepository;
        this.taskRepository = taskRepository;
    }

    // CREATE
    public Category createCategory(String name, String description) {

        String cleanName = validateName(name);

        if (categoryRepository.existsByNameIgnoreCase(cleanName)) {
            throw new IllegalArgumentException("Category already exists");
        }

        Category category = new Category(
                cleanName,
                cleanDescription(description)
        );

        return categoryRepository.save(category);
    }

    // READ ALL
    @Transactional(readOnly = true)
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // READ ONE
    @Transactional(readOnly = true)
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Category not found with ID: " + id
                        ));
    }

    // UPDATE
    @Transactional
    public Category updateCategory(
            Long id,
            String name,
            String description) {

        Category existing = getCategoryById(id);

        String cleanName = validateName(name);

        if (!existing.getName().equalsIgnoreCase(cleanName)
                && categoryRepository.existsByNameIgnoreCase(cleanName)) {
            throw new IllegalArgumentException(
                    "Another category already uses this name"
            );
        }

        existing.setName(cleanName);
        existing.setDescription(cleanDescription(description));

        return categoryRepository.save(existing);
    }

    // DELETE
    @Transactional
    public void deleteCategory(Long id) {

        Category existing = getCategoryById(id);

        if (taskRepository.existsByCategory_Id(id)) {
            throw new IllegalStateException(
                    "Cannot delete category. Reassign or delete its tasks first."
            );
        }

        categoryRepository.delete(existing);
    }

    private String validateName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Category name is required"
            );
        }

        return name.trim();
    }

    private String cleanDescription(String description) {
        return description == null || description.isBlank()
                ? null
                : description.trim();
    }
}
