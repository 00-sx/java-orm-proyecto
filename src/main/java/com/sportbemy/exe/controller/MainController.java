package com.sportbemy.exe.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    // Cambié la ruta raíz "/" por "/home" para evitar conflicto con AuthController
    @GetMapping("/home")
    public String home() {
        return "main/home"; // tu vista principal pública o dashboard si no es admin
    }
}
