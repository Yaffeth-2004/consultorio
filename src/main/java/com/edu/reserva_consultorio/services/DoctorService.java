package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.CreateDoctorRequest;
import com.edu.reserva_consultorio.dtos.DoctorResponse;
import com.edu.reserva_consultorio.dtos.UpdateDoctorRequest;

import java.util.List;
import java.util.UUID;

public interface DoctorService {

    DoctorResponse create(CreateDoctorRequest request);

    DoctorResponse getById(UUID id);

    List<DoctorResponse> getAll();

    DoctorResponse update(UUID id, UpdateDoctorRequest request);
}