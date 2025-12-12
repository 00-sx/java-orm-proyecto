package com.example.gestiondeportiva.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "teams")
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "trainer_id")
    private User trainer;

    private String logo;

    @Column(nullable = false)
    private boolean status = true;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Relaciones
    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
    private List<User> players;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
    private List<Training> trainings;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
    private List<Competition> competitions;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
    private List<TeamStat> teamStats;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
    private List<TournamentTeam> tournamentTeams;
}
