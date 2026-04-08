package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.AvailabilitySlotResponse;
import com.edu.reserva_consultorio.entities.Appointment;
import com.edu.reserva_consultorio.entities.DoctorSchedule;
import com.edu.reserva_consultorio.repositories.AppointmentRepository;
import com.edu.reserva_consultorio.repositories.DoctorScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AvailabilityServiceImpl implements AvailabilityService {

    private final DoctorScheduleRepository scheduleRepository;
    private final AppointmentRepository appointmentRepository;

    @Override
    public List<AvailabilitySlotResponse> getAvailability(UUID doctorId, LocalDate date, int duration) {

        String day = date.getDayOfWeek().name();

        List<DoctorSchedule> schedules =
                scheduleRepository.findByDoctorIdAndDayOfWeek(doctorId, day);

        List<Appointment> appointments =
                appointmentRepository.findByDoctorIdAndStartAtBetween(
                        doctorId,
                        date.atStartOfDay(),
                        date.atTime(23, 59)
                );

        List<AvailabilitySlotResponse> slots = new ArrayList<>();

        for (DoctorSchedule s : schedules) {

            LocalDateTime current = date.atTime(s.getStartTime());

            while (!current.plusMinutes(duration).isAfter(date.atTime(s.getEndTime()))) {

                LocalDateTime end = current.plusMinutes(duration);
                LocalDateTime slotStart = current;

                boolean ocupado = appointments.stream().anyMatch(a ->
                        a.getStartAt().isBefore(end) && a.getEndAt().isAfter(slotStart)
                );

                if (!ocupado) {
                    slots.add(AvailabilitySlotResponse.builder()
                            .startAt(current)
                            .endAt(end)
                            .build());
                }

                current = current.plusMinutes(duration);
            }
        }

        return slots;
    }
}