package com.edu.reserva_consultorio.dtos;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateAppointmentTypeRequest {

    private String name;
    private Integer duration;
}
