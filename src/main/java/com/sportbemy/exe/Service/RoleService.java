package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.RoleDTO;
import com.sportbemy.exe.Entity.Role;
import java.util.List;

public interface RoleService {
    List<RoleDTO> listAll();
    RoleDTO getById(Long id);
    RoleDTO create(RoleDTO dto);
    RoleDTO update(Long id, RoleDTO dto);
    void delete(Long id);
    
    // Métodos para dashboard
    List<Role> findAll();
    Role findById(Long id);
}
