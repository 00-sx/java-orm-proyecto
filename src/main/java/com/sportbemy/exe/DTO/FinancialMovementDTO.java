// FinancialMovementDTO.java
package com.sportbemy.exe.DTO;
import lombok.Data;

@Data
public class FinancialMovementDTO {
    private Long id;
    private String type; // ingreso/egreso
    private String category;
    private String concept;
    private Double amount;
    private String movementDate;
    private String reference;
    private String description;
    private String status;
    private Long userId;
}
