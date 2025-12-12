// AdministrativeRecordService.java
package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.AdministrativeRecordDTO;
import com.sportbemy.exe.Entity.AdministrativeRecord;
import org.springframework.data.jpa.domain.Specification;
import java.util.List;

public interface AdministrativeRecordService {
    List<AdministrativeRecordDTO> listAll();
    AdministrativeRecordDTO getById(Long id);
    AdministrativeRecordDTO create(AdministrativeRecordDTO dto);
    AdministrativeRecordDTO update(Long id, AdministrativeRecordDTO dto);
    void delete(Long id);
    
    // Métodos para dashboard
    long count();
    long countByStatus(String status);
    long countDistinctUsers();
    List<AdministrativeRecordDTO> findAll();
    List<AdministrativeRecord> findAll(Specification<AdministrativeRecord> spec);
}
