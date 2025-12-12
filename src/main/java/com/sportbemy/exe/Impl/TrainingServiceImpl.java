package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.TrainingDTO;
import com.sportbemy.exe.Entity.Training;
import com.sportbemy.exe.Entity.Category;
import com.sportbemy.exe.Entity.Team;
import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Repository.TrainingRepository;
import com.sportbemy.exe.Repository.CategoryRepository;
import com.sportbemy.exe.Repository.TeamRepository;
import com.sportbemy.exe.Repository.UserRepository;
import com.sportbemy.exe.Service.TrainingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

@Service
public class TrainingServiceImpl implements TrainingService {

    private final TrainingRepository trainingRepository;
    private final CategoryRepository categoryRepository;
    private final TeamRepository teamRepository;
    private final UserRepository userRepository;

    @Autowired
    public TrainingServiceImpl(TrainingRepository trainingRepository,
                               CategoryRepository categoryRepository,
                               TeamRepository teamRepository,
                               UserRepository userRepository) {
        this.trainingRepository = trainingRepository;
        this.categoryRepository = categoryRepository;
        this.teamRepository = teamRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<TrainingDTO> listAll() {
        return trainingRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TrainingDTO getById(Long id) {
        Optional<Training> opt = trainingRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public TrainingDTO create(TrainingDTO dto) {
        Training entity = toEntity(dto);
        Training saved = trainingRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public TrainingDTO update(Long id, TrainingDTO dto) {
        Optional<Training> opt = trainingRepository.findById(id);
        if (opt.isEmpty()) return null;

        Training t = opt.get();
        t.setTitle(dto.getTitle());
        t.setDescription(dto.getDescription());
        t.setLocation(dto.getLocation());
        t.setDuration(dto.getDuration());
        t.setDate(dto.getDate() != null ? LocalDate.parse(dto.getDate()) : null);
        t.setTime(dto.getTime() != null ? LocalTime.parse(dto.getTime()) : null);

        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId()).orElse(null);
            t.setCategory(category);
        }
        if (dto.getTeamId() != null) {
            Team team = teamRepository.findById(dto.getTeamId()).orElse(null);
            t.setTeam(team);
        }
        if (dto.getTrainerId() != null) {
            User trainer = userRepository.findById(dto.getTrainerId()).orElse(null);
            t.setTrainer(trainer);
        }

        Training updated = trainingRepository.save(t);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        trainingRepository.deleteById(id);
    }

    @Override
    public long count() {
        return trainingRepository.count();
    }

    @Override
    public long countByDateAfter(LocalDate date) {
        return trainingRepository.countByDateAfter(date);
    }

    @Override
    public List<TrainingDTO> findAll() {
        return listAll();
    }

    // ------------------ Mapeos ------------------

    private TrainingDTO toDTO(Training t) {
        if (t == null) return null;
        TrainingDTO dto = new TrainingDTO();
        dto.setId(t.getId());
        dto.setTitle(t.getTitle());
        dto.setDescription(t.getDescription());
        dto.setDate(t.getDate() != null ? t.getDate().toString() : null);
        dto.setTime(t.getTime() != null ? t.getTime().toString() : null);
        dto.setDuration(t.getDuration());
        dto.setLocation(t.getLocation());
        dto.setCategoryId(t.getCategory() != null ? t.getCategory().getId() : null);
        dto.setTeamId(t.getTeam() != null ? t.getTeam().getId() : null);
        dto.setTrainerId(t.getTrainer() != null ? t.getTrainer().getId() : null);
        return dto;
    }

    private Training toEntity(TrainingDTO dto) {
        if (dto == null) return null;
        Training t = new Training();
        t.setId(dto.getId());
        t.setTitle(dto.getTitle());
        t.setDescription(dto.getDescription());
        t.setLocation(dto.getLocation());
        t.setDuration(dto.getDuration());
        t.setDate(dto.getDate() != null ? LocalDate.parse(dto.getDate()) : null);
        t.setTime(dto.getTime() != null ? LocalTime.parse(dto.getTime()) : null);

        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId()).orElse(null);
            t.setCategory(category);
        }
        if (dto.getTeamId() != null) {
            Team team = teamRepository.findById(dto.getTeamId()).orElse(null);
            t.setTeam(team);
        }
        if (dto.getTrainerId() != null) {
            User trainer = userRepository.findById(dto.getTrainerId()).orElse(null);
            t.setTrainer(trainer);
        }

        return t;
    }
}
