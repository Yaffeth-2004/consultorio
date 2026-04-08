package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.CreateOfficeRequest;
import com.edu.reserva_consultorio.dtos.OfficeResponse;
import com.edu.reserva_consultorio.dtos.UpdateOfficeRequest;
import com.edu.reserva_consultorio.entities.Office;
import com.edu.reserva_consultorio.enums.OfficeStatus;
import com.edu.reserva_consultorio.mappers.OfficeMapper;
import com.edu.reserva_consultorio.repositories.OfficeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OfficeServiceImpl implements OfficeService {

    private final OfficeRepository repository;
    private final OfficeMapper mapper;

    @Override
    public OfficeResponse create(CreateOfficeRequest request) {
        Office office = mapper.toEntity(request);
        office.setStatus(OfficeStatus.ACTIVE);
        return mapper.toResponse(repository.save(office));
    }

    @Override
    public List<OfficeResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public OfficeResponse update(UUID id, UpdateOfficeRequest request) {
        Office office = getEntity(id);
        mapper.updateEntity(office, request);
        return mapper.toResponse(repository.save(office));
    }

    private Office getEntity(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultorio no encontrado"));
    }
}
