package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.EvaluationDTO;
import com.sportbemy.exe.Entity.Evaluation;
import com.sportbemy.exe.Entity.Training;
import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Repository.EvaluationRepository;
import com.sportbemy.exe.Repository.TrainingRepository;
import com.sportbemy.exe.Repository.UserRepository;
import com.sportbemy.exe.Service.EvaluationService;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

@Service   // 🔥 OBLIGATORIO PARA QUE SPRING CREE EL BEAN
@RequiredArgsConstructor
public class EvaluationServiceImpl implements EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final TrainingRepository trainingRepository;
    private final UserRepository userRepository;

    @Override
    public List<EvaluationDTO> listAll() {
        return evaluationRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EvaluationDTO getById(Long id) {
        Optional<Evaluation> opt = evaluationRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public EvaluationDTO create(EvaluationDTO dto) {
        Evaluation entity = toEntity(dto);
        Evaluation saved = evaluationRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public EvaluationDTO update(Long id, EvaluationDTO dto) {
        Optional<Evaluation> opt = evaluationRepository.findById(id);
        if (opt.isEmpty()) return null;

        Evaluation e = opt.get();
        e.setType(dto.getType());
        e.setScore(dto.getScore());
        e.setNotes(dto.getNotes());

        if (dto.getTrainingId() != null) {
            Training training = trainingRepository.findById(dto.getTrainingId()).orElse(null);
            e.setTraining(training);
        }

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId()).orElse(null);
            e.setUser(user);
        }

        Evaluation updated = evaluationRepository.save(e);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        evaluationRepository.deleteById(id);
    }

    private EvaluationDTO toDTO(Evaluation e) {
        if (e == null) return null;
        EvaluationDTO dto = new EvaluationDTO();
        dto.setId(e.getId());
        dto.setTrainingId(e.getTraining() != null ? e.getTraining().getId() : null);
        dto.setUserId(e.getUser() != null ? e.getUser().getId() : null);
        dto.setType(e.getType());
        dto.setScore(e.getScore());
        dto.setNotes(e.getNotes());
        return dto;
    }

    private Evaluation toEntity(EvaluationDTO dto) {
        if (dto == null) return null;

        Evaluation e = new Evaluation();
        e.setId(dto.getId());
        e.setType(dto.getType());
        e.setScore(dto.getScore());
        e.setNotes(dto.getNotes());

        if (dto.getTrainingId() != null) {
            Training training = trainingRepository.findById(dto.getTrainingId()).orElse(null);
            e.setTraining(training);
        }

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId()).orElse(null);
            e.setUser(user);
        }

        return e;
    }
}
