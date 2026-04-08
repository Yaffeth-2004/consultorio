package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.CreateDoctorScheduleRequest;
import com.edu.reserva_consultorio.dtos.DoctorScheduleResponse;
import com.edu.reserva_consultorio.entities.Doctor;
import com.edu.reserva_consultorio.entities.DoctorSchedule;
import com.edu.reserva_consultorio.mappers.DoctorScheduleMapper;
import com.edu.reserva_consultorio.repositories.DoctorRepository;
import com.edu.reserva_consultorio.repositories.DoctorScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DoctorScheduleServiceImpl implements DoctorScheduleService {

    private final DoctorScheduleRepository repository;
    private final DoctorRepository doctorRepository;
    private final DoctorScheduleMapper mapper;

    @Override
    public DoctorScheduleResponse create(UUID doctorId, CreateDoctorScheduleRequest request) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor no existe"));

        DoctorSchedule schedule = mapper.toEntity(request, doctor);

        return mapper.toResponse(repository.save(schedule));
    }

    @Override
    public List<DoctorScheduleResponse> getByDoctor(UUID doctorId) {

        return repository.findAll()
                .stream()
                .filter(s -> s.getDoctor().getId().equals(doctorId))
                .map(mapper::toResponse)
                .toList();
    }
}
