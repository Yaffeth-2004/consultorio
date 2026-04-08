package com.edu.reserva_consultorio.dtos;

import com.edu.reserva_consultorio.enums.OfficeStatus;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateOfficeRequest {

    private String name;
    private String location;
    private OfficeStatus status;
}
