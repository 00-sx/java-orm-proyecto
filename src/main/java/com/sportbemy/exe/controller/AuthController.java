package com.sportbemy.exe.controller;

import com.sportbemy.exe.DTO.RegisterDTO;
import com.sportbemy.exe.Entity.Role;
import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Repository.RoleRepository;
import com.sportbemy.exe.Repository.UserRepository;
import com.sportbemy.exe.Service.PasswordService;
import com.sportbemy.exe.Service.PasswordValidationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordService passwordService;
    
    @Autowired
    private PasswordValidationService passwordValidationService;

    @GetMapping("/")
    public String root() {
        return "auth/login";
    }

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }
    
    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("registerDTO", new RegisterDTO());
        model.addAttribute("roles", roleRepository.findAll().stream()
            .filter(role -> !"ADMIN".equals(role.getName()))
            .toList());
        return "auth/register";
    }
    
    @PostMapping("/register")
    public String processRegister(@ModelAttribute RegisterDTO registerDTO, 
                                 RedirectAttributes redirectAttributes) {
        
        // Validar que las contraseñas coincidan
        if (!registerDTO.getPassword().equals(registerDTO.getConfirmPassword())) {
            redirectAttributes.addFlashAttribute("error", "Las contraseñas no coinciden");
            return "redirect:/register";
        }
        
        // Validar formato de contraseña
        if (!passwordValidationService.isValidPassword(registerDTO.getPassword())) {
            redirectAttributes.addFlashAttribute("error", passwordValidationService.getPasswordRequirements());
            return "redirect:/register";
        }
        
        // Verificar si el email ya existe
        if (userRepository.findByEmail(registerDTO.getEmail()) != null) {
            redirectAttributes.addFlashAttribute("error", "El email ya está registrado");
            return "redirect:/register";
        }
        
        // Crear nuevo usuario
        User newUser = new User();
        newUser.setName(registerDTO.getName());
        newUser.setEmail(registerDTO.getEmail());
        newUser.setUsername(registerDTO.getEmail()); // Username = email
        newUser.setPassword(passwordService.encodePassword(registerDTO.getPassword()));
        newUser.setDocument(registerDTO.getDocument());
        newUser.setPhone(registerDTO.getPhone());
        newUser.setPosition(registerDTO.getPosition());
        newUser.setPlayerStatus("activo");
        newUser.setEnabled(true);
        
        // Asignar rol
        Role role = roleRepository.findById(Long.parseLong(registerDTO.getRoleId())).orElse(null);
        newUser.setRole(role);
        
        userRepository.save(newUser);
        
        redirectAttributes.addFlashAttribute("success", "Usuario registrado exitosamente. Puedes iniciar sesión.");
        return "redirect:/login";
    }
}
