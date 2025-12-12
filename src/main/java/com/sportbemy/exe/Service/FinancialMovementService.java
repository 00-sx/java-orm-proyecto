// FinancialMovementService.java
package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.FinancialMovementDTO;
import com.sportbemy.exe.Entity.FinancialMovement;
import org.springframework.data.jpa.domain.Specification;
import java.util.List;

public interface FinancialMovementService {
    List<FinancialMovementDTO> listAll();
    FinancialMovementDTO getById(Long id);
    FinancialMovementDTO create(FinancialMovementDTO dto);
    FinancialMovementDTO update(Long id, FinancialMovementDTO dto);
    void delete(Long id);
    
    // Métodos para dashboard
    Double sumByType(String type);
    List<FinancialMovementDTO> findAll();
    List<FinancialMovement> findAll(Specification<FinancialMovement> spec);
}
