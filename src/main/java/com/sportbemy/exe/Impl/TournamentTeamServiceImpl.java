package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.TournamentTeamDTO;
import com.sportbemy.exe.Entity.TournamentTeam;
import com.sportbemy.exe.Entity.Tournament;
import com.sportbemy.exe.Entity.Team;
import com.sportbemy.exe.Repository.TournamentTeamRepository;
import com.sportbemy.exe.Repository.TournamentRepository;
import com.sportbemy.exe.Repository.TeamRepository;
import com.sportbemy.exe.Service.TournamentTeamService;

import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

public class TournamentTeamServiceImpl implements TournamentTeamService {

    private final TournamentTeamRepository tournamentTeamRepository;
    private final TournamentRepository tournamentRepository;
    private final TeamRepository teamRepository;

    public TournamentTeamServiceImpl(TournamentTeamRepository tournamentTeamRepository,
                                     TournamentRepository tournamentRepository,
                                     TeamRepository teamRepository) {
        this.tournamentTeamRepository = tournamentTeamRepository;
        this.tournamentRepository = tournamentRepository;
        this.teamRepository = teamRepository;
    }

    @Override
    public List<TournamentTeamDTO> listAll() {
        return tournamentTeamRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TournamentTeamDTO getById(Long id) {
        Optional<TournamentTeam> opt = tournamentTeamRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public TournamentTeamDTO create(TournamentTeamDTO dto) {
        TournamentTeam entity = toEntity(dto);
        TournamentTeam saved = tournamentTeamRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public TournamentTeamDTO update(Long id, TournamentTeamDTO dto) {
        Optional<TournamentTeam> opt = tournamentTeamRepository.findById(id);
        if (opt.isEmpty()) return null;

        TournamentTeam tt = opt.get();
        tt.setPoints(dto.getPoints());

        if (dto.getTournamentId() != null) {
            Tournament tournament = tournamentRepository.findById(dto.getTournamentId()).orElse(null);
            tt.setTournament(tournament);
        }

        if (dto.getTeamId() != null) {
            Team team = teamRepository.findById(dto.getTeamId()).orElse(null);
            tt.setTeam(team);
        }

        TournamentTeam updated = tournamentTeamRepository.save(tt);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        tournamentTeamRepository.deleteById(id);
    }

    // ------------------ Mapeos ------------------

    private TournamentTeamDTO toDTO(TournamentTeam tt) {
        if (tt == null) return null;
        TournamentTeamDTO dto = new TournamentTeamDTO();
        dto.setId(tt.getId());
        dto.setTournamentId(tt.getTournament() != null ? tt.getTournament().getId() : null);
        dto.setTeamId(tt.getTeam() != null ? tt.getTeam().getId() : null);
        dto.setPoints(tt.getPoints());
        return dto;
    }

    private TournamentTeam toEntity(TournamentTeamDTO dto) {
        if (dto == null) return null;
        TournamentTeam tt = new TournamentTeam();
        tt.setId(dto.getId());
        tt.setPoints(dto.getPoints());

        if (dto.getTournamentId() != null) {
            Tournament tournament = tournamentRepository.findById(dto.getTournamentId()).orElse(null);
            tt.setTournament(tournament);
        }

        if (dto.getTeamId() != null) {
            Team team = teamRepository.findById(dto.getTeamId()).orElse(null);
            tt.setTeam(team);
        }

        return tt;
    }
}
