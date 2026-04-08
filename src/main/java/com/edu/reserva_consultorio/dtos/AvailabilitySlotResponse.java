package com.edu.reserva_consultorio.dtos;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AvailabilitySlotResponse {

    private LocalDateTime startAt;
    private LocalDateTime endAt;

}