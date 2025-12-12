package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.EntrenadorEquipoDTO;
import com.sportbemy.exe.Entity.EntrenadorEquipo;
import com.sportbemy.exe.Entity.Team;
import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Repository.EntrenadorEquipoRepository;
import com.sportbemy.exe.Repository.TeamRepository;
import com.sportbemy.exe.Repository.UserRepository;
import com.sportbemy.exe.Service.EntrenadorEquipoService;

import java.time.LocalDateTime;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

public class EntrenadorEquipoServiceImpl implements EntrenadorEquipoService {

    private final EntrenadorEquipoRepository entrenadorEquipoRepository;
    private final UserRepository userRepository;
    private final TeamRepository teamRepository;

    public EntrenadorEquipoServiceImpl(EntrenadorEquipoRepository entrenadorEquipoRepository,
                                       UserRepository userRepository,
                                       TeamRepository teamRepository) {
        this.entrenadorEquipoRepository = entrenadorEquipoRepository;
        this.userRepository = userRepository;
        this.teamRepository = teamRepository;
    }

    @Override
    public List<EntrenadorEquipoDTO> listAll() {
        return entrenadorEquipoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EntrenadorEquipoDTO getById(Long id) {
        Optional<EntrenadorEquipo> opt = entrenadorEquipoRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public EntrenadorEquipoDTO create(EntrenadorEquipoDTO dto) {
        EntrenadorEquipo entity = toEntity(dto);
        EntrenadorEquipo saved = entrenadorEquipoRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public EntrenadorEquipoDTO update(Long id, EntrenadorEquipoDTO dto) {
        Optional<EntrenadorEquipo> opt = entrenadorEquipoRepository.findById(id);
        if (opt.isEmpty()) return null;

        EntrenadorEquipo ee = opt.get();

        if (dto.getEntrenadorId() != null) {
            User entrenador = userRepository.findById(dto.getEntrenadorId()).orElse(null);
            ee.setEntrenador(entrenador);
        }

        if (dto.getEquipoId() != null) {
            Team equipo = teamRepository.findById(dto.getEquipoId()).orElse(null);
            ee.setEquipo(equipo);
        }

        ee.setFechaAsignacion(dto.getFechaAsignacion() != null ? dto.getFechaAsignacion() : LocalDateTime.now());

        EntrenadorEquipo updated = entrenadorEquipoRepository.save(ee);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        entrenadorEquipoRepository.deleteById(id);
    }

    // ------------------ Mapeos ------------------

    private EntrenadorEquipoDTO toDTO(EntrenadorEquipo ee) {
        if (ee == null) return null;
        EntrenadorEquipoDTO dto = new EntrenadorEquipoDTO();
        dto.setId(ee.getId());
        dto.setEntrenadorId(ee.getEntrenador() != null ? ee.getEntrenador().getId() : null);
        dto.setEquipoId(ee.getEquipo() != null ? ee.getEquipo().getId() : null);
        dto.setFechaAsignacion(ee.getFechaAsignacion());
        return dto;
    }

    private EntrenadorEquipo toEntity(EntrenadorEquipoDTO dto) {
        if (dto == null) return null;
        EntrenadorEquipo ee = new EntrenadorEquipo();
        ee.setId(dto.getId());
        ee.setFechaAsignacion(dto.getFechaAsignacion() != null ? dto.getFechaAsignacion() : LocalDateTime.now());

        if (dto.getEntrenadorId() != null) {
            User entrenador = userRepository.findById(dto.getEntrenadorId()).orElse(null);
            ee.setEntrenador(entrenador);
        }

        if (dto.getEquipoId() != null) {
            Team equipo = teamRepository.findById(dto.getEquipoId()).orElse(null);
            ee.setEquipo(equipo);
        }

        return ee;
    }
}
