package com.example.gestiondeportiva.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "financial_movements")
public class FinancialMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovementType type;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private String concept;

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private LocalDate movementDate;

    private String reference;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovementStatus status = MovementStatus.completado;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public enum MovementType {
        ingreso,
        egreso
    }

    public enum MovementStatus {
        pendiente,
        completado,
        cancelado
    }
}
