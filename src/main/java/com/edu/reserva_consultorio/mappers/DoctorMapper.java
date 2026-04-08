package com.edu.reserva_consultorio.mappers;

import com.edu.reserva_consultorio.dtos.CreateDoctorRequest;
import com.edu.reserva_consultorio.dtos.DoctorResponse;
import com.edu.reserva_consultorio.dtos.UpdateDoctorRequest;
import com.edu.reserva_consultorio.entities.Doctor;
import com.edu.reserva_consultorio.entities.Specialty;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DoctorMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", constant = "true")
    @Mapping(target = "specialty", source = "specialty")
    @Mapping(target = "name", source = "request.name") // 🔥 CLAVE
    Doctor toEntity(CreateDoctorRequest request, Specialty specialty);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "specialty", source = "specialty")
    @Mapping(target = "name", source = "request.name") // 🔥 CLAVE
    void updateEntity(@MappingTarget Doctor doctor, UpdateDoctorRequest request, Specialty specialty);

    @Mapping(target = "specialtyName", source = "specialty.name")
    DoctorResponse toResponse(Doctor doctor);
}
