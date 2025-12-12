// TeamStatDTO.java
package com.sportbemy.exe.DTO;
import lombok.Data;

@Data
public class TeamStatDTO {
    private Long id;
    private Long teamId;
    private Integer matchesPlayed;
    private Integer matchesWon;
    private Integer matchesLost;
    private Integer matchesDrawn;
    private Integer goalsFor;
    private Integer goalsAgainst;
    private Integer trainingsCompleted;
}
