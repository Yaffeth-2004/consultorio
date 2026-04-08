package com.edu.reserva_consultorio.mappers;

import com.edu.reserva_consultorio.dtos.CreateOfficeRequest;
import com.edu.reserva_consultorio.dtos.OfficeResponse;
import com.edu.reserva_consultorio.dtos.UpdateOfficeRequest;
import com.edu.reserva_consultorio.entities.Office;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface OfficeMapper {

    Office toEntity(CreateOfficeRequest request);

    void updateEntity(@MappingTarget Office office, UpdateOfficeRequest request);

    OfficeResponse toResponse(Office office);
}
