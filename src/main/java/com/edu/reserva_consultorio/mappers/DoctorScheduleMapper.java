package com.edu.reserva_consultorio.mappers;

import com.edu.reserva_consultorio.dtos.CreateDoctorScheduleRequest;
import com.edu.reserva_consultorio.dtos.DoctorScheduleResponse;
import com.edu.reserva_consultorio.entities.Doctor;
import com.edu.reserva_consultorio.entities.DoctorSchedule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DoctorScheduleMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "doctor", source = "doctor")
    DoctorSchedule toEntity(CreateDoctorScheduleRequest request, Doctor doctor);

    @Mapping(target = "doctorId", source = "doctor.id")
    DoctorScheduleResponse toResponse(DoctorSchedule schedule);
}