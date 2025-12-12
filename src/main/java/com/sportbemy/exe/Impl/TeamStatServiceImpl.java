package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.TeamStatDTO;
import com.sportbemy.exe.Entity.TeamStat;
import com.sportbemy.exe.Entity.Team;
import com.sportbemy.exe.Repository.TeamStatRepository;
import com.sportbemy.exe.Repository.TeamRepository;
import com.sportbemy.exe.Service.TeamStatService;

import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

public class TeamStatServiceImpl implements TeamStatService {

    private final TeamStatRepository teamStatRepository;
    private final TeamRepository teamRepository;

    public TeamStatServiceImpl(TeamStatRepository teamStatRepository,
                               TeamRepository teamRepository) {
        this.teamStatRepository = teamStatRepository;
        this.teamRepository = teamRepository;
    }

    @Override
    public List<TeamStatDTO> listAll() {
        return teamStatRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TeamStatDTO getById(Long id) {
        Optional<TeamStat> opt = teamStatRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public TeamStatDTO create(TeamStatDTO dto) {
        TeamStat entity = toEntity(dto);
        TeamStat saved = teamStatRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public TeamStatDTO update(Long id, TeamStatDTO dto) {
        Optional<TeamStat> opt = teamStatRepository.findById(id);
        if (opt.isEmpty()) return null;

        TeamStat ts = opt.get();
        ts.setMatchesPlayed(dto.getMatchesPlayed());
        ts.setMatchesWon(dto.getMatchesWon());
        ts.setMatchesLost(dto.getMatchesLost());
        ts.setMatchesDrawn(dto.getMatchesDrawn());
        ts.setGoalsFor(dto.getGoalsFor());
        ts.setGoalsAgainst(dto.getGoalsAgainst());
        ts.setTrainingsCompleted(dto.getTrainingsCompleted());

        if (dto.getTeamId() != null) {
            Team team = teamRepository.findById(dto.getTeamId()).orElse(null);
            ts.setTeam(team);
        }

        TeamStat updated = teamStatRepository.save(ts);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        teamStatRepository.deleteById(id);
    }

    // ------------------ Mapeos ------------------

    private TeamStatDTO toDTO(TeamStat ts) {
        if (ts == null) return null;
        TeamStatDTO dto = new TeamStatDTO();
        dto.setId(ts.getId());
        dto.setTeamId(ts.getTeam() != null ? ts.getTeam().getId() : null);
        dto.setMatchesPlayed(ts.getMatchesPlayed());
        dto.setMatchesWon(ts.getMatchesWon());
        dto.setMatchesLost(ts.getMatchesLost());
        dto.setMatchesDrawn(ts.getMatchesDrawn());
        dto.setGoalsFor(ts.getGoalsFor());
        dto.setGoalsAgainst(ts.getGoalsAgainst());
        dto.setTrainingsCompleted(ts.getTrainingsCompleted());
        return dto;
    }

    private TeamStat toEntity(TeamStatDTO dto) {
        if (dto == null) return null;
        TeamStat ts = new TeamStat();
        ts.setId(dto.getId());
        ts.setMatchesPlayed(dto.getMatchesPlayed());
        ts.setMatchesWon(dto.getMatchesWon());
        ts.setMatchesLost(dto.getMatchesLost());
        ts.setMatchesDrawn(dto.getMatchesDrawn());
        ts.setGoalsFor(dto.getGoalsFor());
        ts.setGoalsAgainst(dto.getGoalsAgainst());
        ts.setTrainingsCompleted(dto.getTrainingsCompleted());

        if (dto.getTeamId() != null) {
            Team team = teamRepository.findById(dto.getTeamId()).orElse(null);
            ts.setTeam(team);
        }

        return ts;
    }
}
