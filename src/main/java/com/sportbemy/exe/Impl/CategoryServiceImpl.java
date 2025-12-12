package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.CategoryDTO;
import com.sportbemy.exe.Entity.Category;
import com.sportbemy.exe.Repository.CategoryRepository;
import com.sportbemy.exe.Service.CategoryService;
import com.sportbemy.exe.spec.CategorySpecification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    private CategoryDTO toDTO(Category entity) {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        return dto;
    }

    private Category toEntity(CategoryDTO dto) {
        Category entity = new Category();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        return entity;
    }

    @Override
    public List<CategoryDTO> listAll() {
        return categoryRepository.findAll()
                .stream().map(this::toDTO).toList();
    }

    @Override
    public CategoryDTO getById(Long id) {
        return categoryRepository.findById(id).map(this::toDTO).orElse(null);
    }

    @Override
    public CategoryDTO create(CategoryDTO dto) {
        return toDTO(categoryRepository.save(toEntity(dto)));
    }

    @Override
    public CategoryDTO update(Long id, CategoryDTO dto) {
        Category existing = categoryRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        return toDTO(categoryRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }

    @Override
    public List<CategoryDTO> findByCriteria(String name, String description) {
        return categoryRepository.findAll(CategorySpecification.byCriteria(name, description))
                .stream().map(this::toDTO).toList();
    }

    @Override
    public long count() {
        return categoryRepository.count();
    }

    @Override
    public List<CategoryDTO> findAll() {
        return listAll();
    }
}
