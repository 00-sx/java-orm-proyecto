package com.sportbemy.exe.DTO;
import lombok.Data;


@Data
public class EvaluationDTO {
    private Long id;
    private Long trainingId;
    private Long userId;
    private String type; // fisica/tecnica
    private Integer score;
    private String notes;
}
