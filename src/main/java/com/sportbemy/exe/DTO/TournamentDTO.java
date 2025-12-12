package com.sportbemy.exe.DTO;
import lombok.Data;

@Data
public class TournamentDTO {
    private Long id;
    private String name;
    private String description;
    private String type; // torneo/liga/copa
    private Long categoryId;
    private String startDate; // yyyy-MM-dd
    private String endDate; // yyyy-MM-dd
    private String location;
    private String status;
}
