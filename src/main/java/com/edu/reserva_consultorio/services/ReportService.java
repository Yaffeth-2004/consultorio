package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.DoctorProductivityResponse;
import com.edu.reserva_consultorio.dtos.NoShowPatientResponse;
import com.edu.reserva_consultorio.dtos.OfficeOccupancyResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface ReportService {

    List<OfficeOccupancyResponse> officeOccupancy(LocalDateTime start, LocalDateTime end);

    List<DoctorProductivityResponse> doctorProductivity();

    List<NoShowPatientResponse> noShowPatients(LocalDateTime start, LocalDateTime end);
}
