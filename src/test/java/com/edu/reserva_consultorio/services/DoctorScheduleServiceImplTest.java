package com.edu.reserva_consultorio.services;

import com.edu.reserva_consultorio.dtos.CreateDoctorScheduleRequest;
import com.edu.reserva_consultorio.dtos.DoctorScheduleResponse;
import com.edu.reserva_consultorio.entities.Doctor;
import com.edu.reserva_consultorio.entities.DoctorSchedule;
import com.edu.reserva_consultorio.mappers.DoctorScheduleMapper;
import com.edu.reserva_consultorio.repositories.DoctorRepository;
import com.edu.reserva_consultorio.repositories.DoctorScheduleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DoctorScheduleServiceImplTest {

    @Mock
    private DoctorScheduleRepository repository;
    @Mock
    private DoctorRepository doctorRepository;
    @Mock
    private DoctorScheduleMapper mapper;

    @InjectMocks
    private DoctorScheduleServiceImpl scheduleService;

    @Test
    void create_ShouldReturnResponse() {
        UUID doctorId = UUID.randomUUID();
        CreateDoctorScheduleRequest request = CreateDoctorScheduleRequest.builder()
                .dayOfWeek("MONDAY")
                .startTime(LocalTime.of(8, 0))
                .endTime(LocalTime.of(12, 0))
                .build();

        Doctor doctor = new Doctor();
        doctor.setId(doctorId);

        DoctorSchedule schedule = new DoctorSchedule();

        when(doctorRepository.findById(doctorId)).thenReturn(Optional.of(doctor));
        when(mapper.toEntity(any(), any())).thenReturn(schedule);
        when(repository.save(any())).thenReturn(schedule);
        when(mapper.toResponse(any())).thenReturn(new DoctorScheduleResponse());

        DoctorScheduleResponse response = scheduleService.create(doctorId, request);

        assertNotNull(response);
    }

    @Test
    void getByDoctor_ShouldReturnList() {
        UUID doctorId = UUID.randomUUID();
        Doctor doctor = new Doctor();
        doctor.setId(doctorId);

        DoctorSchedule schedule = new DoctorSchedule();
        schedule.setDoctor(doctor);

        when(repository.findAll()).thenReturn(List.of(schedule));
        when(mapper.toResponse(any())).thenReturn(new DoctorScheduleResponse());

        List<DoctorScheduleResponse> responses = scheduleService.getByDoctor(doctorId);

        assertEquals(1, responses.size());
    }
}
