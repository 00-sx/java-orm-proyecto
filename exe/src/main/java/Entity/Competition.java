package com.example.gestiondeportiva.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "competitions")
public class Competition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CompetitionType type;

    @ManyToOne
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @Column(nullable = false)
    private String opponent;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private LocalTime time;

    @Column(nullable = false)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Result result = Result.pendiente;

    @Column(nullable = false)
    private int goalsFor = 0;

    @Column(nullable = false)
    private int goalsAgainst = 0;

    @Column(nullable = false)
    private boolean status = true;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public enum CompetitionType {
        torneo,
        liga,
        partido
    }

    public enum Result {
        ganado,
        perdido,
        empatado,
        pendiente
    }
}
