package com.edu.reserva_consultorio.mappers;

import com.edu.reserva_consultorio.dtos.AppointmentResponse;
import com.edu.reserva_consultorio.dtos.CreateAppointmentRequest;
import com.edu.reserva_consultorio.entities.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "endAt", ignore = true) // lo calcula el service
    @Mapping(target = "status", constant = "SCHEDULED")
    @Mapping(target = "patient", source = "patient")
    @Mapping(target = "doctor", source = "doctor")
    @Mapping(target = "office", source = "office")
    @Mapping(target = "appointmentType", source = "appointmentType")
    Appointment toEntity(CreateAppointmentRequest request,
                         Patient patient,
                         Doctor doctor,
                         Office office,
                         AppointmentType appointmentType);

    @Mapping(target = "patientName", source = "patient.name")
    @Mapping(target = "doctorName", source = "doctor.name")
    @Mapping(target = "officeName", source = "office.name")
    @Mapping(target = "appointmentTypeName", source = "appointmentType.name")
    AppointmentResponse toResponse(Appointment appointment);
}