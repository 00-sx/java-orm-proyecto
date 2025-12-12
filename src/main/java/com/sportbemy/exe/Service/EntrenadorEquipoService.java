// EntrenadorEquipoService.java
package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.EntrenadorEquipoDTO;
import java.util.List;

public interface EntrenadorEquipoService {
    List<EntrenadorEquipoDTO> listAll();
    EntrenadorEquipoDTO getById(Long id);
    EntrenadorEquipoDTO create(EntrenadorEquipoDTO dto);
    EntrenadorEquipoDTO update(Long id, EntrenadorEquipoDTO dto);
    void delete(Long id);
}
