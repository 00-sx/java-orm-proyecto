package com.sportbemy.exe.controller;

import com.sportbemy.exe.DTO.UserDTO;
import com.sportbemy.exe.Service.UserService;
import com.sportbemy.exe.spec.UserSpecification;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class UserController {

    private final UserService userService;

    // Constructor para inyección de dependencias
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ============================================================
    // ===  SECCIÓN API JSON (/api/users/...) ====================
    // ============================================================

    @GetMapping(value = "/api/users/all", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<List<UserDTO>> getAllUsersApi() {
        List<UserDTO> users = userService.listAll();
        return ResponseEntity.ok(users);
    }

    @GetMapping(value = "/api/users/{userId}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<UserDTO> getUserByIdApi(@PathVariable Long userId) {
        UserDTO user = userService.getById(userId);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    @PostMapping(value = "/api/users/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<UserDTO> createUserApi(@Valid @RequestBody UserDTO userDTO) {
        UserDTO saved = userService.create(userDTO);
        return ResponseEntity.ok(saved);
    }

    @PutMapping(value = "/api/users/{userId}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<UserDTO> updateUserApi(@PathVariable Long userId, @Valid @RequestBody UserDTO userDTO) {
        UserDTO updated = userService.update(userId, userDTO);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/api/users/{userId}")
    @ResponseBody
    public ResponseEntity<Void> deleteUserApi(@PathVariable Long userId) {
        userService.delete(userId);
        return ResponseEntity.noContent().build();
    }

    // ============================================================
    // ===  SECCIÓN VISTAS THYMELEAF (/users/...) ================
    // ============================================================

    @GetMapping("/users")
    public String listUsersView(UserSpecification.UserSearchCriteria criteria, Model model) {
        List<UserDTO> users;

        if (criteria != null && (
                (criteria.getName() != null && !criteria.getName().isEmpty()) ||
                        (criteria.getEmail() != null && !criteria.getEmail().isEmpty()) ||
                        (criteria.getRole() != null && !criteria.getRole().isEmpty())
        )) {
            users = userService.findUsersByCriteria(criteria);
        } else {
            users = userService.listAll();
        }

        model.addAttribute("users", users);
        model.addAttribute("criteria", criteria);
        return "users/list";
    }

    @GetMapping("/users/new")
    public String showCreateForm(Model model) {
        model.addAttribute("userDTO", new UserDTO());
        return "users/form";
    }

    @PostMapping("/users")
    public String saveUserView(
            @Valid @ModelAttribute("userDTO") UserDTO userDTO,
            BindingResult result,
            RedirectAttributes redirect) {

        if (result.hasErrors()) {
            return "users/form";
        }

        userService.create(userDTO);
        redirect.addFlashAttribute("success", "Usuario creado correctamente.");
        return "redirect:/users";
    }

    @GetMapping("/users/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirect) {
        UserDTO user = userService.getById(id);
        if (user == null) {
            redirect.addFlashAttribute("error", "Usuario no encontrado.");
            return "redirect:/users";
        }
        model.addAttribute("userDTO", user);
        return "users/form";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUserView(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            userService.delete(id);
            redirect.addFlashAttribute("success", "Usuario eliminado correctamente.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al eliminar usuario: " + e.getMessage());
        }
        return "redirect:/users";
    }
}

