
package com.sairaj.todo.controller;

import com.sairaj.todo.service.CategoryService;
import com.sairaj.todo.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final CategoryService categoryService;

    public TaskController(
            TaskService taskService,
            CategoryService categoryService) {
        this.taskService = taskService;
        this.categoryService = categoryService;
    }

    // DISPLAY TASKS
    @GetMapping
    public String showTasks(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Boolean completed,
            Model model) {

        if (categoryId != null && completed != null) {
            model.addAttribute("tasks",
                    taskService.getTasksByCategory(categoryId)
                            .stream()
                            .filter(task -> task.isCompleted() == completed)
                            .toList());

        } else if (categoryId != null) {
            model.addAttribute("tasks",
                    taskService.getTasksByCategory(categoryId));

        } else if (completed != null) {
            model.addAttribute("tasks",
                    taskService.getTasksByStatus(completed));

        } else {
            model.addAttribute("tasks",
                    taskService.getAllTasks());
        }

        model.addAttribute("categories",
                categoryService.getAllCategories());

        model.addAttribute("selectedCategory", categoryId);
        model.addAttribute("selectedStatus",
                completed == null ? "" : completed.toString());

        return "tasks";
    }

    // CREATE TASK
    @PostMapping
    public String createTask(
            @RequestParam String title,
            @RequestParam(required = false) String description,
            @RequestParam Long categoryId,
            Model model) {

        try {
            taskService.createTask(title, description, categoryId);
            return "redirect:/tasks";

        } catch (IllegalArgumentException ex) {
            return showTasksWithError(model, ex.getMessage());
        }
    }

    // UPDATE TASK
    @PostMapping("/{id}/update")
    public String updateTask(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam(required = false) String description,
            @RequestParam Long categoryId,
            Model model) {

        try {
            taskService.updateTask(id, title, description, categoryId);
            return "redirect:/tasks";

        } catch (IllegalArgumentException ex) {
            return showTasksWithError(model, ex.getMessage());
        }
    }

    // MARK TASK COMPLETE / INCOMPLETE
    @PostMapping("/{id}/status")
    public String updateStatus(
            @PathVariable Long id,
            @RequestParam boolean completed) {

        taskService.updateTaskStatus(id, completed);

        return "redirect:/tasks";
    }

    // DELETE TASK
    @PostMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);

        return "redirect:/tasks";
    }

    private String showTasksWithError(Model model, String error) {

        model.addAttribute("error", error);
        model.addAttribute("tasks", taskService.getAllTasks());
        model.addAttribute("categories",
                categoryService.getAllCategories());

        model.addAttribute("selectedCategory", null);
        model.addAttribute("selectedStatus", "");

        return "tasks";
    }
}
