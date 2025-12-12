// TournamentTeam.java
package com.sportbemy.exe.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tournament_teams",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"tournament_id","team_id"})})
@Data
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

    private Integer points;
    private Integer matchesPlayed;
    private Integer matchesWon;
    private Integer matchesDrawn;
    private Integer matchesLost;
    private Integer goalsFor;
    private Integer goalsAgainst;
}
