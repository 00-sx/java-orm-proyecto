package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.CompetitionDTO;
import com.sportbemy.exe.Entity.Competition;
import com.sportbemy.exe.Entity.Team;
import com.sportbemy.exe.Repository.CompetitionRepository;
import com.sportbemy.exe.Repository.TeamRepository;
import com.sportbemy.exe.Service.CompetitionService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

public class CompetitionServiceImpl implements CompetitionService {

    private final CompetitionRepository competitionRepository;
    private final TeamRepository teamRepository;

    public CompetitionServiceImpl(CompetitionRepository competitionRepository,
                                  TeamRepository teamRepository) {
        this.competitionRepository = competitionRepository;
        this.teamRepository = teamRepository;
    }

    @Override
    public List<CompetitionDTO> listAll() {
        return competitionRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CompetitionDTO getById(Long id) {
        Optional<Competition> opt = competitionRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public CompetitionDTO create(CompetitionDTO dto) {
        Competition entity = toEntity(dto);
        Competition saved = competitionRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public CompetitionDTO update(Long id, CompetitionDTO dto) {
        Optional<Competition> opt = competitionRepository.findById(id);
        if (opt.isEmpty()) return null;

        Competition c = opt.get();
        c.setName(dto.getName());
        c.setType(dto.getType());
        c.setOpponent(dto.getOpponent());
        c.setDate(dto.getDate() != null ? LocalDate.parse(dto.getDate()) : null);
        c.setTime(dto.getTime() != null ? LocalTime.parse(dto.getTime()) : null);
        c.setLocation(dto.getLocation());
        c.setResult(dto.getResult());

        if (dto.getTeamId() != null) {
            Team team = teamRepository.findById(dto.getTeamId()).orElse(null);
            c.setTeam(team);
        }

        Competition updated = competitionRepository.save(c);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        competitionRepository.deleteById(id);
    }

    // ------------------ Mapeos ------------------

    private CompetitionDTO toDTO(Competition c) {
        if (c == null) return null;
        CompetitionDTO dto = new CompetitionDTO();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setType(c.getType());
        dto.setTeamId(c.getTeam() != null ? c.getTeam().getId() : null);
        dto.setOpponent(c.getOpponent());
        dto.setDate(c.getDate() != null ? c.getDate().toString() : null);
        dto.setTime(c.getTime() != null ? c.getTime().toString() : null);
        dto.setLocation(c.getLocation());
        dto.setResult(c.getResult());
        return dto;
    }

    private Competition toEntity(CompetitionDTO dto) {
        if (dto == null) return null;
        Competition c = new Competition();
        c.setId(dto.getId());
        c.setName(dto.getName());
        c.setType(dto.getType());
        c.setOpponent(dto.getOpponent());
        c.setDate(dto.getDate() != null ? LocalDate.parse(dto.getDate()) : null);
        c.setTime(dto.getTime() != null ? LocalTime.parse(dto.getTime()) : null);
        c.setLocation(dto.getLocation());
        c.setResult(dto.getResult());

        if (dto.getTeamId() != null) {
            Team team = teamRepository.findById(dto.getTeamId()).orElse(null);
            c.setTeam(team);
        }

        return c;
    }
}
