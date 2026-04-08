package com.edu.reserva_consultorio.dtos;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateDoctorRequest {

    private String name;
    private UUID specialtyId;
}