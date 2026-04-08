package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.CreateOfficeRequest;
import com.edu.reserva_consultorio.dtos.OfficeResponse;
import com.edu.reserva_consultorio.dtos.UpdateOfficeRequest;

import java.util.List;
import java.util.UUID;

public interface OfficeService {

    OfficeResponse create(CreateOfficeRequest request);

    List<OfficeResponse> getAll();

    OfficeResponse update(UUID id, UpdateOfficeRequest request);
}