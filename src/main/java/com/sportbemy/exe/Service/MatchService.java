// MatchService.java
package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.MatchDTO;
import java.util.List;

public interface MatchService {
    List<MatchDTO> listAll();
    MatchDTO getById(Long id);
    MatchDTO create(MatchDTO dto);
    MatchDTO update(Long id, MatchDTO dto);
    void delete(Long id);
}
