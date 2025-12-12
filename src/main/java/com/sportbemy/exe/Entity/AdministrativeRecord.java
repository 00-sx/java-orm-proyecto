// AdministrativeRecord.java
package com.sportbemy.exe.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "administrative_records")
@Data
public class AdministrativeRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String type; // personal/proveedor/contrato/otro

    @Column(columnDefinition = "text")
    private String description;

    private String document;
    private String phone;
    private String email;

    @Column(columnDefinition = "text")
    private String address;

    private String status; // activo/inactivo

    private LocalDate startDate;
    private LocalDate endDate;

    private Double amount;

    @Column(columnDefinition = "text")
    private String notes;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
