package com.sportbemy.exe.controller;

import com.sportbemy.exe.Entity.*;
import com.sportbemy.exe.Repository.*;
import com.sportbemy.exe.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/deportista")
public class DeportistaController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private TrainingService trainingService;
    
    @Autowired
    private EvaluationService evaluationService;
    
    @Autowired
    private PaymentService paymentService;
    
    @Autowired
    private TournamentService tournamentService;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private TrainingRepository trainingRepository;
    
    @Autowired
    private EvaluationRepository evaluationRepository;
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
    private TournamentRepository tournamentRepository;
    
    @Autowired
    private TeamRepository teamRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private PasswordService passwordService;

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            String email = auth.getName();
            return userService.findByEmail(email);
        }
        return null;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        User currentUser = getCurrentUser();
        if (currentUser != null) {
            model.addAttribute("currentUser", currentUser);
            
            // Estadísticas del deportista
            long totalTrainings = trainingRepository.count();
            long upcomingTrainings = trainingService.countByDateAfter(LocalDate.now());
            long totalEvaluations = evaluationRepository.count();
            long totalPayments = paymentRepository.count();
            long totalTournaments = tournamentRepository.count();
            
            model.addAttribute("totalTrainings", totalTrainings);
            model.addAttribute("upcomingTrainings", upcomingTrainings);
            model.addAttribute("totalEvaluations", totalEvaluations);
            model.addAttribute("totalPayments", totalPayments);
            model.addAttribute("totalTournaments", totalTournaments);
        }
        return "deportista/dashboard";
    }

    // === MI PERFIL ===
    @GetMapping("/perfil")
    public String perfil(Model model) {
        User currentUser = getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", currentUser);
        return "deportista/perfil/view";
    }

    @GetMapping("/perfil/editar")
    public String editarPerfil(Model model) {
        User currentUser = getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", currentUser);
        model.addAttribute("teams", teamRepository.findAll());
        model.addAttribute("categories", categoryRepository.findAll());
        return "deportista/perfil/edit";
    }

    @PostMapping("/perfil/editar")
    public String actualizarPerfil(@RequestParam String name, @RequestParam String email,
                                  @RequestParam String document, @RequestParam String phone,
                                  @RequestParam String position,
                                  @RequestParam(required = false) String password) {
        User currentUser = getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        try {
            currentUser.setName(name);
            currentUser.setEmail(email);
            currentUser.setUsername(email);
            currentUser.setDocument(document);
            currentUser.setPhone(phone);
            currentUser.setPosition(position);
            
            if (password != null && !password.trim().isEmpty()) {
                currentUser.setPassword(passwordService.encodePassword(password));
            }
            
            userRepository.saveAndFlush(currentUser);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/deportista/perfil";
    }

    // === ENTRENAMIENTOS ===
    @GetMapping("/entrenamientos")
    public String entrenamientos(Model model) {
        User currentUser = getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        List<Training> trainings;
        if (currentUser.getTeam() != null) {
            // Mostrar entrenamientos del equipo del deportista
            trainings = trainingRepository.findAll().stream()
                .filter(t -> t.getTeam() != null && t.getTeam().getId().equals(currentUser.getTeam().getId()))
                .collect(java.util.stream.Collectors.toList());
        } else {
            // Mostrar todos los entrenamientos si no tiene equipo
            trainings = trainingRepository.findAll();
        }
        
        model.addAttribute("trainings", trainings);
        model.addAttribute("currentUser", currentUser);
        return "deportista/entrenamientos/list";
    }

    @GetMapping("/entrenamientos/{id}")
    public String verEntrenamiento(@PathVariable Long id, Model model) {
        Training training = trainingRepository.findById(id).orElse(null);
        if (training == null) {
            return "redirect:/deportista/entrenamientos";
        }
        model.addAttribute("training", training);
        return "deportista/entrenamientos/view";
    }

    // === EVALUACIONES ===
    @GetMapping("/evaluaciones")
    public String evaluaciones(Model model) {
        User currentUser = getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        List<Evaluation> evaluations = evaluationRepository.findAll().stream()
            .filter(e -> e.getUser() != null && e.getUser().getId().equals(currentUser.getId()))
            .collect(java.util.stream.Collectors.toList());
        
        model.addAttribute("evaluations", evaluations);
        model.addAttribute("currentUser", currentUser);
        return "deportista/evaluaciones/list";
    }

    @GetMapping("/evaluaciones/{id}")
    public String verEvaluacion(@PathVariable Long id, Model model) {
        Evaluation evaluation = evaluationRepository.findById(id).orElse(null);
        if (evaluation == null) {
            return "redirect:/deportista/evaluaciones";
        }
        
        User currentUser = getCurrentUser();
        // Verificar que la evaluación pertenece al usuario actual
        if (evaluation.getUser() == null || !evaluation.getUser().getId().equals(currentUser.getId())) {
            return "redirect:/deportista/evaluaciones";
        }
        
        model.addAttribute("evaluation", evaluation);
        return "deportista/evaluaciones/view";
    }

    // === PAGOS ===
    @GetMapping("/pagos")
    public String pagos(Model model) {
        User currentUser = getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        List<Payment> payments = paymentRepository.findAll().stream()
            .filter(p -> p.getUser() != null && p.getUser().getId().equals(currentUser.getId()))
            .collect(java.util.stream.Collectors.toList());
        
        model.addAttribute("payments", payments);
        model.addAttribute("currentUser", currentUser);
        return "deportista/pagos/list";
    }

    @GetMapping("/pagos/{id}")
    public String verPago(@PathVariable Long id, Model model) {
        Payment payment = paymentRepository.findById(id).orElse(null);
        if (payment == null) {
            return "redirect:/deportista/pagos";
        }
        
        User currentUser = getCurrentUser();
        // Verificar que el pago pertenece al usuario actual
        if (payment.getUser() == null || !payment.getUser().getId().equals(currentUser.getId())) {
            return "redirect:/deportista/pagos";
        }
        
        model.addAttribute("payment", payment);
        return "deportista/pagos/view";
    }

    // === TORNEOS ===
    @GetMapping("/torneos")
    public String torneos(Model model) {
        User currentUser = getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        List<Tournament> tournaments;
        if (currentUser.getCategory() != null) {
            // Mostrar torneos de la categoría del deportista
            tournaments = tournamentRepository.findAll().stream()
                .filter(t -> t.getCategory() != null && t.getCategory().getId().equals(currentUser.getCategory().getId()))
                .collect(java.util.stream.Collectors.toList());
        } else {
            // Mostrar todos los torneos si no tiene categoría
            tournaments = tournamentRepository.findAll();
        }
        
        model.addAttribute("tournaments", tournaments);
        model.addAttribute("currentUser", currentUser);
        return "deportista/torneos/list";
    }

    @GetMapping("/torneos/{id}")
    public String verTorneo(@PathVariable Long id, Model model) {
        Tournament tournament = tournamentRepository.findById(id).orElse(null);
        if (tournament == null) {
            return "redirect:/deportista/torneos";
        }
        model.addAttribute("tournament", tournament);
        return "deportista/torneos/view";
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {
        try {
            request.getSession().invalidate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/login?logout";
    }
}