package com.sportbemy.exe.Impl; // asegúrate que esta carpeta coincida con el package

import com.sportbemy.exe.DTO.TeamDTO;
import com.sportbemy.exe.Entity.Team;
import com.sportbemy.exe.Entity.Category;
import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Repository.TeamRepository;
import com.sportbemy.exe.Service.TeamService;
import com.sportbemy.exe.spec.TeamSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TeamServiceImpl implements TeamService {

    @Autowired
    private TeamRepository teamRepository;

    @Override
    public List<TeamDTO> listAll() {
        return teamRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<TeamDTO> findByCriteria(String name, Long categoryId, Long trainerId, Integer status) {
        Specification<Team> spec = TeamSpecification.hasName(name)
                .and(TeamSpecification.hasCategory(categoryId))
                .and(TeamSpecification.hasTrainer(trainerId))
                .and(TeamSpecification.hasStatus(status));

        return teamRepository.findAll(spec)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TeamDTO getById(Long id) {
        return teamRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));
    }

    @Override
    public TeamDTO create(TeamDTO dto) {
        Team team = mapToEntity(dto);
        Team saved = teamRepository.save(team);
        return mapToDTO(saved);
    }

    @Override
    public TeamDTO update(Long id, TeamDTO dto) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));

        team.setName(dto.getName());
        team.setDescription(dto.getDescription());

        if (dto.getCategoryId() != null) {
            Category category = new Category();
            category.setId(dto.getCategoryId());
            team.setCategory(category);
        } else {
            team.setCategory(null);
        }

        if (dto.getTrainerId() != null) {
            User trainer = new User();
            trainer.setId(dto.getTrainerId());
            team.setTrainer(trainer);
        } else {
            team.setTrainer(null);
        }

        team.setLogo(dto.getLogo());
        team.setStatus(dto.getStatus());

        Team updated = teamRepository.save(team);
        return mapToDTO(updated);
    }

    @Override
    public void delete(Long id) {
        teamRepository.deleteById(id);
    }

    @Override
    public long count() {
        return teamRepository.count();
    }

    @Override
    public long countByCategory(Category category) {
        return teamRepository.countByCategory(category);
    }

    @Override
    public List<TeamDTO> findAll() {
        return listAll();
    }

    // Métodos auxiliares
    private TeamDTO mapToDTO(Team team) {
        TeamDTO dto = new TeamDTO();
        dto.setId(team.getId());
        dto.setName(team.getName());
        dto.setDescription(team.getDescription());
        dto.setCategoryId(team.getCategory() != null ? team.getCategory().getId() : null);
        dto.setTrainerId(team.getTrainer() != null ? team.getTrainer().getId() : null);
        dto.setLogo(team.getLogo());
        dto.setStatus(team.getStatus());
        return dto;
    }

    private Team mapToEntity(TeamDTO dto) {
        Team team = new Team();
        team.setName(dto.getName());
        team.setDescription(dto.getDescription());

        if (dto.getCategoryId() != null) {
            Category category = new Category();
            category.setId(dto.getCategoryId());
            team.setCategory(category);
        }

        if (dto.getTrainerId() != null) {
            User trainer = new User();
            trainer.setId(dto.getTrainerId());
            team.setTrainer(trainer);
        }

        team.setLogo(dto.getLogo());
        team.setStatus(dto.getStatus());
        return team;
    }
}
