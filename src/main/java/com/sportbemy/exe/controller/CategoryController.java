package com.sportbemy.exe.controller;

import com.sportbemy.exe.DTO.CategoryDTO;
import com.sportbemy.exe.Service.CategoryService;
import com.sportbemy.exe.spec.CategorySpecification;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // ======================= VISTAS =========================

    @GetMapping
    public String listCategories(CategorySpecification.CategorySearchCriteria criteria, Model model) {
        List<CategoryDTO> categories;

        if (criteria != null && ((criteria.getName() != null && !criteria.getName().isEmpty())
                || (criteria.getDescription() != null && !criteria.getDescription().isEmpty()))) {
            categories = categoryService.findByCriteria(criteria.getName(), criteria.getDescription());
        } else {
            categories = categoryService.listAll();
        }

        model.addAttribute("categories", categories);
        model.addAttribute("criteria", criteria);
        return "categories/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("categoryDTO", new CategoryDTO());
        return "categories/form";
    }

    @PostMapping
    public String saveCategory(@Valid @ModelAttribute("categoryDTO") CategoryDTO dto,
                               BindingResult result, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "categories/form";
        }

        categoryService.create(dto);
        redirect.addFlashAttribute("success", "Categoría creada correctamente.");
        return "redirect:/categories";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirect) {
        CategoryDTO dto = categoryService.getById(id);
        if (dto == null) {
            redirect.addFlashAttribute("error", "Categoría no encontrada.");
            return "redirect:/categories";
        }
        model.addAttribute("categoryDTO", dto);
        return "categories/form";
    }

    @PostMapping("/{id}/delete")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            categoryService.delete(id);
            redirect.addFlashAttribute("success", "Categoría eliminada correctamente.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al eliminar categoría: " + e.getMessage());
        }
        return "redirect:/categories";
    }
}

