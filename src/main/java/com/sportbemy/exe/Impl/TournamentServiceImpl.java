package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.TournamentDTO;
import com.sportbemy.exe.Entity.Tournament;
import com.sportbemy.exe.Entity.Category;
import com.sportbemy.exe.Repository.TournamentRepository;
import com.sportbemy.exe.Repository.CategoryRepository;
import com.sportbemy.exe.Service.TournamentService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TournamentServiceImpl implements TournamentService {

    private final TournamentRepository tournamentRepository;
    private final CategoryRepository categoryRepository;

    public TournamentServiceImpl(TournamentRepository tournamentRepository,
                                 CategoryRepository categoryRepository) {
        this.tournamentRepository = tournamentRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<TournamentDTO> listAll() {
        return tournamentRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TournamentDTO getById(Long id) {
        Optional<Tournament> opt = tournamentRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public TournamentDTO create(TournamentDTO dto) {
        Tournament entity = toEntity(dto);
        Tournament saved = tournamentRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public TournamentDTO update(Long id, TournamentDTO dto) {
        Optional<Tournament> opt = tournamentRepository.findById(id);
        if (opt.isEmpty()) return null;

        Tournament t = opt.get();
        t.setName(dto.getName());
        t.setDescription(dto.getDescription());
        t.setType(dto.getType());
        t.setLocation(dto.getLocation());
        t.setStatus(dto.getStatus());
        t.setStartDate(dto.getStartDate() != null ? LocalDate.parse(dto.getStartDate()) : null);
        t.setEndDate(dto.getEndDate() != null ? LocalDate.parse(dto.getEndDate()) : null);

        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId()).orElse(null);
            t.setCategory(category);
        }

        Tournament updated = tournamentRepository.save(t);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        tournamentRepository.deleteById(id);
    }

    // ------------------ Mapeos ------------------

    private TournamentDTO toDTO(Tournament t) {
        if (t == null) return null;
        TournamentDTO dto = new TournamentDTO();
        dto.setId(t.getId());
        dto.setName(t.getName());
        dto.setDescription(t.getDescription());
        dto.setType(t.getType());
        dto.setCategoryId(t.getCategory() != null ? t.getCategory().getId() : null);
        dto.setStartDate(t.getStartDate() != null ? t.getStartDate().toString() : null);
        dto.setEndDate(t.getEndDate() != null ? t.getEndDate().toString() : null);
        dto.setLocation(t.getLocation());
        dto.setStatus(t.getStatus());
        return dto;
    }

    private Tournament toEntity(TournamentDTO dto) {
        if (dto == null) return null;
        Tournament t = new Tournament();
        t.setId(dto.getId());
        t.setName(dto.getName());
        t.setDescription(dto.getDescription());
        t.setType(dto.getType());
        t.setLocation(dto.getLocation());
        t.setStatus(dto.getStatus());
        t.setStartDate(dto.getStartDate() != null ? LocalDate.parse(dto.getStartDate()) : null);
        t.setEndDate(dto.getEndDate() != null ? LocalDate.parse(dto.getEndDate()) : null);

        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId()).orElse(null);
            t.setCategory(category);
        }

        return t;
    }
}
