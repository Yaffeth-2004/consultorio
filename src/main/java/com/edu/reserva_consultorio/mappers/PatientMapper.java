package com.edu.reserva_consultorio.mappers;

import com.edu.reserva_consultorio.dtos.CreatePatientRequest;
import com.edu.reserva_consultorio.dtos.PatientResponse;
import com.edu.reserva_consultorio.dtos.UpdatePatientRequest;
import com.edu.reserva_consultorio.entities.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    Patient toEntity(CreatePatientRequest request);

    void updateEntity(@MappingTarget Patient patient, UpdatePatientRequest request);

    PatientResponse toResponse(Patient patient);
}