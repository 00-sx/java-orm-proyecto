// EntrenadorEquipo.java
package com.sportbemy.exe.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "entrenador_equipo",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"entrenador_id","equipo_id"})})
@Data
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
    private LocalDateTime fechaAsignacion;
}
