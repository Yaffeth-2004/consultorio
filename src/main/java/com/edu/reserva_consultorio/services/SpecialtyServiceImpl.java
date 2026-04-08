package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.CreateSpecialtyRequest;
import com.edu.reserva_consultorio.dtos.SpecialtyResponse;
import com.edu.reserva_consultorio.mappers.SpecialtyMapper;
import com.edu.reserva_consultorio.repositories.SpecialtyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SpecialtyServiceImpl implements SpecialtyService {

    private final SpecialtyRepository repository;
    private final SpecialtyMapper mapper;

    @Override
    public SpecialtyResponse create(CreateSpecialtyRequest request) {
        return mapper.toResponse(repository.save(mapper.toEntity(request)));
    }

    @Override
    public List<SpecialtyResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}