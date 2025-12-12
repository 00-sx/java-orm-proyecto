package com.sportbemy.exe;

import com.sportbemy.exe.Entity.Role;
import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Repository.RoleRepository;
import com.sportbemy.exe.Repository.UserRepository;
import com.sportbemy.exe.Service.PasswordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SportbemyApplication implements CommandLineRunner {

	@Autowired
	private RoleRepository roleRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordService passwordService;

	public static void main(String[] args) {
		SpringApplication.run(SportbemyApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		try {
			System.out.println("=== INICIANDO CONFIGURACIÓN DE BASE DE DATOS ===");
			
			// Crear roles si no existen
			Role adminRole = roleRepository.findByName("ADMIN");
			if (adminRole == null) {
				adminRole = new Role();
				adminRole.setName("ADMIN");
				adminRole = roleRepository.saveAndFlush(adminRole);
				System.out.println("Rol ADMIN creado con ID: " + adminRole.getId());
			}
			
			Role entrenadorRole = roleRepository.findByName("ENTRENADOR");
			if (entrenadorRole == null) {
				entrenadorRole = new Role();
				entrenadorRole.setName("ENTRENADOR");
				entrenadorRole = roleRepository.saveAndFlush(entrenadorRole);
				System.out.println("Rol ENTRENADOR creado con ID: " + entrenadorRole.getId());
			}
			
			Role deportistaRole = roleRepository.findByName("DEPORTISTA");
			if (deportistaRole == null) {
				deportistaRole = new Role();
				deportistaRole.setName("DEPORTISTA");
				deportistaRole = roleRepository.saveAndFlush(deportistaRole);
				System.out.println("Rol DEPORTISTA creado con ID: " + deportistaRole.getId());
			}
			
			// Crear usuario admin si no existe
			User adminUser = userRepository.findByEmail("admin@sportbemy.com");
			if (adminUser == null) {
				adminUser = new User();
				adminUser.setName("Administrador");
				adminUser.setEmail("admin@sportbemy.com");
				adminUser.setUsername("admin@sportbemy.com");
				String encodedPassword = passwordService.encodePassword("admin123");
				adminUser.setPassword(encodedPassword);
				adminUser.setDocument("12345678");
				adminUser.setPhone("555-0123");
				adminUser.setPosition("Administrador");
				adminUser.setPlayerStatus("activo");
				adminUser.setEnabled(true);
				adminUser.setRole(adminRole);
				adminUser = userRepository.saveAndFlush(adminUser);
				System.out.println("=== USUARIO ADMIN CREADO ===");
				System.out.println("ID: " + adminUser.getId());
				System.out.println("Email: admin@sportbemy.com");
				System.out.println("Password: admin123");
				System.out.println("Rol: " + adminRole.getName());
			} else {
				System.out.println("=== USUARIO ADMIN EXISTENTE ===");
				System.out.println("ID: " + adminUser.getId());
				System.out.println("Email: " + adminUser.getEmail());
				System.out.println("Rol: " + (adminUser.getRole() != null ? adminUser.getRole().getName() : "SIN ROL"));
				
				// Actualizar datos si es necesario
				String newPassword = passwordService.encodePassword("admin123");
				adminUser.setPassword(newPassword);
				adminUser.setUsername("admin@sportbemy.com");
				adminUser.setEnabled(true);
				adminUser.setRole(adminRole);
				userRepository.saveAndFlush(adminUser);
				System.out.println("Usuario admin actualizado correctamente");
			}
			
			// Crear usuario entrenador si no existe
			User entrenadorUser = userRepository.findByEmail("entrenador@sportbemy.com");
			if (entrenadorUser == null) {
				entrenadorUser = new User();
				entrenadorUser.setName("Entrenador Principal");
				entrenadorUser.setEmail("entrenador@sportbemy.com");
				entrenadorUser.setUsername("entrenador@sportbemy.com");
				String encodedPassword = passwordService.encodePassword("entrenador123");
				entrenadorUser.setPassword(encodedPassword);
				entrenadorUser.setDocument("87654321");
				entrenadorUser.setPhone("555-0456");
				entrenadorUser.setPosition("Entrenador Principal");
				entrenadorUser.setPlayerStatus("activo");
				entrenadorUser.setEnabled(true);
				entrenadorUser.setRole(entrenadorRole);
				entrenadorUser = userRepository.saveAndFlush(entrenadorUser);
				System.out.println("=== USUARIO ENTRENADOR CREADO ===");
				System.out.println("ID: " + entrenadorUser.getId());
				System.out.println("Email: entrenador@sportbemy.com");
				System.out.println("Password: entrenador123");
				System.out.println("Rol: " + entrenadorRole.getName());
			} else {
				System.out.println("=== USUARIO ENTRENADOR EXISTENTE ===");
				System.out.println("ID: " + entrenadorUser.getId());
				System.out.println("Email: " + entrenadorUser.getEmail());
				System.out.println("Rol: " + (entrenadorUser.getRole() != null ? entrenadorUser.getRole().getName() : "SIN ROL"));
				
				// Actualizar datos si es necesario
				String newPassword = passwordService.encodePassword("entrenador123");
				entrenadorUser.setPassword(newPassword);
				entrenadorUser.setUsername("entrenador@sportbemy.com");
				entrenadorUser.setEnabled(true);
				entrenadorUser.setRole(entrenadorRole);
				userRepository.saveAndFlush(entrenadorUser);
				System.out.println("Usuario entrenador actualizado correctamente");
			}
			
			// Crear usuario deportista si no existe
			User deportistaUser = userRepository.findByEmail("deportista@sportbemy.com");
			if (deportistaUser == null) {
				deportistaUser = new User();
				deportistaUser.setName("Juan Deportista");
				deportistaUser.setEmail("deportista@sportbemy.com");
				deportistaUser.setUsername("deportista@sportbemy.com");
				String encodedPassword = passwordService.encodePassword("deportista123");
				deportistaUser.setPassword(encodedPassword);
				deportistaUser.setDocument("11223344");
				deportistaUser.setPhone("555-0789");
				deportistaUser.setPosition("Delantero");
				deportistaUser.setPlayerStatus("activo");
				deportistaUser.setEnabled(true);
				deportistaUser.setRole(deportistaRole);
				deportistaUser = userRepository.saveAndFlush(deportistaUser);
				System.out.println("=== USUARIO DEPORTISTA CREADO ===");
				System.out.println("ID: " + deportistaUser.getId());
				System.out.println("Email: deportista@sportbemy.com");
				System.out.println("Password: deportista123");
				System.out.println("Rol: " + deportistaRole.getName());
			} else {
				System.out.println("=== USUARIO DEPORTISTA EXISTENTE ===");
				System.out.println("ID: " + deportistaUser.getId());
				System.out.println("Email: " + deportistaUser.getEmail());
				System.out.println("Rol: " + (deportistaUser.getRole() != null ? deportistaUser.getRole().getName() : "SIN ROL"));
				
				// Actualizar datos si es necesario
				String newPassword = passwordService.encodePassword("deportista123");
				deportistaUser.setPassword(newPassword);
				deportistaUser.setUsername("deportista@sportbemy.com");
				deportistaUser.setEnabled(true);
				deportistaUser.setRole(deportistaRole);
				userRepository.saveAndFlush(deportistaUser);
				System.out.println("Usuario deportista actualizado correctamente");
			}
			
			System.out.println("=== CONFIGURACIÓN COMPLETADA ===");
			System.out.println("Total de roles: " + roleRepository.count());
			System.out.println("Total de usuarios: " + userRepository.count());
			
		} catch (Exception e) {
			System.err.println("ERROR EN LA CONFIGURACIÓN: " + e.getMessage());
			e.printStackTrace();
		}
	}
}
