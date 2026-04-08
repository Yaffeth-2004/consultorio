package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.AppointmentResponse;
import com.edu.reserva_consultorio.dtos.CancelAppointmentRequest;
import com.edu.reserva_consultorio.dtos.CreateAppointmentRequest;

import java.util.UUID;

public interface AppointmentService {

    AppointmentResponse create(CreateAppointmentRequest request);

    void confirm(UUID id);

    void cancel(UUID id, CancelAppointmentRequest request);

    void complete(UUID id, String observations);

    void noShow(UUID id);
}
