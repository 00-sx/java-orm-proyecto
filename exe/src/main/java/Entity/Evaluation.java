package com.example.gestiondeportiva.models;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "evaluaciones")
public class Evaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Entrenador que realiza la evaluación
    @ManyToOne
    @JoinColumn(name = "entrenador_id", nullable = false)
    private User entrenador;

    // Jugador evaluado (opcional)
    @ManyToOne
    @JoinColumn(name = "jugador_id")
    private User jugador;

    // Equipo evaluado (opcional)
    @ManyToOne
    @JoinColumn(name = "equipo_id")
    private Team equipo;

    @Column(name = "fecha_evaluacion", nullable = false)
    private LocalDate fechaEvaluacion;

    @Column(columnDefinition = "LONGTEXT")
    private String criterios; // JSON con los criterios de evaluación

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "puntuacion_general", precision = 3, scale = 1)
    private BigDecimal puntuacionGeneral;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
