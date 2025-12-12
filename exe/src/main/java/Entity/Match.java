package com.example.gestiondeportiva.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "matches")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "tournament_id", nullable = false)
    private Tournament tournament;

    @ManyToOne
    @JoinColumn(name = "team_home_id", nullable = false)
    private Team teamHome;

    @ManyToOne
    @JoinColumn(name = "team_away_id", nullable = false)
    private Team teamAway;

    @Column(nullable = false)
    private LocalDateTime matchDate;

    @Column(nullable = false)
    private String location;

    private Integer goalsHome;
    private Integer goalsAway;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MatchStatus status = MatchStatus.programado;

    private String round;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public enum MatchStatus {
        programado,
        jugado,
        suspendido
    }
}
