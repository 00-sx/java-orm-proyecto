package com.sportbemy.exe.DTO;
import lombok.Data;


@Data
public class AdministrativeRecordDTO {
    private Long id;
    private String name;
    private String type; // personal/proveedor/contrato/otro
    private String description;
    private String document;
    private String phone;
    private String email;
    private String address;
    private String status;
    private String startDate;
    private String endDate;
    private Double amount;
    private String notes;
    private Long userId;
}
