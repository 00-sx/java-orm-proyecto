// FinancialMovement.java
package com.sportbemy.exe.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "financial_movements")
@Data
public class FinancialMovement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // ingreso/egreso
    private String category;
    private String concept;
    private Double amount;
    private LocalDate movementDate;
    private String reference;

    @Column(columnDefinition = "text")
    private String description;

    private String status; // pendiente/completado/cancelado

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
