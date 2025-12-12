package com.sportbemy.exe.Impl;

import com.sportbemy.exe.DTO.PaymentDTO;
import com.sportbemy.exe.Entity.Payment;
import com.sportbemy.exe.Entity.User;
import com.sportbemy.exe.Repository.PaymentRepository;
import com.sportbemy.exe.Repository.UserRepository;
import com.sportbemy.exe.Service.PaymentService;

import org.springframework.stereotype.Service;   // <--- IMPORTANTE

import java.time.LocalDate;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Optional;

@Service   // <--- ESTA ES LA PARTE QUE FALTABA
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository,
                              UserRepository userRepository) {
        this.paymentRepository = paymentRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<PaymentDTO> listAll() {
        return paymentRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PaymentDTO getById(Long id) {
        Optional<Payment> opt = paymentRepository.findById(id);
        return opt.map(this::toDTO).orElse(null);
    }

    @Override
    public PaymentDTO create(PaymentDTO dto) {
        Payment entity = toEntity(dto);
        Payment saved = paymentRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public PaymentDTO update(Long id, PaymentDTO dto) {
        Optional<Payment> opt = paymentRepository.findById(id);
        if (opt.isEmpty()) return null;

        Payment p = opt.get();
        p.setAmount(dto.getAmount());
        p.setPaymentMethod(dto.getPaymentMethod());
        p.setConcept(dto.getConcept());
        p.setStatus(dto.getStatus());
        p.setNotes(dto.getNotes());
        p.setDueDate(dto.getDueDate() != null ? LocalDate.parse(dto.getDueDate()) : null);
        p.setPaymentDate(dto.getPaymentDate() != null ? LocalDate.parse(dto.getPaymentDate()) : null);

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId()).orElse(null);
            p.setUser(user);
        }

        Payment updated = paymentRepository.save(p);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        paymentRepository.deleteById(id);
    }

    private PaymentDTO toDTO(Payment p) {
        if (p == null) return null;
        PaymentDTO dto = new PaymentDTO();
        dto.setId(p.getId());
        dto.setUserId(p.getUser() != null ? p.getUser().getId() : null);
        dto.setAmount(p.getAmount());
        dto.setPaymentMethod(p.getPaymentMethod());
        dto.setConcept(p.getConcept());
        dto.setDueDate(p.getDueDate() != null ? p.getDueDate().toString() : null);
        dto.setPaymentDate(p.getPaymentDate() != null ? p.getPaymentDate().toString() : null);
        dto.setStatus(p.getStatus());
        dto.setNotes(p.getNotes());
        return dto;
    }

    private Payment toEntity(PaymentDTO dto) {
        if (dto == null) return null;
        Payment p = new Payment();
        p.setId(dto.getId());
        p.setAmount(dto.getAmount());
        p.setPaymentMethod(dto.getPaymentMethod());
        p.setConcept(dto.getConcept());
        p.setStatus(dto.getStatus());
        p.setNotes(dto.getNotes());
        p.setDueDate(dto.getDueDate() != null ? LocalDate.parse(dto.getDueDate()) : null);
        p.setPaymentDate(dto.getPaymentDate() != null ? LocalDate.parse(dto.getPaymentDate()) : null);

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId()).orElse(null);
            p.setUser(user);
        }

        return p;
    }
}
