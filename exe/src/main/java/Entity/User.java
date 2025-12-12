package com.example.gestiondeportiva.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Datos personales
    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "email_verified_at")
    private LocalDateTime emailVerifiedAt;

    @Column(nullable = false)
    private String password;

    @Column
    private String phone;

    @Column
    private String address;

    @Column
    private String gender;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(nullable = false)
    private boolean status = true;

    // Auditoría
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Relación con Role
    @ManyToOne
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    // Relaciones con otras entidades
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<AdministrativeRecord> administrativeRecords;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<FinancialMovement> financialMovements;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Payment> payments;

    // Asistencias donde el usuario es jugador
    @OneToMany(mappedBy = "jugador", cascade = CascadeType.ALL)
    private List<Attendance> asistenciasJugador;

    // Asistencias donde el usuario es entrenador
    @OneToMany(mappedBy = "entrenador", cascade = CascadeType.ALL)
    private List<Attendance> asistenciasEntrenador;

    // Evaluaciones realizadas por este usuario (entrenador)
    @OneToMany(mappedBy = "entrenador", cascade = CascadeType.ALL)
    private List<Evaluation> evaluacionesRealizadas;

    // Evaluaciones donde este usuario fue evaluado (jugador)
    @OneToMany(mappedBy = "jugador", cascade = CascadeType.ALL)
    private List<Evaluation> evaluacionesRecibidas;

    // Entrenamientos asignados como entrenador
    @OneToMany(mappedBy = "entrenador", cascade = CascadeType.ALL)
    private List<Training> entrenamientos;

    // Relación entrenador-equipo (tabla intermedia)
    @OneToMany(mappedBy = "entrenador", cascade = CascadeType.ALL)
    private List<EntrenadorEquipo> equiposAsignados;
}
