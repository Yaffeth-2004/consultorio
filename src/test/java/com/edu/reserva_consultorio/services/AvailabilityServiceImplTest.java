package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.AvailabilitySlotResponse;
import com.edu.reserva_consultorio.entities.Appointment;
import com.edu.reserva_consultorio.entities.DoctorSchedule;
import com.edu.reserva_consultorio.repositories.AppointmentRepository;
import com.edu.reserva_consultorio.repositories.DoctorScheduleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AvailabilityServiceImplTest {

    @Mock
    private DoctorScheduleRepository scheduleRepository;
    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private AvailabilityServiceImpl availabilityService;

    @Test
    void getAvailability_ShouldReturnAvailableSlots() {
        UUID doctorId = UUID.randomUUID();
        LocalDate date = LocalDate.now().plusDays(1);
        int duration = 30;

        DoctorSchedule schedule = new DoctorSchedule();
        schedule.setStartTime(LocalTime.of(8, 0));
        schedule.setEndTime(LocalTime.of(9, 0)); // Expected slots: 8:00-8:30, 8:30-9:00

        when(scheduleRepository.findByDoctorIdAndDayOfWeek(eq(doctorId), any()))
                .thenReturn(List.of(schedule));

        // Mock an appointment that occupies the first slot
        Appointment appointment = new Appointment();
        appointment.setStartAt(date.atTime(8, 0));
        appointment.setEndAt(date.atTime(8, 30));

        when(appointmentRepository.findByDoctorIdAndStartAtBetween(eq(doctorId), any(), any()))
                .thenReturn(List.of(appointment));

        List<AvailabilitySlotResponse> slots = availabilityService.getAvailability(doctorId, date, duration);

        // Should return only the second slot
        assertEquals(1, slots.size());
        assertEquals(date.atTime(8, 30), slots.get(0).getStartAt());
        assertEquals(date.atTime(9, 0), slots.get(0).getEndAt());
    }
}
