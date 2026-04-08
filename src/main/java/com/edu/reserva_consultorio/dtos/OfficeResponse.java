package com.edu.reserva_consultorio.dtos;

import com.edu.reserva_consultorio.enums.OfficeStatus;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OfficeResponse {

    private UUID id;
    private String name;
    private String location;
    private OfficeStatus status;
}
