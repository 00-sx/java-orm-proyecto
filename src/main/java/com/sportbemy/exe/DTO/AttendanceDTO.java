package com.sportbemy.exe.DTO;
import lombok.Data;


@Data

public class AttendanceDTO {
    private Long id;
    private Long trainingId;
    private Long userId;
    private String status; // presente/ausente/justificado
    private String justification;
}
