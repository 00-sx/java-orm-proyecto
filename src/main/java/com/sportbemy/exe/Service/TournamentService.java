// TournamentService.java
package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.TournamentDTO;
import java.util.List;

public interface TournamentService {
    List<TournamentDTO> listAll();
    TournamentDTO getById(Long id);
    TournamentDTO create(TournamentDTO dto);
    TournamentDTO update(Long id, TournamentDTO dto);
    void delete(Long id);
}
