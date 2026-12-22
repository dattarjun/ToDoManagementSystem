
package com.sairaj.todo.service;

import com.sairaj.todo.entity.Category;
import com.sairaj.todo.entity.Task;
import com.sairaj.todo.repository.CategoryRepository;
import com.sairaj.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final CategoryRepository categoryRepository;

    public TaskService(
            TaskRepository taskRepository,
            CategoryRepository categoryRepository) {
        this.taskRepository = taskRepository;
        this.categoryRepository = categoryRepository;
    }

    // CREATE
    public Task createTask(
            String title,
            String description,
            Long categoryId) {

        String cleanTitle = validateTitle(title);

        Category category = getCategory(categoryId);

        Task task = new Task(
                cleanTitle,
                cleanDescription(description),
                category
        );

        return taskRepository.save(task);
    }

    // READ ALL
    @Transactional(readOnly = true)
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // READ ONE
    @Transactional(readOnly = true)
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Task not found with ID: " + id
                        ));
    }

    // READ BY CATEGORY
    @Transactional(readOnly = true)
    public List<Task> getTasksByCategory(Long categoryId) {

        getCategory(categoryId);

        return taskRepository.findByCategory_Id(categoryId);
    }

    // READ BY COMPLETION STATUS
    @Transactional(readOnly = true)
    public List<Task> getTasksByStatus(boolean completed) {
        return taskRepository.findByCompleted(completed);
    }

    // UPDATE
    @Transactional
    public Task updateTask(
            Long id,
            String title,
            String description,
            Long categoryId) {

        Task existing = getTaskById(id);

        Category category = getCategory(categoryId);

        existing.setTitle(validateTitle(title));
        existing.setDescription(cleanDescription(description));
        existing.setCategory(category);

        return taskRepository.save(existing);
    }

    // MARK COMPLETE / INCOMPLETE
    @Transactional
    public Task updateTaskStatus(Long id, boolean completed) {

        Task existing = getTaskById(id);

        existing.setCompleted(completed);

        return taskRepository.save(existing);
    }

    // DELETE
    @Transactional
    public void deleteTask(Long id) {

        Task existing = getTaskById(id);

        taskRepository.delete(existing);
    }

    private Category getCategory(Long categoryId) {

        if (categoryId == null) {
            throw new IllegalArgumentException(
                    "Please select a category"
            );
        }

        return categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Selected category does not exist"
                        ));
    }

    private String validateTitle(String title) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                    "Task title is required"
            );
        }

        String cleanTitle = title.trim();

        if (cleanTitle.length() > 150) {
            throw new IllegalArgumentException(
                    "Task title cannot exceed 150 characters"
            );
        }

        return cleanTitle;
    }

    private String cleanDescription(String description) {

        if (description == null || description.isBlank()) {
            return null;
        }

        String clean = description.trim();

        if (clean.length() > 1000) {
            throw new IllegalArgumentException(
                    "Task description cannot exceed 1000 characters"
            );
        }

        return clean;
    }
}
