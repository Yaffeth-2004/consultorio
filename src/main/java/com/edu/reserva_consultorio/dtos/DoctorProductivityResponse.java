package com.edu.reserva_consultorio.dtos;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DoctorProductivityResponse {

    private UUID doctorId;
    private Long completedAppointments;
}
