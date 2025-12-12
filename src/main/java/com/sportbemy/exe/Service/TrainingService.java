// TrainingService.java
package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.TrainingDTO;
import java.time.LocalDate;
import java.util.List;

public interface TrainingService {
    List<TrainingDTO> listAll();
    TrainingDTO getById(Long id);
    TrainingDTO create(TrainingDTO dto);
    TrainingDTO update(Long id, TrainingDTO dto);
    void delete(Long id);
    
    // Métodos para dashboard
    long count();
    long countByDateAfter(LocalDate date);
    List<TrainingDTO> findAll();
}
