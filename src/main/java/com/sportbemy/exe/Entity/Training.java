// Training.java
package com.sportbemy.exe.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "trainings")
@Data
public class Training {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "text")
    private String description;

    private LocalDate date;
    private LocalTime time;
    private Integer duration;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @ManyToOne
    @JoinColumn(name = "trainer_id")
    private User trainer;

    private String location;

    @OneToMany(mappedBy = "training")
    private List<Attendance> attendances;

    @OneToMany(mappedBy = "training")
    private List<Evaluation> evaluations;
}
