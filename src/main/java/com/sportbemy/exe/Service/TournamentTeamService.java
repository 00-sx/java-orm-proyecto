package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.TournamentTeamDTO;
import java.util.List;

public interface TournamentTeamService {
    List<TournamentTeamDTO> listAll();
    TournamentTeamDTO getById(Long id);
    TournamentTeamDTO create(TournamentTeamDTO dto);
    TournamentTeamDTO update(Long id, TournamentTeamDTO dto);
    void delete(Long id);
}
