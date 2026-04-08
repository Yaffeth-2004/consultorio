package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.AppointmentResponse;
import com.edu.reserva_consultorio.dtos.CancelAppointmentRequest;
import com.edu.reserva_consultorio.dtos.CreateAppointmentRequest;
import com.edu.reserva_consultorio.entities.*;
import com.edu.reserva_consultorio.enums.AppointmentStatus;
import com.edu.reserva_consultorio.enums.OfficeStatus;
import com.edu.reserva_consultorio.enums.PatientStatus;
import com.edu.reserva_consultorio.mappers.AppointmentMapper;
import com.edu.reserva_consultorio.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final OfficeRepository officeRepository;
    private final AppointmentTypeRepository appointmentTypeRepository;
    private final DoctorScheduleRepository scheduleRepository;
    private final AppointmentMapper mapper;

    // ================================
    // 🟢 CREAR CITA
    // ================================
    @Override
    public AppointmentResponse create(CreateAppointmentRequest request) {

        // 🔹 Validar paciente
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new RuntimeException("Paciente no existe"));

        if (patient.getStatus() != PatientStatus.ACTIVE)
            throw new RuntimeException("Paciente inactivo");

        // 🔹 Validar doctor
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor no existe"));

        if (!doctor.getActive())
            throw new RuntimeException("Doctor inactivo");

        // 🔹 Validar consultorio
        Office office = officeRepository.findById(request.getOfficeId())
                .orElseThrow(() -> new RuntimeException("Consultorio no existe"));

        if (office.getStatus() != OfficeStatus.ACTIVE)
            throw new RuntimeException("Consultorio inactivo");

        // 🔹 Validar tipo de cita
        AppointmentType type = appointmentTypeRepository.findById(request.getAppointmentTypeId())
                .orElseThrow(() -> new RuntimeException("Tipo de cita no existe"));

        // 🔹 Validar fecha futura
        if (request.getStartAt().isBefore(LocalDateTime.now()))
            throw new RuntimeException("No se puede agendar en el pasado");

        // 🔹 Calcular endAt
        LocalDateTime endAt = request.getStartAt().plusMinutes(type.getDuration());

        // 🔹 Validar horario del doctor
        String day = request.getStartAt().getDayOfWeek().name();

        List<DoctorSchedule> schedules =
                scheduleRepository.findByDoctorIdAndDayOfWeek(doctor.getId(), day);

        boolean dentroHorario = schedules.stream().anyMatch(s ->
                !request.getStartAt().toLocalTime().isBefore(s.getStartTime()) &&
                        !endAt.toLocalTime().isAfter(s.getEndTime())
        );

        if (!dentroHorario)
            throw new RuntimeException("La cita está fuera del horario del doctor");

        // 🔥 Validar traslapes
        if (appointmentRepository.existsDoctorOverlap(doctor.getId(), request.getStartAt(), endAt))
            throw new RuntimeException("El doctor ya tiene una cita en ese horario");

        if (appointmentRepository.existsOfficeOverlap(office.getId(), request.getStartAt(), endAt))
            throw new RuntimeException("El consultorio está ocupado en ese horario");

        if (appointmentRepository.existsPatientOverlap(patient.getId(), request.getStartAt(), endAt))
            throw new RuntimeException("El paciente ya tiene una cita en ese horario");

        // 🔹 Crear cita
        Appointment appointment = mapper.toEntity(request, patient, doctor, office, type);
        appointment.setEndAt(endAt);
        appointment.setCreatedAt(LocalDateTime.now());

        return mapper.toResponse(appointmentRepository.save(appointment));
    }

    // ================================
    // 🔵 CONFIRMAR CITA
    // ================================
    @Override
    public void confirm(UUID id) {

        Appointment appointment = getEntity(id);

        if (appointment.getStatus() != AppointmentStatus.SCHEDULED)
            throw new RuntimeException("Solo citas en estado SCHEDULED pueden confirmarse");

        appointment.setStatus(AppointmentStatus.CONFIRMED);
        appointment.setUpdatedAt(LocalDateTime.now());

        appointmentRepository.save(appointment);
    }

    // ================================
    // 🔴 CANCELAR CITA
    // ================================
    @Override
    public void cancel(UUID id, CancelAppointmentRequest request) {

        Appointment appointment = getEntity(id);

        if (!(appointment.getStatus() == AppointmentStatus.SCHEDULED ||
                appointment.getStatus() == AppointmentStatus.CONFIRMED)) {
            throw new RuntimeException("Solo citas SCHEDULED o CONFIRMED pueden cancelarse");
        }

        if (request.getReason() == null || request.getReason().isBlank())
            throw new RuntimeException("El motivo de cancelación es obligatorio");

        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointment.setObservations(request.getReason());
        appointment.setUpdatedAt(LocalDateTime.now());

        appointmentRepository.save(appointment);
    }

    // ================================
    // 🟢 COMPLETAR CITA
    // ================================
    @Override
    public void complete(UUID id, String observations) {

        Appointment appointment = getEntity(id);

        if (appointment.getStatus() != AppointmentStatus.CONFIRMED)
            throw new RuntimeException("Solo citas CONFIRMED pueden completarse");

        if (LocalDateTime.now().isBefore(appointment.getStartAt()))
            throw new RuntimeException("No se puede completar antes de la hora de inicio");

        appointment.setStatus(AppointmentStatus.COMPLETED);
        appointment.setObservations(observations);
        appointment.setUpdatedAt(LocalDateTime.now());

        appointmentRepository.save(appointment);
    }

    // ================================
    // 🚫 NO SHOW
    // ================================
    @Override
    public void noShow(UUID id) {

        Appointment appointment = getEntity(id);

        if (appointment.getStatus() != AppointmentStatus.CONFIRMED)
            throw new RuntimeException("Solo citas CONFIRMED pueden marcarse como NO_SHOW");

        if (LocalDateTime.now().isBefore(appointment.getStartAt()))
            throw new RuntimeException("No se puede marcar NO_SHOW antes de la hora de inicio");

        appointment.setStatus(AppointmentStatus.NO_SHOW);
        appointment.setUpdatedAt(LocalDateTime.now());

        appointmentRepository.save(appointment);
    }

    // ================================
    // 🔧 MÉTODO AUXILIAR
    // ================================
    private Appointment getEntity(UUID id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));
    }
}
