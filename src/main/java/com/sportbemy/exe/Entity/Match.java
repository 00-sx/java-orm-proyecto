// Match.java
package com.sportbemy.exe.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "matches")
@Data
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

    private LocalDateTime matchDate;
    private String location;

    private Integer goalsHome;
    private Integer goalsAway;

    private String status; // programado/jugado/suspendido

    private String round;
}
