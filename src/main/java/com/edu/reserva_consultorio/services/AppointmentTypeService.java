package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.AppointmentTypeResponse;
import com.edu.reserva_consultorio.dtos.CreateAppointmentTypeRequest;

import java.util.List;

public interface AppointmentTypeService {

    AppointmentTypeResponse create(CreateAppointmentTypeRequest request);

    List<AppointmentTypeResponse> getAll();
}
