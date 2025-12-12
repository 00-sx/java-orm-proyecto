package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.AttendanceDTO;
import com.sportbemy.exe.Entity.Attendance;
import com.sportbemy.exe.Entity.Training;
import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Repository.AttendanceRepository;
import com.sportbemy.exe.Repository.TrainingRepository;
import com.sportbemy.exe.Repository.UserRepository;
import com.sportbemy.exe.Service.AttendanceService;

import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final TrainingRepository trainingRepository;
    private final UserRepository userRepository;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository,
                                 TrainingRepository trainingRepository,
                                 UserRepository userRepository) {
        this.attendanceRepository = attendanceRepository;
        this.trainingRepository = trainingRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<AttendanceDTO> listAll() {
        return attendanceRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AttendanceDTO getById(Long id) {
        Optional<Attendance> opt = attendanceRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public AttendanceDTO create(AttendanceDTO dto) {
        Attendance entity = toEntity(dto);
        Attendance saved = attendanceRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public AttendanceDTO update(Long id, AttendanceDTO dto) {
        Optional<Attendance> opt = attendanceRepository.findById(id);
        if (opt.isEmpty()) return null;

        Attendance a = opt.get();
        a.setStatus(dto.getStatus());
        a.setJustification(dto.getJustification());

        if (dto.getTrainingId() != null) {
            Training training = trainingRepository.findById(dto.getTrainingId()).orElse(null);
            a.setTraining(training);
        }

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId()).orElse(null);
            a.setUser(user);
        }

        Attendance updated = attendanceRepository.save(a);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        attendanceRepository.deleteById(id);
    }

    // ------------------ Mapeos ------------------

    private AttendanceDTO toDTO(Attendance a) {
        if (a == null) return null;
        AttendanceDTO dto = new AttendanceDTO();
        dto.setId(a.getId());
        dto.setTrainingId(a.getTraining() != null ? a.getTraining().getId() : null);
        dto.setUserId(a.getUser() != null ? a.getUser().getId() : null);
        dto.setStatus(a.getStatus());
        dto.setJustification(a.getJustification());
        return dto;
    }

    private Attendance toEntity(AttendanceDTO dto) {
        if (dto == null) return null;
        Attendance a = new Attendance();
        a.setId(dto.getId());
        a.setStatus(dto.getStatus());
        a.setJustification(dto.getJustification());

        if (dto.getTrainingId() != null) {
            Training training = trainingRepository.findById(dto.getTrainingId()).orElse(null);
            a.setTraining(training);
        }

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId()).orElse(null);
            a.setUser(user);
        }

        return a;
    }
}
