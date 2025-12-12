package com.sportbemy.exe.DTO;
import lombok.Data;

@Data
public class TournamentTeamDTO {
    private Long id;
    private Long tournamentId;
    private Long teamId;
    private Integer points;
}
