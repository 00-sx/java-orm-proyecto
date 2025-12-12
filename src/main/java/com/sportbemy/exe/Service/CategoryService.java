package com.sportbemy.exe.Service;

import com.sportbemy.exe.DTO.CategoryDTO;
import java.util.List;

public interface CategoryService {
    List<CategoryDTO> listAll();
    CategoryDTO getById(Long id);
    CategoryDTO create(CategoryDTO dto);
    CategoryDTO update(Long id, CategoryDTO dto);
    void delete(Long id);

    // Nuevo método para filtrar con Spec
    List<CategoryDTO> findByCriteria(String name, String description);
    
    // Métodos para dashboard
    long count();
    List<CategoryDTO> findAll();
}
