// Evaluation.java
package com.sportbemy.exe.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "evaluations")
@Data
public class Evaluation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "training_id", nullable = false)
    private Training training;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String type; // fisica/tecnica

    private Integer score;

    @Column(columnDefinition = "text")
    private String notes;
}
