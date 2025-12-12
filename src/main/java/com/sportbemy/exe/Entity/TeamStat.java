// TeamStat.java
package com.sportbemy.exe.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "team_stats")
@Data
public class TeamStat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    private Integer matchesPlayed;
    private Integer matchesWon;
    private Integer matchesLost;
    private Integer matchesDrawn;
    private Integer goalsFor;
    private Integer goalsAgainst;
    private Integer trainingsCompleted;
}
