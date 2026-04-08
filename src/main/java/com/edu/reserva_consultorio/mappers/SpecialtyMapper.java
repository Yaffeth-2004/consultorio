package com.edu.reserva_consultorio.mappers;

import com.edu.reserva_consultorio.dtos.CreateSpecialtyRequest;
import com.edu.reserva_consultorio.dtos.SpecialtyResponse;
import com.edu.reserva_consultorio.entities.Specialty;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SpecialtyMapper {

    Specialty toEntity(CreateSpecialtyRequest request);

    SpecialtyResponse toResponse(Specialty specialty);
}