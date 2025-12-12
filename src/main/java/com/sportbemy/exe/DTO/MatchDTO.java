// MatchDTO.java
package com.sportbemy.exe.DTO;
import lombok.Data;

@Data
public class MatchDTO {
    private Long id;
    private Long tournamentId;
    private Long teamHomeId;
    private Long teamAwayId;
    private String matchDate; // yyyy-MM-ddTHH:mm:ss
    private String location;
    private Integer goalsHome;
    private Integer goalsAway;
    private String status;
}

