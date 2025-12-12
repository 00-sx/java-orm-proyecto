package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.AdministrativeRecordDTO;
import com.sportbemy.exe.Entity.AdministrativeRecord;
import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Repository.AdministrativeRecordRepository;
import com.sportbemy.exe.Repository.UserRepository;
import com.sportbemy.exe.Service.AdministrativeRecordService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

@Service
public class AdministrativeRecordServiceImpl implements AdministrativeRecordService {

    private final AdministrativeRecordRepository administrativeRecordRepository;
    private final UserRepository userRepository;

    @Autowired
    public AdministrativeRecordServiceImpl(AdministrativeRecordRepository administrativeRecordRepository,
                                           UserRepository userRepository) {
        this.administrativeRecordRepository = administrativeRecordRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<AdministrativeRecordDTO> listAll() {
        return administrativeRecordRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AdministrativeRecordDTO getById(Long id) {
        Optional<AdministrativeRecord> opt = administrativeRecordRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public AdministrativeRecordDTO create(AdministrativeRecordDTO dto) {
        AdministrativeRecord entity = toEntity(dto);
        AdministrativeRecord saved = administrativeRecordRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public AdministrativeRecordDTO update(Long id, AdministrativeRecordDTO dto) {
        Optional<AdministrativeRecord> opt = administrativeRecordRepository.findById(id);
        if (opt.isEmpty()) return null;

        AdministrativeRecord ar = opt.get();
        ar.setName(dto.getName());
        ar.setType(dto.getType());
        ar.setDescription(dto.getDescription());
        ar.setDocument(dto.getDocument());
        ar.setPhone(dto.getPhone());
        ar.setEmail(dto.getEmail());
        ar.setAddress(dto.getAddress());
        ar.setStatus(dto.getStatus());
        ar.setAmount(dto.getAmount());
        ar.setNotes(dto.getNotes());
        ar.setStartDate(dto.getStartDate() != null ? LocalDate.parse(dto.getStartDate()) : null);
        ar.setEndDate(dto.getEndDate() != null ? LocalDate.parse(dto.getEndDate()) : null);

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId()).orElse(null);
            ar.setUser(user);
        }

        AdministrativeRecord updated = administrativeRecordRepository.save(ar);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        administrativeRecordRepository.deleteById(id);
    }

    @Override
    public long count() {
        return administrativeRecordRepository.count();
    }

    @Override
    public long countByStatus(String status) {
        return administrativeRecordRepository.countByStatus(status);
    }

    @Override
    public long countDistinctUsers() {
        return administrativeRecordRepository.countDistinctUsers();
    }

    @Override
    public List<AdministrativeRecordDTO> findAll() {
        return listAll();
    }
    
    @Override
    public List<AdministrativeRecord> findAll(Specification<AdministrativeRecord> spec) {
        return administrativeRecordRepository.findAll(spec);
    }

    // ------------------ Mapeos ------------------

    private AdministrativeRecordDTO toDTO(AdministrativeRecord ar) {
        if (ar == null) return null;
        AdministrativeRecordDTO dto = new AdministrativeRecordDTO();
        dto.setId(ar.getId());
        dto.setName(ar.getName());
        dto.setType(ar.getType());
        dto.setDescription(ar.getDescription());
        dto.setDocument(ar.getDocument());
        dto.setPhone(ar.getPhone());
        dto.setEmail(ar.getEmail());
        dto.setAddress(ar.getAddress());
        dto.setStatus(ar.getStatus());
        dto.setStartDate(ar.getStartDate() != null ? ar.getStartDate().toString() : null);
        dto.setEndDate(ar.getEndDate() != null ? ar.getEndDate().toString() : null);
        dto.setAmount(ar.getAmount());
        dto.setNotes(ar.getNotes());
        dto.setUserId(ar.getUser() != null ? ar.getUser().getId() : null);
        return dto;
    }

    private AdministrativeRecord toEntity(AdministrativeRecordDTO dto) {
        if (dto == null) return null;
        AdministrativeRecord ar = new AdministrativeRecord();
        ar.setId(dto.getId());
        ar.setName(dto.getName());
        ar.setType(dto.getType());
        ar.setDescription(dto.getDescription());
        ar.setDocument(dto.getDocument());
        ar.setPhone(dto.getPhone());
        ar.setEmail(dto.getEmail());
        ar.setAddress(dto.getAddress());
        ar.setStatus(dto.getStatus());
        ar.setStartDate(dto.getStartDate() != null ? LocalDate.parse(dto.getStartDate()) : null);
        ar.setEndDate(dto.getEndDate() != null ? LocalDate.parse(dto.getEndDate()) : null);
        ar.setAmount(dto.getAmount());
        ar.setNotes(dto.getNotes());

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId()).orElse(null);
            ar.setUser(user);
        }

        return ar;
    }
}
