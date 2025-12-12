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
import java.util.HashMap;
import java.util.Map;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private TeamService teamService;
    
    @Autowired
    private CategoryService categoryService;
    
    @Autowired
    private TrainingService trainingService;
    
    @Autowired
    private AdministrativeRecordService administrativeRecordService;
    
    @Autowired
    private FinancialMovementService financialMovementService;
    
    @Autowired
    private RoleService roleService;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private TeamRepository teamRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private PasswordService passwordService;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private TrainingRepository trainingRepository;
    
    @Autowired
    private CompetitionRepository competitionRepository;
    
    @Autowired
    private TournamentRepository tournamentRepository;
    
    @Autowired
    private ExportService exportService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Obtener información del usuario autenticado
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            String email = auth.getName();
            User currentUser = userService.findByEmail(email);
            if (currentUser != null) {
                model.addAttribute("currentUser", currentUser);
            }
        }
        // Gestión de Usuarios
        long totalUsers = userService.count();
        long activeUsers = userService.countByPlayerStatus("activo");
        
        // Equipos y Categorías
        long totalTeams = teamService.count();
        long totalCategories = categoryService.count();
        
        // Entrenamientos
        long totalTrainings = trainingService.count();
        long upcomingTrainings = trainingService.countByDateAfter(LocalDate.now());
        
        // Gestión Administrativa
        long totalAdministrativeRecords = administrativeRecordService.count();
        long activeAdministrativeRecords = administrativeRecordService.countByStatus("activo");
        long associatedUsers = administrativeRecordService.countDistinctUsers();
        
        // Gestión Financiera
        Double totalIncome = financialMovementService.sumByType("ingreso");
        Double totalExpenses = financialMovementService.sumByType("egreso");
        Double balance = (totalIncome != null ? totalIncome : 0.0) - (totalExpenses != null ? totalExpenses : 0.0);
        
        // Distribución por Roles
        Map<String, Long> roleDistribution = new HashMap<>();
        roleService.findAll().forEach(role -> {
            long count = userService.countByRole(role);
            roleDistribution.put(role.getName(), count);
        });
        
        // Equipos por Categoría
        Map<String, Long> teamsByCategory = new HashMap<>();
        categoryService.findAll().forEach(categoryDTO -> {
            // Crear entidad Category desde DTO para la consulta
            Category category = new Category();
            category.setId(categoryDTO.getId());
            category.setName(categoryDTO.getName());
            long count = teamService.countByCategory(category);
            teamsByCategory.put(categoryDTO.getName(), count);
        });
        
        // Agregar datos al modelo
        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("activeUsers", activeUsers);
        model.addAttribute("totalTeams", totalTeams);
        model.addAttribute("totalCategories", totalCategories);
        model.addAttribute("totalTrainings", totalTrainings);
        model.addAttribute("upcomingTrainings", upcomingTrainings);
        model.addAttribute("totalAdministrativeRecords", totalAdministrativeRecords);
        model.addAttribute("activeAdministrativeRecords", activeAdministrativeRecords);
        model.addAttribute("associatedUsers", associatedUsers);
        model.addAttribute("totalIncome", totalIncome != null ? totalIncome : 0.0);
        model.addAttribute("totalExpenses", totalExpenses != null ? totalExpenses : 0.0);
        model.addAttribute("balance", balance);
        model.addAttribute("roleDistribution", roleDistribution);
        model.addAttribute("teamsByCategory", teamsByCategory);
        
        return "admin/dashboard";
    }

    @GetMapping("/usuarios")
    public String usuarios(Model model,
                          @RequestParam(required = false) String name,
                          @RequestParam(required = false) String email,
                          @RequestParam(required = false) String role,
                          @RequestParam(required = false) String teamName,
                          @RequestParam(required = false) String playerStatus) {
        
        Specification<User> spec = UserSpecification.byCriteria(name, email, role, teamName, playerStatus);
        List<User> users = userRepository.findAll(spec);
        
        model.addAttribute("users", users);
        model.addAttribute("roles", roleRepository.findAll());
        model.addAttribute("teams", teamRepository.findAll());
        
        // Mantener valores de filtros
        model.addAttribute("filterName", name);
        model.addAttribute("filterEmail", email);
        model.addAttribute("filterRole", role);
        model.addAttribute("filterTeamName", teamName);
        model.addAttribute("filterPlayerStatus", playerStatus);
        
        return "admin/usuarios/list";
    }
    
    @GetMapping("/usuarios/export")
    public ResponseEntity<byte[]> exportUsuarios(@RequestParam(required = false) String name,
                                                @RequestParam(required = false) String email,
                                                @RequestParam(required = false) String role,
                                                @RequestParam(required = false) String teamName,
                                                @RequestParam(required = false) String playerStatus) throws IOException {
        
        Specification<User> spec = UserSpecification.byCriteria(name, email, role, teamName, playerStatus);
        List<User> users = userRepository.findAll(spec);
        
        byte[] excelData = exportService.exportToExcel(users, "Usuarios", User.class);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "usuarios_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".xlsx");
        
        return ResponseEntity.ok().headers(headers).body(excelData);
    }

    @GetMapping("/usuarios/crear")
    public String crearUsuario(Model model) {
        model.addAttribute("roles", roleRepository.findAll());
        model.addAttribute("teams", teamRepository.findAll());
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/usuarios/form";
    }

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
        
        return "admin/equipos/list";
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

    @GetMapping("/equipos/crear")
    public String crearEquipo(Model model) {
        model.addAttribute("categories", categoryRepository.findAll());
        List<User> trainers = userRepository.findAll().stream()
            .filter(user -> user.getRole() != null && "ENTRENADOR".equals(user.getRole().getName()))
            .collect(java.util.stream.Collectors.toList());
        model.addAttribute("trainers", trainers);
        return "admin/equipos/form";
    }

    @GetMapping("/categorias")
    public String categorias(Model model,
                            @RequestParam(required = false) String name,
                            @RequestParam(required = false) String description) {
        
        Specification<Category> spec = CategorySpecification.byCriteria(name, description);
        List<Category> categories = categoryRepository.findAll(spec);
        
        model.addAttribute("categories", categories);
        
        // Mantener valores de filtros
        model.addAttribute("filterName", name);
        model.addAttribute("filterDescription", description);
        
        return "admin/categorias/list";
    }
    
    @GetMapping("/categorias/export")
    public ResponseEntity<byte[]> exportCategorias(@RequestParam(required = false) String name,
                                                  @RequestParam(required = false) String description) throws IOException {
        
        Specification<Category> spec = CategorySpecification.byCriteria(name, description);
        List<Category> categories = categoryRepository.findAll(spec);
        
        byte[] excelData = exportService.exportToExcel(categories, "Categorias", Category.class);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "categorias_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".xlsx");
        
        return ResponseEntity.ok().headers(headers).body(excelData);
    }

    @GetMapping("/categorias/crear")
    public String crearCategoria(Model model) {
        return "admin/categorias/form";
    }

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
        
        return "admin/entrenamientos/list";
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

    @GetMapping("/entrenamientos/crear")
    public String crearEntrenamiento(Model model) {
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("teams", teamRepository.findAll());
        List<User> trainers = userRepository.findAll().stream()
            .filter(user -> user.getRole() != null && "ENTRENADOR".equals(user.getRole().getName()))
            .collect(java.util.stream.Collectors.toList());
        model.addAttribute("trainers", trainers);
        return "admin/entrenamientos/form";
    }

    @GetMapping("/administrativa")
    public String administrativa(Model model,
                                @RequestParam(required = false) String description,
                                @RequestParam(required = false) String type,
                                @RequestParam(required = false) String status,
                                @RequestParam(required = false) String userName,
                                @RequestParam(required = false) String startDate,
                                @RequestParam(required = false) String endDate) {
        
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : null;
        
        Specification<AdministrativeRecord> spec = AdministrativeRecordSpecification.byCriteria(description, type, status, userName, start, end);
        List<AdministrativeRecord> records = administrativeRecordService.findAll(spec);
        
        model.addAttribute("records", records);
        model.addAttribute("users", userRepository.findAll());
        
        // Mantener valores de filtros
        model.addAttribute("filterDescription", description);
        model.addAttribute("filterType", type);
        model.addAttribute("filterStatus", status);
        model.addAttribute("filterUserName", userName);
        model.addAttribute("filterStartDate", startDate);
        model.addAttribute("filterEndDate", endDate);
        
        return "admin/administrativa/list";
    }
    
    @GetMapping("/administrativa/export")
    public ResponseEntity<byte[]> exportAdministrativa(@RequestParam(required = false) String description,
                                                      @RequestParam(required = false) String type,
                                                      @RequestParam(required = false) String status,
                                                      @RequestParam(required = false) String userName,
                                                      @RequestParam(required = false) String startDate,
                                                      @RequestParam(required = false) String endDate) throws IOException {
        
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : null;
        
        Specification<AdministrativeRecord> spec = AdministrativeRecordSpecification.byCriteria(description, type, status, userName, start, end);
        List<AdministrativeRecord> records = administrativeRecordService.findAll(spec);
        
        byte[] excelData = exportService.exportToExcel(records, "Registros Administrativos", AdministrativeRecord.class);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "administrativa_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".xlsx");
        
        return ResponseEntity.ok().headers(headers).body(excelData);
    }

    @GetMapping("/administrativa/crear")
    public String crearAdministrativa() {
        return "admin/administrativa/form";
    }

    @GetMapping("/finanzas")
    public String finanzas(Model model,
                          @RequestParam(required = false) String description,
                          @RequestParam(required = false) String type,
                          @RequestParam(required = false) Double minAmount,
                          @RequestParam(required = false) Double maxAmount,
                          @RequestParam(required = false) String startDate,
                          @RequestParam(required = false) String endDate) {
        
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : null;
        
        Specification<FinancialMovement> spec = FinancialMovementSpecification.byCriteria(description, type, minAmount, maxAmount, start, end);
        List<FinancialMovement> movements = financialMovementService.findAll(spec);
        
        model.addAttribute("movements", movements);
        
        // Mantener valores de filtros
        model.addAttribute("filterDescription", description);
        model.addAttribute("filterType", type);
        model.addAttribute("filterMinAmount", minAmount);
        model.addAttribute("filterMaxAmount", maxAmount);
        model.addAttribute("filterStartDate", startDate);
        model.addAttribute("filterEndDate", endDate);
        
        return "admin/finanzas/list";
    }
    
    @GetMapping("/finanzas/export")
    public ResponseEntity<byte[]> exportFinanzas(@RequestParam(required = false) String description,
                                                @RequestParam(required = false) String type,
                                                @RequestParam(required = false) Double minAmount,
                                                @RequestParam(required = false) Double maxAmount,
                                                @RequestParam(required = false) String startDate,
                                                @RequestParam(required = false) String endDate) throws IOException {
        
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : null;
        
        Specification<FinancialMovement> spec = FinancialMovementSpecification.byCriteria(description, type, minAmount, maxAmount, start, end);
        List<FinancialMovement> movements = financialMovementService.findAll(spec);
        
        byte[] excelData = exportService.exportToExcel(movements, "Movimientos Financieros", FinancialMovement.class);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "finanzas_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".xlsx");
        
        return ResponseEntity.ok().headers(headers).body(excelData);
    }

    @GetMapping("/finanzas/crear")
    public String crearFinanza() {
        return "admin/finanzas/form";
    }

    @GetMapping("/competiciones")
    public String competiciones(Model model,
                               @RequestParam(required = false) String name,
                               @RequestParam(required = false) String categoryName,
                               @RequestParam(required = false) String location,
                               @RequestParam(required = false) String startDate,
                               @RequestParam(required = false) String endDate) {
        
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : null;
        
        Specification<Competition> spec = CompetitionSpecification.byCriteria(name, categoryName, location, start, end);
        List<Competition> competitions = competitionRepository.findAll(spec);
        
        model.addAttribute("competitions", competitions);
        model.addAttribute("categories", categoryRepository.findAll());
        
        // Mantener valores de filtros
        model.addAttribute("filterName", name);
        model.addAttribute("filterCategoryName", categoryName);
        model.addAttribute("filterLocation", location);
        model.addAttribute("filterStartDate", startDate);
        model.addAttribute("filterEndDate", endDate);
        
        return "admin/competiciones/list";
    }
    
    @GetMapping("/competiciones/export")
    public ResponseEntity<byte[]> exportCompeticiones(@RequestParam(required = false) String name,
                                                     @RequestParam(required = false) String categoryName,
                                                     @RequestParam(required = false) String location,
                                                     @RequestParam(required = false) String startDate,
                                                     @RequestParam(required = false) String endDate) throws IOException {
        
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : null;
        
        Specification<Competition> spec = CompetitionSpecification.byCriteria(name, categoryName, location, start, end);
        List<Competition> competitions = competitionRepository.findAll(spec);
        
        byte[] excelData = exportService.exportToExcel(competitions, "Competiciones", Competition.class);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "competiciones_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".xlsx");
        
        return ResponseEntity.ok().headers(headers).body(excelData);
    }

    @GetMapping("/competiciones/crear")
    public String crearCompeticion(Model model) {
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/competiciones/form";
    }

    @GetMapping("/torneos")
    public String torneos(Model model,
                         @RequestParam(required = false) String name,
                         @RequestParam(required = false) String categoryName,
                         @RequestParam(required = false) String format,
                         @RequestParam(required = false) String location,
                         @RequestParam(required = false) String startDate,
                         @RequestParam(required = false) String endDate) {
        
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : null;
        
        Specification<Tournament> spec = TournamentSpecification.byCriteria(name, categoryName, format, location, start, end);
        List<Tournament> tournaments = tournamentRepository.findAll(spec);
        
        model.addAttribute("tournaments", tournaments);
        model.addAttribute("categories", categoryRepository.findAll());
        
        // Mantener valores de filtros
        model.addAttribute("filterName", name);
        model.addAttribute("filterCategoryName", categoryName);
        model.addAttribute("filterFormat", format);
        model.addAttribute("filterLocation", location);
        model.addAttribute("filterStartDate", startDate);
        model.addAttribute("filterEndDate", endDate);
        
        return "admin/torneos/list";
    }
    
    @GetMapping("/torneos/export")
    public ResponseEntity<byte[]> exportTorneos(@RequestParam(required = false) String name,
                                               @RequestParam(required = false) String categoryName,
                                               @RequestParam(required = false) String format,
                                               @RequestParam(required = false) String location,
                                               @RequestParam(required = false) String startDate,
                                               @RequestParam(required = false) String endDate) throws IOException {
        
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : null;
        
        Specification<Tournament> spec = TournamentSpecification.byCriteria(name, categoryName, format, location, start, end);
        List<Tournament> tournaments = tournamentRepository.findAll(spec);
        
        byte[] excelData = exportService.exportToExcel(tournaments, "Torneos", Tournament.class);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", "torneos_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".xlsx");
        
        return ResponseEntity.ok().headers(headers).body(excelData);
    }

    @GetMapping("/torneos/crear")
    public String crearTorneo(Model model) {
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/torneos/form";
    }

    // POST methods para crear datos
    @PostMapping("/usuarios/crear")
    public String guardarUsuario(@RequestParam String name, @RequestParam String email, 
                                @RequestParam String document, @RequestParam String phone,
                                @RequestParam String position, @RequestParam String playerStatus,
                                @RequestParam Long roleId, @RequestParam(required = false) Long teamId,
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
            
            if (roleId != null) {
                user.setRole(roleRepository.findById(roleId).orElse(null));
            }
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
        return "redirect:/admin/usuarios";
    }

    @GetMapping("/usuarios/{id}")
    public String verUsuario(@PathVariable Long id, Model model) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return "redirect:/admin/usuarios";
        }
        model.addAttribute("user", user);
        return "admin/usuarios/view";
    }

    @GetMapping("/usuarios/{id}/editar")
    public String editarUsuario(@PathVariable Long id, Model model) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return "redirect:/admin/usuarios";
        }
        model.addAttribute("user", user);
        model.addAttribute("roles", roleRepository.findAll());
        model.addAttribute("teams", teamRepository.findAll());
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/usuarios/edit";
    }

    @PostMapping("/usuarios/{id}/editar")
    public String actualizarUsuario(@PathVariable Long id, @RequestParam String name, @RequestParam String email,
                                   @RequestParam String document, @RequestParam String phone,
                                   @RequestParam String position, @RequestParam String playerStatus,
                                   @RequestParam Long roleId, @RequestParam(required = false) Long teamId,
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
                
                if (roleId != null) {
                    user.setRole(roleRepository.findById(roleId).orElse(null));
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
        return "redirect:/admin/usuarios";
    }

    @PostMapping("/usuarios/{id}/eliminar")
    public String eliminarUsuario(@PathVariable Long id) {
        try {
            userRepository.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/usuarios";
    }

    // Métodos para entrenamientos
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
        return "redirect:/admin/entrenamientos";
    }

    @GetMapping("/entrenamientos/{id}")
    public String verEntrenamiento(@PathVariable Long id, Model model) {
        Training training = trainingRepository.findById(id).orElse(null);
        if (training == null) {
            return "redirect:/admin/entrenamientos";
        }
        model.addAttribute("training", training);
        return "admin/entrenamientos/view";
    }

    @GetMapping("/entrenamientos/{id}/editar")
    public String editarEntrenamiento(@PathVariable Long id, Model model) {
        Training training = trainingRepository.findById(id).orElse(null);
        if (training == null) {
            return "redirect:/admin/entrenamientos";
        }
        model.addAttribute("training", training);
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("teams", teamRepository.findAll());
        List<User> trainers = userRepository.findAll().stream()
            .filter(user -> user.getRole() != null && "ENTRENADOR".equals(user.getRole().getName()))
            .collect(java.util.stream.Collectors.toList());
        model.addAttribute("trainers", trainers);
        return "admin/entrenamientos/edit";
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
        return "redirect:/admin/entrenamientos";
    }

    @PostMapping("/entrenamientos/{id}/eliminar")
    public String eliminarEntrenamiento(@PathVariable Long id) {
        try {
            trainingRepository.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/entrenamientos";
    }

    // Métodos para categorías
    @GetMapping("/categorias/{id}")
    public String verCategoria(@PathVariable Long id, Model model) {
        Category category = categoryRepository.findById(id).orElse(null);
        if (category == null) {
            return "redirect:/admin/categorias";
        }
        model.addAttribute("category", category);
        return "admin/categorias/view";
    }

    @GetMapping("/categorias/{id}/editar")
    public String editarCategoria(@PathVariable Long id, Model model) {
        Category category = categoryRepository.findById(id).orElse(null);
        if (category == null) {
            return "redirect:/admin/categorias";
        }
        model.addAttribute("category", category);
        return "admin/categorias/edit";
    }

    @PostMapping("/categorias/{id}/editar")
    public String actualizarCategoria(@PathVariable Long id, @RequestParam String name, @RequestParam String description) {
        try {
            Category category = categoryRepository.findById(id).orElse(null);
            if (category != null) {
                category.setName(name);
                category.setDescription(description);
                categoryRepository.saveAndFlush(category);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/categorias";
    }

    @PostMapping("/categorias/{id}/eliminar")
    public String eliminarCategoria(@PathVariable Long id) {
        try {
            categoryRepository.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/categorias";
    }

    // Métodos para equipos
    @GetMapping("/equipos/{id}")
    public String verEquipo(@PathVariable Long id, Model model) {
        Team team = teamRepository.findById(id).orElse(null);
        if (team == null) {
            return "redirect:/admin/equipos";
        }
        model.addAttribute("team", team);
        return "admin/equipos/view";
    }

    @GetMapping("/equipos/{id}/editar")
    public String editarEquipo(@PathVariable Long id, Model model) {
        Team team = teamRepository.findById(id).orElse(null);
        if (team == null) {
            return "redirect:/admin/equipos";
        }
        model.addAttribute("team", team);
        model.addAttribute("categories", categoryRepository.findAll());
        List<User> trainers = userRepository.findAll().stream()
            .filter(user -> user.getRole() != null && "ENTRENADOR".equals(user.getRole().getName()))
            .collect(java.util.stream.Collectors.toList());
        model.addAttribute("trainers", trainers);
        return "admin/equipos/edit";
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
        return "redirect:/admin/equipos";
    }

    @PostMapping("/equipos/{id}/eliminar")
    public String eliminarEquipo(@PathVariable Long id) {
        try {
            teamRepository.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/equipos";
    }

    // Métodos para competiciones
    @PostMapping("/competiciones/crear")
    public String guardarCompeticion(@RequestParam String name, @RequestParam String description,
                                    @RequestParam String startDate, @RequestParam String endDate,
                                    @RequestParam Long categoryId, @RequestParam String location) {
        try {
            Competition competition = new Competition();
            competition.setName(name);
            competition.setDescription(description);
            competition.setStartDate(java.time.LocalDate.parse(startDate));
            competition.setEndDate(java.time.LocalDate.parse(endDate));
            competition.setLocation(location);
            competition.setCategory(categoryRepository.findById(categoryId).orElse(null));
            competitionRepository.saveAndFlush(competition);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/competiciones";
    }

    @GetMapping("/competiciones/{id}")
    public String verCompeticion(@PathVariable Long id, Model model) {
        Competition competition = competitionRepository.findById(id).orElse(null);
        if (competition == null) {
            return "redirect:/admin/competiciones";
        }
        model.addAttribute("competition", competition);
        return "admin/competiciones/view";
    }

    @GetMapping("/competiciones/{id}/editar")
    public String editarCompeticion(@PathVariable Long id, Model model) {
        Competition competition = competitionRepository.findById(id).orElse(null);
        if (competition == null) {
            return "redirect:/admin/competiciones";
        }
        model.addAttribute("competition", competition);
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/competiciones/edit";
    }

    @PostMapping("/competiciones/{id}/editar")
    public String actualizarCompeticion(@PathVariable Long id, @RequestParam String name, @RequestParam String description,
                                       @RequestParam String startDate, @RequestParam String endDate,
                                       @RequestParam Long categoryId, @RequestParam String location) {
        try {
            Competition competition = competitionRepository.findById(id).orElse(null);
            if (competition != null) {
                competition.setName(name);
                competition.setDescription(description);
                competition.setStartDate(java.time.LocalDate.parse(startDate));
                competition.setEndDate(java.time.LocalDate.parse(endDate));
                competition.setLocation(location);
                competition.setCategory(categoryRepository.findById(categoryId).orElse(null));
                competitionRepository.saveAndFlush(competition);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/competiciones";
    }

    @PostMapping("/competiciones/{id}/eliminar")
    public String eliminarCompeticion(@PathVariable Long id) {
        try {
            competitionRepository.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/competiciones";
    }

    // Métodos para torneos
    @PostMapping("/torneos/crear")
    public String guardarTorneo(@RequestParam String name, @RequestParam String description,
                               @RequestParam String startDate, @RequestParam String endDate,
                               @RequestParam Long categoryId, @RequestParam String location,
                               @RequestParam String format, @RequestParam Integer maxTeams) {
        try {
            Tournament tournament = new Tournament();
            tournament.setName(name);
            tournament.setDescription(description);
            tournament.setStartDate(java.time.LocalDate.parse(startDate));
            tournament.setEndDate(java.time.LocalDate.parse(endDate));
            tournament.setLocation(location);
            tournament.setFormat(format);
            tournament.setMaxTeams(maxTeams);
            tournament.setCategory(categoryRepository.findById(categoryId).orElse(null));
            tournamentRepository.saveAndFlush(tournament);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/torneos";
    }

    @GetMapping("/torneos/{id}")
    public String verTorneo(@PathVariable Long id, Model model) {
        Tournament tournament = tournamentRepository.findById(id).orElse(null);
        if (tournament == null) {
            return "redirect:/admin/torneos";
        }
        model.addAttribute("tournament", tournament);
        return "admin/torneos/view";
    }

    @GetMapping("/torneos/{id}/editar")
    public String editarTorneo(@PathVariable Long id, Model model) {
        Tournament tournament = tournamentRepository.findById(id).orElse(null);
        if (tournament == null) {
            return "redirect:/admin/torneos";
        }
        model.addAttribute("tournament", tournament);
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/torneos/edit";
    }

    @PostMapping("/torneos/{id}/editar")
    public String actualizarTorneo(@PathVariable Long id, @RequestParam String name, @RequestParam String description,
                                  @RequestParam String startDate, @RequestParam String endDate,
                                  @RequestParam Long categoryId, @RequestParam String location,
                                  @RequestParam String format, @RequestParam Integer maxTeams) {
        try {
            Tournament tournament = tournamentRepository.findById(id).orElse(null);
            if (tournament != null) {
                tournament.setName(name);
                tournament.setDescription(description);
                tournament.setStartDate(java.time.LocalDate.parse(startDate));
                tournament.setEndDate(java.time.LocalDate.parse(endDate));
                tournament.setLocation(location);
                tournament.setFormat(format);
                tournament.setMaxTeams(maxTeams);
                tournament.setCategory(categoryRepository.findById(categoryId).orElse(null));
                tournamentRepository.saveAndFlush(tournament);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/torneos";
    }

    @PostMapping("/torneos/{id}/eliminar")
    public String eliminarTorneo(@PathVariable Long id) {
        try {
            tournamentRepository.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/torneos";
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
        return "redirect:/admin/equipos";
    }

    @PostMapping("/categorias/crear")
    public String guardarCategoria(@RequestParam String name, @RequestParam String description) {
        try {
            Category category = new Category();
            category.setName(name);
            category.setDescription(description);
            categoryRepository.saveAndFlush(category);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/categorias";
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