package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.AvailabilitySlotResponse;
import com.edu.reserva_consultorio.dtos.DoctorProductivityResponse;
import com.edu.reserva_consultorio.dtos.NoShowPatientResponse;
import com.edu.reserva_consultorio.dtos.OfficeOccupancyResponse;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface AvailabilityService {

    List<AvailabilitySlotResponse> getAvailability(UUID doctorId, LocalDate date, int duration);


}
