package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.FinancialMovementDTO;
import com.sportbemy.exe.Entity.FinancialMovement;
import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Repository.FinancialMovementRepository;
import com.sportbemy.exe.Repository.UserRepository;
import com.sportbemy.exe.Service.FinancialMovementService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

@Service
public class FinancialMovementServiceImpl implements FinancialMovementService {

    private final FinancialMovementRepository financialMovementRepository;
    private final UserRepository userRepository;

    @Autowired
    public FinancialMovementServiceImpl(FinancialMovementRepository financialMovementRepository,
                                        UserRepository userRepository) {
        this.financialMovementRepository = financialMovementRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<FinancialMovementDTO> listAll() {
        return financialMovementRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public FinancialMovementDTO getById(Long id) {
        Optional<FinancialMovement> opt = financialMovementRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public FinancialMovementDTO create(FinancialMovementDTO dto) {
        FinancialMovement entity = toEntity(dto);
        FinancialMovement saved = financialMovementRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public FinancialMovementDTO update(Long id, FinancialMovementDTO dto) {
        Optional<FinancialMovement> opt = financialMovementRepository.findById(id);
        if (opt.isEmpty()) return null;

        FinancialMovement fm = opt.get();
        fm.setType(dto.getType());
        fm.setCategory(dto.getCategory());
        fm.setConcept(dto.getConcept());
        fm.setAmount(dto.getAmount());
        fm.setReference(dto.getReference());
        fm.setDescription(dto.getDescription());
        fm.setStatus(dto.getStatus());
        fm.setMovementDate(dto.getMovementDate() != null ? LocalDate.parse(dto.getMovementDate()) : null);

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId()).orElse(null);
            fm.setUser(user);
        }

        FinancialMovement updated = financialMovementRepository.save(fm);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        financialMovementRepository.deleteById(id);
    }

    @Override
    public Double sumByType(String type) {
        return financialMovementRepository.sumByType(type);
    }

    @Override
    public List<FinancialMovementDTO> findAll() {
        return listAll();
    }
    
    @Override
    public List<FinancialMovement> findAll(Specification<FinancialMovement> spec) {
        return financialMovementRepository.findAll(spec);
    }

    // ------------------ Mapeos ------------------

    private FinancialMovementDTO toDTO(FinancialMovement fm) {
        if (fm == null) return null;
        FinancialMovementDTO dto = new FinancialMovementDTO();
        dto.setId(fm.getId());
        dto.setType(fm.getType());
        dto.setCategory(fm.getCategory());
        dto.setConcept(fm.getConcept());
        dto.setAmount(fm.getAmount());
        dto.setMovementDate(fm.getMovementDate() != null ? fm.getMovementDate().toString() : null);
        dto.setReference(fm.getReference());
        dto.setDescription(fm.getDescription());
        dto.setStatus(fm.getStatus());
        dto.setUserId(fm.getUser() != null ? fm.getUser().getId() : null);
        return dto;
    }

    private FinancialMovement toEntity(FinancialMovementDTO dto) {
        if (dto == null) return null;
        FinancialMovement fm = new FinancialMovement();
        fm.setId(dto.getId());
        fm.setType(dto.getType());
        fm.setCategory(dto.getCategory());
        fm.setConcept(dto.getConcept());
        fm.setAmount(dto.getAmount());
        fm.setReference(dto.getReference());
        fm.setDescription(dto.getDescription());
        fm.setStatus(dto.getStatus());
        fm.setMovementDate(dto.getMovementDate() != null ? LocalDate.parse(dto.getMovementDate()) : null);

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId()).orElse(null);
            fm.setUser(user);
        }

        return fm;
    }
}
