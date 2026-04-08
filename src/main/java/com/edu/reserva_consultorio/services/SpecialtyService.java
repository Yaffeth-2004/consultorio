package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.CreateSpecialtyRequest;
import com.edu.reserva_consultorio.dtos.SpecialtyResponse;

import java.util.List;

public interface SpecialtyService {

    SpecialtyResponse create(CreateSpecialtyRequest request);

    List<SpecialtyResponse> getAll();
}