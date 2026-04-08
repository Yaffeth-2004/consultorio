package com.edu.reserva_consultorio.dtos;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CancelAppointmentRequest {

    private String reason;
}
