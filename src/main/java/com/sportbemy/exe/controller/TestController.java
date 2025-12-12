package com.sportbemy.exe.controller;

import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TestController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/test-admin")
    public String testAdmin(HttpSession session) {
        // Simular usuario admin para pruebas
        session.setAttribute("userRole", "admin");
        return "redirect:/admin/dashboard";
    }
    
    @GetMapping("/debug-user")
    @ResponseBody
    public String debugUser() {
        try {
            User user = userRepository.findByEmail("admin@sportbemy.com");
            if (user != null) {
                return "Usuario encontrado: " + user.getEmail() + ", Password: " + user.getPassword() + ", Role: " + (user.getRole() != null ? user.getRole().getName() : "null");
            } else {
                return "Usuario NO encontrado";
            }
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}