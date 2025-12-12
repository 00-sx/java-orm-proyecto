// PaymentDTO.java
package com.sportbemy.exe.DTO;
import lombok.Data;

@Data
public class PaymentDTO {
    private Long id;
    private Long userId;
    private Double amount;
    private String paymentMethod;
    private String concept;
    private String dueDate;
    private String paymentDate;
    private String status;
    private String notes;
}
