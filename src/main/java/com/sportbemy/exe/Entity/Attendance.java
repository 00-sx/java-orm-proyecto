// Attendance.java
package com.sportbemy.exe.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "attendances",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"training_id","user_id"})})
@Data
public class Attendance {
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
    private String status; // presente/ausente/justificado

    @Column(columnDefinition = "text")
    private String justification;
}
