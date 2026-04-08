package com.edu.reserva_consultorio.dtos;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor

public class NoShowPatientResponse {

    private UUID patientId;
    private Long totalNoShows;

    public NoShowPatientResponse(UUID patientId, Long totalNoShows) {
        this.patientId = patientId;
        this.totalNoShows = totalNoShows;
    }
}