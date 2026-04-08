package com.edu.reserva_consultorio.dtos;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateAppointmentRequest {

    private UUID patientId;
    private UUID doctorId;
    private UUID officeId;
    private UUID appointmentTypeId;
    private LocalDateTime startAt;
}