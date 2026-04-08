package com.edu.reserva_consultorio.dtos;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateOfficeRequest {

    private String name;
    private String location;
}
