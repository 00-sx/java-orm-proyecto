
package com.sportbemy.exe.DTO;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EntrenadorEquipoDTO {
    private Long id;
    private Long entrenadorId;
    private Long equipoId;
    private LocalDateTime fechaAsignacion;
}
