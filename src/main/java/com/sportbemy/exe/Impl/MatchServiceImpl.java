package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.MatchDTO;
import com.sportbemy.exe.Entity.Match;
import com.sportbemy.exe.Entity.Team;
import com.sportbemy.exe.Entity.Tournament;
import com.sportbemy.exe.Repository.MatchRepository;
import com.sportbemy.exe.Repository.TeamRepository;
import com.sportbemy.exe.Repository.TournamentRepository;
import com.sportbemy.exe.Service.MatchService;

import java.time.LocalDateTime;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

public class MatchServiceImpl implements MatchService {

    private final MatchRepository matchRepository;
    private final TeamRepository teamRepository;
    private final TournamentRepository tournamentRepository;

    public MatchServiceImpl(MatchRepository matchRepository,
                            TeamRepository teamRepository,
                            TournamentRepository tournamentRepository) {
        this.matchRepository = matchRepository;
        this.teamRepository = teamRepository;
        this.tournamentRepository = tournamentRepository;
    }

    @Override
    public List<MatchDTO> listAll() {
        return matchRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MatchDTO getById(Long id) {
        Optional<Match> opt = matchRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public MatchDTO create(MatchDTO dto) {
        Match entity = toEntity(dto);
        Match saved = matchRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public MatchDTO update(Long id, MatchDTO dto) {
        Optional<Match> opt = matchRepository.findById(id);
        if (opt.isEmpty()) return null;

        Match m = opt.get();
        m.setLocation(dto.getLocation());
        m.setGoalsHome(dto.getGoalsHome());
        m.setGoalsAway(dto.getGoalsAway());
        m.setStatus(dto.getStatus());
        m.setMatchDate(dto.getMatchDate() != null ? LocalDateTime.parse(dto.getMatchDate()) : null);

        if (dto.getTournamentId() != null) {
            Tournament tournament = tournamentRepository.findById(dto.getTournamentId()).orElse(null);
            m.setTournament(tournament);
        }

        if (dto.getTeamHomeId() != null) {
            Team home = teamRepository.findById(dto.getTeamHomeId()).orElse(null);
            m.setTeamHome(home);
        }

        if (dto.getTeamAwayId() != null) {
            Team away = teamRepository.findById(dto.getTeamAwayId()).orElse(null);
            m.setTeamAway(away);
        }

        Match updated = matchRepository.save(m);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        matchRepository.deleteById(id);
    }

    // ------------------ Mapeos ------------------

    private MatchDTO toDTO(Match m) {
        if (m == null) return null;
        MatchDTO dto = new MatchDTO();
        dto.setId(m.getId());
        dto.setTournamentId(m.getTournament() != null ? m.getTournament().getId() : null);
        dto.setTeamHomeId(m.getTeamHome() != null ? m.getTeamHome().getId() : null);
        dto.setTeamAwayId(m.getTeamAway() != null ? m.getTeamAway().getId() : null);
        dto.setMatchDate(m.getMatchDate() != null ? m.getMatchDate().toString() : null);
        dto.setLocation(m.getLocation());
        dto.setGoalsHome(m.getGoalsHome());
        dto.setGoalsAway(m.getGoalsAway());
        dto.setStatus(m.getStatus());
        return dto;
    }

    private Match toEntity(MatchDTO dto) {
        if (dto == null) return null;
        Match m = new Match();
        m.setId(dto.getId());
        m.setLocation(dto.getLocation());
        m.setGoalsHome(dto.getGoalsHome());
        m.setGoalsAway(dto.getGoalsAway());
        m.setStatus(dto.getStatus());
        m.setMatchDate(dto.getMatchDate() != null ? LocalDateTime.parse(dto.getMatchDate()) : null);

        if (dto.getTournamentId() != null) {
            Tournament tournament = tournamentRepository.findById(dto.getTournamentId()).orElse(null);
            m.setTournament(tournament);
        }

        if (dto.getTeamHomeId() != null) {
            Team home = teamRepository.findById(dto.getTeamHomeId()).orElse(null);
            m.setTeamHome(home);
        }

        if (dto.getTeamAwayId() != null) {
            Team away = teamRepository.findById(dto.getTeamAwayId()).orElse(null);
            m.setTeamAway(away);
        }

        return m;
    }
}
