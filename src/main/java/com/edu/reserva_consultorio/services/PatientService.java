package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.CreatePatientRequest;
import com.edu.reserva_consultorio.dtos.PatientResponse;
import com.edu.reserva_consultorio.dtos.UpdatePatientRequest;

import java.util.List;
import java.util.UUID;

public interface PatientService {

    PatientResponse create(CreatePatientRequest request);

    PatientResponse getById(UUID id);

    List<PatientResponse> getAll();

    PatientResponse update(UUID id, UpdatePatientRequest request);
}
