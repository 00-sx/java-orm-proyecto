package com.sportbemy.exe.Service;

import com.sportbemy.exe.DTO.TeamDTO;
import com.sportbemy.exe.Entity.Category;
import java.util.List;

public interface TeamService {
    List<TeamDTO> listAll();
    List<TeamDTO> findByCriteria(String name, Long categoryId, Long trainerId, Integer status);
    TeamDTO getById(Long id);
    TeamDTO create(TeamDTO dto);
    TeamDTO update(Long id, TeamDTO dto);
    void delete(Long id);
    
    // Métodos para dashboard
    long count();
    long countByCategory(Category category);
    List<TeamDTO> findAll();
}
