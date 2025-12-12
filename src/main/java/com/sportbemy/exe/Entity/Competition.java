package com.sportbemy.exe.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "competitions")
@Data
public class Competition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String type; // torneo/liga/partido

    @ManyToOne
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    private String opponent;

    private java.time.LocalDate date;
    private java.time.LocalTime time;
    private String location;

    private String result; // ganado/perdido/empatado/pendiente

    private Integer goalsFor;
    private Integer goalsAgainst;

    private Integer status;

    // -----------------------------------------
    // 🔹 CAMPOS NUEVOS (requeridos por el controller)
    // -----------------------------------------
    @Column(columnDefinition = "text")
    private String description;

    private java.time.LocalDate startDate;
    private java.time.LocalDate endDate;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
