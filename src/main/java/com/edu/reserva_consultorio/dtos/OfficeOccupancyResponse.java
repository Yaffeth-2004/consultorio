package com.edu.reserva_consultorio.dtos;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OfficeOccupancyResponse {

    private UUID officeId;
    private Long totalAppointments;
}