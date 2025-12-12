package com.sportbemy.exe.DTO;
import lombok.Data;

@Data
public class TrainingDTO {
    private Long id;
    private String title;
    private String description;
    private String date; // ISO yyyy-MM-dd
    private String time; // HH:mm:ss
    private Integer duration;
    private Long categoryId;
    private Long teamId;
    private Long trainerId;
    private String location;
}
