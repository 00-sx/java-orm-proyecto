package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.RoleDTO;
import com.sportbemy.exe.Entity.Role;
import com.sportbemy.exe.Repository.RoleRepository;
import com.sportbemy.exe.Service.RoleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Autowired
    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public List<RoleDTO> listAll() {
        return roleRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RoleDTO getById(Long id) {
        Optional<Role> opt = roleRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public RoleDTO create(RoleDTO dto) {
        Role entity = toEntity(dto);
        Role saved = roleRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public RoleDTO update(Long id, RoleDTO dto) {
        Optional<Role> opt = roleRepository.findById(id);
        if (opt.isEmpty()) return null;

        Role role = opt.get();
        role.setName(dto.getName());

        Role updated = roleRepository.save(role);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        roleRepository.deleteById(id);
    }

    @Override
    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    @Override
    public Role findById(Long id) {
        return roleRepository.findById(id).orElse(null);
    }

    // ---------------- Mapeos ----------------

    private RoleDTO toDTO(Role r) {
        if (r == null) return null;
        RoleDTO dto = new RoleDTO();
        dto.setId(r.getId());
        dto.setName(r.getName());
        return dto;
    }

    private Role toEntity(RoleDTO dto) {
        if (dto == null) return null;
        Role r = new Role();
        r.setId(dto.getId());
        r.setName(dto.getName());
        return r;
    }
}
