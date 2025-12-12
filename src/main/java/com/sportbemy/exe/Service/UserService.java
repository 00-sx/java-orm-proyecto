package com.sportbemy.exe.Service;
import com.sportbemy.exe.spec.UserSpecification;
import com.sportbemy.exe.DTO.UserDTO;
import com.sportbemy.exe.Entity.Role;
import java.util.List;

public interface UserService {
    List<UserDTO> listAll();
    UserDTO getById(Long id);
    UserDTO create(UserDTO dto);
    UserDTO update(Long id, UserDTO dto);
    void delete(Long id);
    List<UserDTO> findUsersByCriteria(UserSpecification.UserSearchCriteria criteria);
    
    // Métodos para dashboard
    long count();
    long countByPlayerStatus(String status);
    long countByRole(Role role);
    List<UserDTO> findAll();
    
    // Método para autenticación
    com.sportbemy.exe.Entity.User findByEmail(String email);
}
