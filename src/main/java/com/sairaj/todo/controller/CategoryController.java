
package com.sairaj.todo.controller;

import com.sairaj.todo.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // DISPLAY CATEGORIES
    @GetMapping
    public String showCategories(Model model) {
        model.addAttribute("categories",
                categoryService.getAllCategories());

        return "categories";
    }

    // CREATE CATEGORY
    @PostMapping
    public String createCategory(
            @RequestParam String name,
            @RequestParam(required = false) String description,
            Model model) {

        try {
            categoryService.createCategory(name, description);
            return "redirect:/categories";

        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("categories",
                    categoryService.getAllCategories());

            return "categories";
        }
    }

    // UPDATE CATEGORY
    @PostMapping("/{id}/update")
    public String updateCategory(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam(required = false) String description,
            Model model) {

        try {
            categoryService.updateCategory(id, name, description);
            return "redirect:/categories";

        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("categories",
                    categoryService.getAllCategories());

            return "categories";
        }
    }

    // DELETE CATEGORY
    @PostMapping("/{id}/delete")
    public String deleteCategory(
            @PathVariable Long id,
            Model model) {

        try {
            categoryService.deleteCategory(id);
            return "redirect:/categories";

        } catch (IllegalArgumentException | IllegalStateException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("categories",
                    categoryService.getAllCategories());

            return "categories";
        }
    }
}
