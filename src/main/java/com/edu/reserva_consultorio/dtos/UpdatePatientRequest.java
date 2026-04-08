package com.edu.reserva_consultorio.dtos;

import com.edu.reserva_consultorio.enums.PatientStatus;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePatientRequest {

    private String name;
    private String contactInfo;
    private PatientStatus status;
}
