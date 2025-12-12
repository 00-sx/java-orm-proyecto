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
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private boolean status = true;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Relaciones
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<User> users;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Team> teams;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Training> trainings;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Tournament> tournaments;
}
