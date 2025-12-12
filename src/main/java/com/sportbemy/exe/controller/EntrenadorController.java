package com.sportbemy.exe.controller;

import com.sportbemy.exe.Entity.*;
import com.sportbemy.exe.Repository.*;
import com.sportbemy.exe.Service.*;
import com.sportbemy.exe.spec.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
@RequestMapping("/entrenador")
public class EntrenadorController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private TeamService teamService;
    
    @Autowired
    private CategoryService categoryService;
    
    @Autowired
    private TrainingService trainingService;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private TeamRepository teamRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private TrainingRepository trainingRepository;
    
    @Autowired
    private PasswordService passwordService;
    
    @Autowired
    private ExportService exportService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            String email = auth.getName();
            User currentUser = userService.findByEmail(email);
            if (currentUser != null) {
                model.addAttribute("currentUser", currentUser);
                
                // Estadísticas específicas del entrenador
                long totalTrainings = trainingService.count();
                long upcomingTrainings = trainingService.countByDateAfter(LocalDate.now());
                long totalTeams = teamService.count();
                long totalPlayers = userService.countByRole(roleRepository.findByName("DEPORTISTA"));
                
                model.addAttribute("totalTrainings", totalTrainings);
                model.addAttribute("upcomingTrainings", upcomingTrainings);
                model.addAttribute("totalTeams", totalTeams);
                model.addAttribute("totalPlayers", totalPlayers);
            }
        }
        return "entrenador/dashboard";
    }

    // === ENTRENAMIENTOS ===
    @GetMapping("/entrenamientos")
    public String entrenamientos(Model model,
                                @RequestParam(required = false) String title,
                                @RequestParam(required = false) String categoryName,
                                @RequestParam(required = false) String teamName,
                                @RequestParam(required = false) String startDate,
                                @RequestParam(required = false) String endDate) {
        
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : null;
        
        Specification<Training> spec = TrainingSpecification.byCriteria(title, categoryName, teamName, start, end);
        List<Training> trainings = trainingRepository.findAll(spec);
        
        model.addAttribute("trainings", trainings);
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("teams", teamRepository.findAll());
        
        // Mantener valores de filtros
        model.addAttribute("filterTitle", title);
        model.addAttribute("filterCategoryName", categoryName);
        model.addAttribute("filterTeamName", teamName);
        model.addAttribute("filterStartDate", startDate);
        model.addAttribute("filterEndDate", endDate);
        
        return "entrenador/entrenamientos/list";
    }

    @GetMapping("/entrenamientos/crear")
    public String crearEntrenamiento(Model model) {
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("teams", teamRepository.findAll());
        List<User> trainers = userRepository.findAll().stream()
            .filter(user -> user.getRole() != null && "ENTRENADOR".equals(user.getRole().getName()))
            .collect(java.util.stream.Collectors.toList());
        model.addAttribute("trainers", trainers);
        return "entrenador/entrenamientos/form";
    }

    @PostMapping("/entrenamientos/crear")
    public String guardarEntrenamiento(@RequestParam String title, @RequestParam String description,
                                      @RequestParam String date, @RequestParam String time,
                                      @RequestParam Integer duration, @RequestParam Long categoryId,
                                      @RequestParam Long teamId, @RequestParam(required = false) Long trainerId,
                                      @RequestParam String location) {
        try {
            Training training = new Training();
            training.setTitle(title);
            training.setDescription(description);
            training.setDate(java.time.LocalDate.parse(date));
            training.setTime(java.time.LocalTime.parse(time));
            training.setDuration(duration);
            training.setLocation(location);
            
            training.setCategory(categoryRepository.findById(categoryId).orElse(null));
            training.setTeam(teamRepository.findById(teamId).orElse(null));
            if (trainerId != null) {
                training.setTrainer(userRepository.findById(trainerId).orElse(null));
            }
            
            trainingRepository.saveAndFlush(training);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/entrenador/entrenamientos";
    }

    @GetMapping("/entrenamientos/{id}")
    public String verEntrenamiento(@PathVariable Long id, Model model) {
        Training training = trainingRepository.findById(id).orElse(null);
        if (training == null) {
            return "redirect:/entrenador/entrenamientos";
        }
        model.addAttribute("training", training);
        return "entrenador/entrenamientos/view";
    }

    @GetMapping("/entrenamientos/{id}/editar")
    public String editarEntrenamiento(@PathVariable Long id, Model model) {
        Training training = trainingRepository.findById(id).orElse(null);
        if (training == null) {
            return "redirect:/entrenador/entrenamientos";
        }
        model.addAttribute("training", training);
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("teams", teamRepository.findAll());
        List<User> trainers = userRepository.findAll().stream()
            .filter(user -> user.getRole() != null && "ENTRENADOR".equals(user.getRole().getName()))
            .collect(java.util.stream.Collectors.toList());
        model.addAttribute("trainers", trainers);
        return "entrenador/entrenamientos/edit";
    }

    @PostMapping("/entrenamientos/{id}/editar")
    public String actualizarEntrenamiento(@PathVariable Long id, @RequestParam String title, @RequestParam String description,
                                         @RequestParam String date, @RequestParam String time,
                                         @RequestParam Integer duration, @RequestParam Long categoryId,
                                         @RequestParam Long teamId, @RequestParam(required = false) Long trainerId,
                                         @RequestParam String location) {
        try {
            Training training = trainingRepository.findById(id).orElse(null);
            if (training != null) {
                training.setTitle(title);
                training.setDescription(description);
                training.setDate(java.time.LocalDate.parse(date));
                training.setTime(java.time.LocalTime.parse(time));
                training.setDuration(duration);
                training.setLocation(location);
                
                training.setCategory(categoryRepository.findById(categoryId).orElse(null));
                training.setTeam(teamRepository.findById(teamId).orElse(null));
                if (trainerId != null) {
                    training.setTrainer(userRepository.findById(trainerId).orElse(null));
                } else {
                    training.setTrainer(null);
                }
                
                trainingRepository.saveAndFlush(training);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/entrenador/entrenamientos";
    }

    @PostMapping("/entrenamientos/{id}/eliminar")
    public String eliminarEntrenamiento(@PathVariable Long id) {
        try {
            trainingRepository.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/entrenador/entrenamientos";
    }

    @GetMapping("/entrenamientos/export")
    public ResponseEntity<byte[]> exportEntrenamientos(@RequestParam(required = false) String title,
                                                      @RequestParam(required = false) String categoryName,
                                                      @RequestParam(required = false) String teamName,
                                                      @RequestParam(required = false) String startDate,
                                                      @RequestParam(required = false) String endDate) throws IOException {
        
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : null;
        
        Specification<Training> spec = TrainingSpecification.byCriteria(title, categoryName, teamName, start, end);
        List<Training> trainings = trainingRepository.findAll(spec);
        
        byte[] excelData = exportService.exportToExcel(trainings, "Entrenamientos", Training.class);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "entrenamientos_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".xlsx");
        
        return ResponseEntity.ok().headers(headers).body(excelData);
    }

    // === EQUIPOS ===
    @GetMapping("/equipos")
    public String equipos(Model model,
                         @RequestParam(required = false) String name,
                         @RequestParam(required = false) String categoryName,
                         @RequestParam(required = false) Integer status) {
        
        Specification<Team> spec = TeamSpecification.byCriteria(name, categoryName, status);
        List<Team> teams = teamRepository.findAll(spec);
        
        model.addAttribute("teams", teams);
        model.addAttribute("categories", categoryRepository.findAll());
        
        // Mantener valores de filtros
        model.addAttribute("filterName", name);
        model.addAttribute("filterCategoryName", categoryName);
        model.addAttribute("filterStatus", status);
        
        return "entrenador/equipos/list";
    }

    @GetMapping("/equipos/crear")
    public String crearEquipo(Model model) {
        model.addAttribute("categories", categoryRepository.findAll());
        List<User> trainers = userRepository.findAll().stream()
            .filter(user -> user.getRole() != null && "ENTRENADOR".equals(user.getRole().getName()))
            .collect(java.util.stream.Collectors.toList());
        model.addAttribute("trainers", trainers);
        return "entrenador/equipos/form";
    }

    @PostMapping("/equipos/crear")
    public String guardarEquipo(@RequestParam String name, @RequestParam String description,
                               @RequestParam Long categoryId, @RequestParam(required = false) Long trainerId,
                               @RequestParam Integer status) {
        try {
            Team team = new Team();
            team.setName(name);
            team.setDescription(description);
            team.setStatus(status);
            
            team.setCategory(categoryRepository.findById(categoryId).orElse(null));
            
            if (trainerId != null) {
                User trainer = userRepository.findById(trainerId).orElse(null);
                team.setTrainer(trainer);
            }
            
            teamRepository.saveAndFlush(team);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/entrenador/equipos";
    }

    @GetMapping("/equipos/{id}")
    public String verEquipo(@PathVariable Long id, Model model) {
        Team team = teamRepository.findById(id).orElse(null);
        if (team == null) {
            return "redirect:/entrenador/equipos";
        }
        model.addAttribute("team", team);
        return "entrenador/equipos/view";
    }

    @GetMapping("/equipos/{id}/editar")
    public String editarEquipo(@PathVariable Long id, Model model) {
        Team team = teamRepository.findById(id).orElse(null);
        if (team == null) {
            return "redirect:/entrenador/equipos";
        }
        model.addAttribute("team", team);
        model.addAttribute("categories", categoryRepository.findAll());
        List<User> trainers = userRepository.findAll().stream()
            .filter(user -> user.getRole() != null && "ENTRENADOR".equals(user.getRole().getName()))
            .collect(java.util.stream.Collectors.toList());
        model.addAttribute("trainers", trainers);
        return "entrenador/equipos/edit";
    }

    @PostMapping("/equipos/{id}/editar")
    public String actualizarEquipo(@PathVariable Long id, @RequestParam String name, @RequestParam String description,
                                  @RequestParam Long categoryId, @RequestParam(required = false) Long trainerId,
                                  @RequestParam Integer status) {
        try {
            Team team = teamRepository.findById(id).orElse(null);
            if (team != null) {
                team.setName(name);
                team.setDescription(description);
                team.setStatus(status);
                team.setCategory(categoryRepository.findById(categoryId).orElse(null));
                if (trainerId != null) {
                    team.setTrainer(userRepository.findById(trainerId).orElse(null));
                } else {
                    team.setTrainer(null);
                }
                teamRepository.saveAndFlush(team);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/entrenador/equipos";
    }

    @PostMapping("/equipos/{id}/eliminar")
    public String eliminarEquipo(@PathVariable Long id) {
        try {
            teamRepository.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/entrenador/equipos";
    }

    @GetMapping("/equipos/export")
    public ResponseEntity<byte[]> exportEquipos(@RequestParam(required = false) String name,
                                               @RequestParam(required = false) String categoryName,
                                               @RequestParam(required = false) Integer status) throws IOException {
        
        Specification<Team> spec = TeamSpecification.byCriteria(name, categoryName, status);
        List<Team> teams = teamRepository.findAll(spec);
        
        byte[] excelData = exportService.exportToExcel(teams, "Equipos", Team.class);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "equipos_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".xlsx");
        
        return ResponseEntity.ok().headers(headers).body(excelData);
    }

    // === JUGADORES ===
    @GetMapping("/jugadores")
    public String jugadores(Model model,
                          @RequestParam(required = false) String name,
                          @RequestParam(required = false) String email,
                          @RequestParam(required = false) String teamName,
                          @RequestParam(required = false) String playerStatus) {
        
        Specification<User> spec = UserSpecification.byCriteria(name, email, "DEPORTISTA", teamName, playerStatus);
        List<User> players = userRepository.findAll(spec);
        
        model.addAttribute("players", players);
        model.addAttribute("teams", teamRepository.findAll());
        
        // Mantener valores de filtros
        model.addAttribute("filterName", name);
        model.addAttribute("filterEmail", email);
        model.addAttribute("filterTeamName", teamName);
        model.addAttribute("filterPlayerStatus", playerStatus);
        
        return "entrenador/jugadores/list";
    }

    @GetMapping("/jugadores/crear")
    public String crearJugador(Model model) {
        model.addAttribute("teams", teamRepository.findAll());
        model.addAttribute("categories", categoryRepository.findAll());
        return "entrenador/jugadores/form";
    }

    @PostMapping("/jugadores/crear")
    public String guardarJugador(@RequestParam String name, @RequestParam String email, 
                                @RequestParam String document, @RequestParam String phone,
                                @RequestParam String position, @RequestParam String playerStatus,
                                @RequestParam(required = false) Long teamId,
                                @RequestParam(required = false) Long categoryId, @RequestParam String password) {
        try {
            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setUsername(email);
            user.setDocument(document);
            user.setPhone(phone);
            user.setPosition(position);
            user.setPlayerStatus(playerStatus);
            user.setEnabled(true);
            user.setPassword(passwordService.encodePassword(password));
            
            // Asignar rol de DEPORTISTA
            Role deportistaRole = roleRepository.findByName("DEPORTISTA");
            user.setRole(deportistaRole);
            
            if (teamId != null) {
                user.setTeam(teamRepository.findById(teamId).orElse(null));
            }
            if (categoryId != null) {
                user.setCategory(categoryRepository.findById(categoryId).orElse(null));
            }
            
            userRepository.saveAndFlush(user);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/entrenador/jugadores";
    }

    @GetMapping("/jugadores/{id}")
    public String verJugador(@PathVariable Long id, Model model) {
        User player = userRepository.findById(id).orElse(null);
        if (player == null) {
            return "redirect:/entrenador/jugadores";
        }
        model.addAttribute("player", player);
        return "entrenador/jugadores/view";
    }

    @GetMapping("/jugadores/{id}/editar")
    public String editarJugador(@PathVariable Long id, Model model) {
        User player = userRepository.findById(id).orElse(null);
        if (player == null) {
            return "redirect:/entrenador/jugadores";
        }
        model.addAttribute("player", player);
        model.addAttribute("teams", teamRepository.findAll());
        model.addAttribute("categories", categoryRepository.findAll());
        return "entrenador/jugadores/edit";
    }

    @PostMapping("/jugadores/{id}/editar")
    public String actualizarJugador(@PathVariable Long id, @RequestParam String name, @RequestParam String email,
                                   @RequestParam String document, @RequestParam String phone,
                                   @RequestParam String position, @RequestParam String playerStatus,
                                   @RequestParam(required = false) Long teamId,
                                   @RequestParam(required = false) Long categoryId,
                                   @RequestParam(required = false) String password) {
        try {
            User user = userRepository.findById(id).orElse(null);
            if (user != null) {
                user.setName(name);
                user.setEmail(email);
                user.setUsername(email);
                user.setDocument(document);
                user.setPhone(phone);
                user.setPosition(position);
                user.setPlayerStatus(playerStatus);
                
                if (password != null && !password.trim().isEmpty()) {
                    user.setPassword(passwordService.encodePassword(password));
                }
                
                if (teamId != null) {
                    user.setTeam(teamRepository.findById(teamId).orElse(null));
                } else {
                    user.setTeam(null);
                }
                if (categoryId != null) {
                    user.setCategory(categoryRepository.findById(categoryId).orElse(null));
                } else {
                    user.setCategory(null);
                }
                
                userRepository.saveAndFlush(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/entrenador/jugadores";
    }

    @PostMapping("/jugadores/{id}/eliminar")
    public String eliminarJugador(@PathVariable Long id) {
        try {
            userRepository.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/entrenador/jugadores";
    }

    @GetMapping("/jugadores/export")
    public ResponseEntity<byte[]> exportJugadores(@RequestParam(required = false) String name,
                                                @RequestParam(required = false) String email,
                                                @RequestParam(required = false) String teamName,
                                                @RequestParam(required = false) String playerStatus) throws IOException {
        
        Specification<User> spec = UserSpecification.byCriteria(name, email, "DEPORTISTA", teamName, playerStatus);
        List<User> players = userRepository.findAll(spec);
        
        byte[] excelData = exportService.exportToExcel(players, "Jugadores", User.class);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "jugadores_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".xlsx");
        
        return ResponseEntity.ok().headers(headers).body(excelData);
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