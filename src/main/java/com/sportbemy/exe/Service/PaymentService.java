// PaymentService.java
package com.sportbemy.exe.Service;
import com.sportbemy.exe.DTO.PaymentDTO;
import java.util.List;

public interface PaymentService {
    List<PaymentDTO> listAll();
    PaymentDTO getById(Long id);
    PaymentDTO create(PaymentDTO dto);
    PaymentDTO update(Long id, PaymentDTO dto);
    void delete(Long id);
}
