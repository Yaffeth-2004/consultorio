package com.edu.reserva_consultorio.dtos;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateDoctorRequest {

    private String name;
    private Boolean active;
    private UUID specialtyId;
}
