package com.edu.reserva_consultorio.dtos;

import lombok.*;

import java.time.LocalTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateDoctorScheduleRequest {

    private String dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
}