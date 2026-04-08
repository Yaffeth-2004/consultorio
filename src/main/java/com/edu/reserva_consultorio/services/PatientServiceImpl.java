package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.CreatePatientRequest;
import com.edu.reserva_consultorio.dtos.PatientResponse;
import com.edu.reserva_consultorio.dtos.UpdatePatientRequest;
import com.edu.reserva_consultorio.entities.Patient;
import com.edu.reserva_consultorio.enums.PatientStatus;
import com.edu.reserva_consultorio.mappers.PatientMapper;
import com.edu.reserva_consultorio.repositories.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repository;
    private final PatientMapper mapper;

    @Override
    public PatientResponse create(CreatePatientRequest request) {
        Patient patient = mapper.toEntity(request);
        patient.setStatus(PatientStatus.ACTIVE);
        return mapper.toResponse(repository.save(patient));
    }

    @Override
    public PatientResponse getById(UUID id) {
        return mapper.toResponse(getEntity(id));
    }

    @Override
    public List<PatientResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public PatientResponse update(UUID id, UpdatePatientRequest request) {
        Patient patient = getEntity(id);
        mapper.updateEntity(patient, request);
        return mapper.toResponse(repository.save(patient));
    }

    private Patient getEntity(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
    }
}