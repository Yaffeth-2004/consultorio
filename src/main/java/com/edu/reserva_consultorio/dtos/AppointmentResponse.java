package com.edu.reserva_consultorio.dtos;

import com.edu.reserva_consultorio.enums.AppointmentStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentResponse {

    private UUID id;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private AppointmentStatus status;
    private String observations;

    private String patientName;
    private String doctorName;
    private String officeName;
    private String appointmentTypeName;
}
