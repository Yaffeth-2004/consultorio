package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.CreateDoctorScheduleRequest;
import com.edu.reserva_consultorio.dtos.DoctorScheduleResponse;

import java.util.List;
import java.util.UUID;

public interface DoctorScheduleService {

    DoctorScheduleResponse create(UUID doctorId, CreateDoctorScheduleRequest request);

    List<DoctorScheduleResponse> getByDoctor(UUID doctorId);
}
