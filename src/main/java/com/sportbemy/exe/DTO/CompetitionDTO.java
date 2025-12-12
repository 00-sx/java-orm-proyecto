package com.sportbemy.exe.DTO;
import java.util.Date;
import lombok.Data;

@Data
public class CompetitionDTO {
    private Long id;
    private String name;
    private String type; // torneo/liga/partido
    private Long teamId;
    private String opponent;
    private String date; // yyyy-MM-dd
    private String time; // HH:mm:ss
    private String location;
    private String result;
}
