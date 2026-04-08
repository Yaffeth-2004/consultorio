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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AppointmentServiceImplTest {

    @Mock
    private AppointmentRepository appointmentRepository;
    @Mock
    private PatientRepository patientRepository;
    @Mock
    private DoctorRepository doctorRepository;
    @Mock
    private OfficeRepository officeRepository;
    @Mock
    private AppointmentTypeRepository appointmentTypeRepository;
    @Mock
    private DoctorScheduleRepository scheduleRepository;
    @Mock
    private AppointmentMapper mapper;

    @InjectMocks
    private AppointmentServiceImpl appointmentService;

    private CreateAppointmentRequest createRequest;
    private Patient patient;
    private Doctor doctor;
    private Office office;
    private AppointmentType type;
    private UUID id;

    @BeforeEach
    void setUp() {
        id = UUID.randomUUID();
        createRequest = CreateAppointmentRequest.builder()
                .patientId(id)
                .doctorId(id)
                .officeId(id)
                .appointmentTypeId(id)
                .startAt(LocalDateTime.now().plusDays(1))
                .build();

        patient = new Patient();
        patient.setId(id);
        patient.setStatus(PatientStatus.ACTIVE);

        doctor = new Doctor();
        doctor.setId(id);
        doctor.setActive(true);

        office = new Office();
        office.setId(id);
        office.setStatus(OfficeStatus.ACTIVE);

        type = new AppointmentType();
        type.setId(id);
        type.setDuration(30);
    }

    @Test
    void create_ShouldThrowException_WhenStartAtIsInPast() {
        createRequest.setStartAt(LocalDateTime.now().minusDays(1));

        when(patientRepository.findById(any())).thenReturn(Optional.of(patient));
        when(doctorRepository.findById(any())).thenReturn(Optional.of(doctor));
        when(officeRepository.findById(any())).thenReturn(Optional.of(office));
        when(appointmentTypeRepository.findById(any())).thenReturn(Optional.of(type));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> appointmentService.create(createRequest));
        assertEquals("No se puede agendar en el pasado", exception.getMessage());
    }

    @Test
    void create_ShouldCalculateEndAtCorrectly() {
        when(patientRepository.findById(any())).thenReturn(Optional.of(patient));
        when(doctorRepository.findById(any())).thenReturn(Optional.of(doctor));
        when(officeRepository.findById(any())).thenReturn(Optional.of(office));
        when(appointmentTypeRepository.findById(any())).thenReturn(Optional.of(type));

        DoctorSchedule schedule = new DoctorSchedule();
        schedule.setStartTime(LocalTime.of(8, 0));
        schedule.setEndTime(LocalTime.of(18, 0));
        
        createRequest.setStartAt(LocalDateTime.now().plusDays(1).with(LocalTime.of(10, 0)));
        
        when(scheduleRepository.findByDoctorIdAndDayOfWeek(any(), any())).thenReturn(List.of(schedule));
        when(appointmentRepository.existsDoctorOverlap(any(), any(), any())).thenReturn(false);
        when(appointmentRepository.existsOfficeOverlap(any(), any(), any())).thenReturn(false);
        when(appointmentRepository.existsPatientOverlap(any(), any(), any())).thenReturn(false);
        
        Appointment appointment = new Appointment();
        when(mapper.toEntity(any(), any(), any(), any(), any())).thenReturn(appointment);
        when(appointmentRepository.save(any())).thenReturn(appointment);
        when(mapper.toResponse(any())).thenReturn(new AppointmentResponse());

        appointmentService.create(createRequest);

        assertEquals(createRequest.getStartAt().plusMinutes(type.getDuration()), appointment.getEndAt());
    }

    @Test
    void create_ShouldThrowException_WhenOutsideSchedule() {
        when(patientRepository.findById(any())).thenReturn(Optional.of(patient));
        when(doctorRepository.findById(any())).thenReturn(Optional.of(doctor));
        when(officeRepository.findById(any())).thenReturn(Optional.of(office));
        when(appointmentTypeRepository.findById(any())).thenReturn(Optional.of(type));

        DoctorSchedule schedule = new DoctorSchedule();
        schedule.setStartTime(LocalTime.of(8, 0));
        schedule.setEndTime(LocalTime.of(9, 0));
        
        createRequest.setStartAt(LocalDateTime.now().plusDays(1).with(LocalTime.of(10, 0)));
        
        when(scheduleRepository.findByDoctorIdAndDayOfWeek(any(), any())).thenReturn(List.of(schedule));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> appointmentService.create(createRequest));
        assertEquals("La cita está fuera del horario del doctor", exception.getMessage());
    }

    @Test
    void create_ShouldThrowException_WhenDoctorOverlap() {
        when(patientRepository.findById(any())).thenReturn(Optional.of(patient));
        when(doctorRepository.findById(any())).thenReturn(Optional.of(doctor));
        when(officeRepository.findById(any())).thenReturn(Optional.of(office));
        when(appointmentTypeRepository.findById(any())).thenReturn(Optional.of(type));

        DoctorSchedule schedule = new DoctorSchedule();
        schedule.setStartTime(LocalTime.of(8, 0));
        schedule.setEndTime(LocalTime.of(18, 0));
        
        createRequest.setStartAt(LocalDateTime.now().plusDays(1).with(LocalTime.of(10, 0)));
        
        when(scheduleRepository.findByDoctorIdAndDayOfWeek(any(), any())).thenReturn(List.of(schedule));
        when(appointmentRepository.existsDoctorOverlap(any(), any(), any())).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> appointmentService.create(createRequest));
        assertEquals("El doctor ya tiene una cita en ese horario", exception.getMessage());
    }

    @Test
    void create_ShouldThrowException_WhenOfficeOverlap() {
        when(patientRepository.findById(any())).thenReturn(Optional.of(patient));
        when(doctorRepository.findById(any())).thenReturn(Optional.of(doctor));
        when(officeRepository.findById(any())).thenReturn(Optional.of(office));
        when(appointmentTypeRepository.findById(any())).thenReturn(Optional.of(type));

        DoctorSchedule schedule = new DoctorSchedule();
        schedule.setStartTime(LocalTime.of(8, 0));
        schedule.setEndTime(LocalTime.of(18, 0));
        
        createRequest.setStartAt(LocalDateTime.now().plusDays(1).with(LocalTime.of(10, 0)));
        
        when(scheduleRepository.findByDoctorIdAndDayOfWeek(any(), any())).thenReturn(List.of(schedule));
        when(appointmentRepository.existsDoctorOverlap(any(), any(), any())).thenReturn(false);
        when(appointmentRepository.existsOfficeOverlap(any(), any(), any())).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> appointmentService.create(createRequest));
        assertEquals("El consultorio está ocupado en ese horario", exception.getMessage());
    }

    @Test
    void create_ShouldThrowException_WhenPatientOverlap() {
        when(patientRepository.findById(any())).thenReturn(Optional.of(patient));
        when(doctorRepository.findById(any())).thenReturn(Optional.of(doctor));
        when(officeRepository.findById(any())).thenReturn(Optional.of(office));
        when(appointmentTypeRepository.findById(any())).thenReturn(Optional.of(type));

        DoctorSchedule schedule = new DoctorSchedule();
        schedule.setStartTime(LocalTime.of(8, 0));
        schedule.setEndTime(LocalTime.of(18, 0));
        
        createRequest.setStartAt(LocalDateTime.now().plusDays(1).with(LocalTime.of(10, 0)));
        
        when(scheduleRepository.findByDoctorIdAndDayOfWeek(any(), any())).thenReturn(List.of(schedule));
        when(appointmentRepository.existsDoctorOverlap(any(), any(), any())).thenReturn(false);
        when(appointmentRepository.existsOfficeOverlap(any(), any(), any())).thenReturn(false);
        when(appointmentRepository.existsPatientOverlap(any(), any(), any())).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> appointmentService.create(createRequest));
        assertEquals("El paciente ya tiene una cita en ese horario", exception.getMessage());
    }

    @Test
    void cancel_ShouldSetStatusToCancelled() {
        Appointment appointment = new Appointment();
        appointment.setStatus(AppointmentStatus.SCHEDULED);
        when(appointmentRepository.findById(id)).thenReturn(Optional.of(appointment));
        
        CancelAppointmentRequest cancelRequest = CancelAppointmentRequest.builder()
                .reason("Test reason")
                .build();

        appointmentService.cancel(id, cancelRequest);

        assertEquals(AppointmentStatus.CANCELLED, appointment.getStatus());
        assertEquals("Test reason", appointment.getObservations());
        verify(appointmentRepository).save(appointment);
    }

    @Test
    void complete_ShouldSetStatusToCompleted() {
        Appointment appointment = new Appointment();
        appointment.setStatus(AppointmentStatus.CONFIRMED);
        appointment.setStartAt(LocalDateTime.now().minusHours(1));
        when(appointmentRepository.findById(id)).thenReturn(Optional.of(appointment));

        appointmentService.complete(id, "Completed observations");

        assertEquals(AppointmentStatus.COMPLETED, appointment.getStatus());
        assertEquals("Completed observations", appointment.getObservations());
        verify(appointmentRepository).save(appointment);
    }

    @Test
    void noShow_ShouldSetStatusToNoShow() {
        Appointment appointment = new Appointment();
        appointment.setStatus(AppointmentStatus.CONFIRMED);
        appointment.setStartAt(LocalDateTime.now().minusHours(1));
        when(appointmentRepository.findById(id)).thenReturn(Optional.of(appointment));

        appointmentService.noShow(id);

        assertEquals(AppointmentStatus.NO_SHOW, appointment.getStatus());
        verify(appointmentRepository).save(appointment);
    }
}
