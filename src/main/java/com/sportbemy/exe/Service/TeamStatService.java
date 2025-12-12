// TeamStatService.java
package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.TeamStatDTO;
import java.util.List;

public interface TeamStatService {
    List<TeamStatDTO> listAll();
    TeamStatDTO getById(Long id);
    TeamStatDTO create(TeamStatDTO dto);
    TeamStatDTO update(Long id, TeamStatDTO dto);
    void delete(Long id);
}
