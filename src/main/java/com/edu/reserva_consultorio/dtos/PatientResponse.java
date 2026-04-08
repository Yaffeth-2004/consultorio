package com.edu.reserva_consultorio.dtos;

import com.edu.reserva_consultorio.enums.PatientStatus;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PatientResponse {

    private UUID id;
    private String name;
    private String contactInfo;
    private PatientStatus status;
}
