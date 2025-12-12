// Tournament.java
package com.sportbemy.exe.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "tournaments")
@Data
public class Tournament {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(columnDefinition = "text")
    private String description;

    private String type; // torneo/liga/copa

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    private java.time.LocalDate startDate;
    private java.time.LocalDate endDate;

    private String location;

    private String status; // activo/finalizado/suspendido

    private Integer maxTeams;

    private String format; // ← AGREGAR AQUÍ

    @OneToMany(mappedBy = "tournament")
    private List<TournamentTeam> tournamentTeams;

    @OneToMany(mappedBy = "tournament")
    private List<Match> matches;
}
