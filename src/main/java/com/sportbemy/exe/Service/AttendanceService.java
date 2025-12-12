// AttendanceService.java
package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.AttendanceDTO;
import java.util.List;

public interface AttendanceService {
    List<AttendanceDTO> listAll();
    AttendanceDTO getById(Long id);
    AttendanceDTO create(AttendanceDTO dto);
    AttendanceDTO update(Long id, AttendanceDTO dto);
    void delete(Long id);
}
