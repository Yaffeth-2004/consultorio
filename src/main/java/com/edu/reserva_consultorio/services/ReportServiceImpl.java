package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.DoctorProductivityResponse;
import com.edu.reserva_consultorio.dtos.NoShowPatientResponse;
import com.edu.reserva_consultorio.dtos.OfficeOccupancyResponse;
import com.edu.reserva_consultorio.repositories.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final AppointmentRepository appointmentRepository;

    @Override
    public List<OfficeOccupancyResponse> officeOccupancy(LocalDateTime start, LocalDateTime end) {
        return appointmentRepository.getOfficeOccupancy(start, end);
    }

    @Override
    public List<DoctorProductivityResponse> doctorProductivity() {
        return appointmentRepository.getDoctorProductivity();
    }

    @Override
    public List<NoShowPatientResponse> noShowPatients(LocalDateTime start, LocalDateTime end) {
        return appointmentRepository.getNoShowPatients(start, end);
    }
}
