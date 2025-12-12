
package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.EvaluationDTO;
import java.util.List;

public interface EvaluationService {
    List<EvaluationDTO> listAll();
    EvaluationDTO getById(Long id);
    EvaluationDTO create(EvaluationDTO dto);
    EvaluationDTO update(Long id, EvaluationDTO dto);
    void delete(Long id);
}
