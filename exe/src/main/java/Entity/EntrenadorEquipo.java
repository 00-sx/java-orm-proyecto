package com.example.gestiondeportiva.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "entrenador_equipo")
public class EntrenadorEquipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "entrenador_id", nullable = false)
    private User entrenador;

    @ManyToOne
    @JoinColumn(name = "equipo_id", nullable = false)
    private Team equipo;

    @Column(name = "fecha_asignacion", nullable = false)
    private LocalDateTime fechaAsignacion = LocalDateTime.now();

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
