package com.edu.reserva_consultorio.mappers;

import com.edu.reserva_consultorio.dtos.AppointmentTypeResponse;
import com.edu.reserva_consultorio.dtos.CreateAppointmentTypeRequest;
import com.edu.reserva_consultorio.entities.AppointmentType;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AppointmentTypeMapper {

    AppointmentType toEntity(CreateAppointmentTypeRequest request);

    AppointmentTypeResponse toResponse(AppointmentType type);
}
