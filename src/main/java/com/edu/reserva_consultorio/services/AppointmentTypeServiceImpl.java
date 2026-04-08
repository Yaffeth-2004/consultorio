package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.AppointmentTypeResponse;
import com.edu.reserva_consultorio.dtos.CreateAppointmentTypeRequest;
import com.edu.reserva_consultorio.mappers.AppointmentTypeMapper;
import com.edu.reserva_consultorio.repositories.AppointmentTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentTypeServiceImpl implements AppointmentTypeService {

    private final AppointmentTypeRepository repository;
    private final AppointmentTypeMapper mapper;

    @Override
    public AppointmentTypeResponse create(CreateAppointmentTypeRequest request) {
        return mapper.toResponse(repository.save(mapper.toEntity(request)));
    }

    @Override
    public List<AppointmentTypeResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
