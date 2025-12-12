package com.example.gestiondeportiva.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tournament_teams")
public class TournamentTeam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "tournament_id", nullable = false)
    private Tournament tournament;

    @ManyToOne
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @Column(nullable = false)
    private int points = 0;

    @Column(nullable = false)
    private int matchesPlayed = 0;

    @Column(nullable = false)
    private int matchesWon = 0;

    @Column(nullable = false)
    private int matchesDrawn = 0;

    @Column(nullable = false)
    private int matchesLost = 0;

    @Column(nullable = false)
    private int goalsFor = 0;

    @Column(nullable = false)
    private int goalsAgainst = 0;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
