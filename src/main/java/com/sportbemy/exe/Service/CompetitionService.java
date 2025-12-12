// CompetitionService.java
package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.CompetitionDTO;
import java.util.List;

public interface CompetitionService {
    List<CompetitionDTO> listAll();
    CompetitionDTO getById(Long id);
    CompetitionDTO create(CompetitionDTO dto);
    CompetitionDTO update(Long id, CompetitionDTO dto);
    void delete(Long id);
}
