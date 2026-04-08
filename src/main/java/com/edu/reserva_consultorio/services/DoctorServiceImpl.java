package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.CreateDoctorRequest;
import com.edu.reserva_consultorio.dtos.DoctorResponse;
import com.edu.reserva_consultorio.dtos.UpdateDoctorRequest;
import com.edu.reserva_consultorio.entities.Doctor;
import com.edu.reserva_consultorio.entities.Specialty;
import com.edu.reserva_consultorio.mappers.DoctorMapper;
import com.edu.reserva_consultorio.repositories.DoctorRepository;
import com.edu.reserva_consultorio.repositories.SpecialtyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository repository;
    private final SpecialtyRepository specialtyRepository;
    private final DoctorMapper mapper;

    @Override
    public DoctorResponse create(CreateDoctorRequest request) {
        Specialty specialty = specialtyRepository.findById(request.getSpecialtyId())
                .orElseThrow(() -> new RuntimeException("Especialidad no existe"));

        Doctor doctor = mapper.toEntity(request, specialty);
        return mapper.toResponse(repository.save(doctor));
    }

    @Override
    public DoctorResponse getById(UUID id) {
        return mapper.toResponse(getEntity(id));
    }

    @Override
    public List<DoctorResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public DoctorResponse update(UUID id, UpdateDoctorRequest request) {
        Doctor doctor = getEntity(id);

        Specialty specialty = specialtyRepository.findById(request.getSpecialtyId())
                .orElseThrow(() -> new RuntimeException("Especialidad no existe"));

        mapper.updateEntity(doctor, request, specialty);

        return mapper.toResponse(repository.save(doctor));
    }

    private Doctor getEntity(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor no encontrado"));
    }
}
