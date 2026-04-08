package com.edu.reserva_consultorio.repositories;

import com.edu.reserva_consultorio.entities.Doctor;
import com.edu.reserva_consultorio.entities.DoctorSchedule;
import com.edu.reserva_consultorio.entities.Specialty;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public class DoctorScheduleRepositoryIT extends AbstractRepositoryIT {

    @Autowired
    private DoctorScheduleRepository doctorScheduleRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private SpecialtyRepository specialtyRepository;

    @Test
    public void shouldSaveAndFindDoctorSchedule() {
        // Arrange
        Specialty specialty = specialtyRepository.save(Specialty.builder().name("Surgery").build());
        Doctor doctor = doctorRepository.save(Doctor.builder().name("Dr. House").active(true).specialty(specialty).build());

        DoctorSchedule schedule = DoctorSchedule.builder()
                .doctor(doctor)
                .dayOfWeek("MONDAY")
                .startTime(LocalTime.of(8, 0))
                .endTime(LocalTime.of(12, 0))
                .build();

        // Act
        DoctorSchedule savedSchedule = doctorScheduleRepository.save(schedule);
        Optional<DoctorSchedule> foundSchedule = doctorScheduleRepository.findById(savedSchedule.getId());

        // Assert
        assertThat(foundSchedule).isPresent();
        assertThat(foundSchedule.get().getDayOfWeek()).isEqualTo("MONDAY");
    }

    @Test
    public void shouldFindByDoctorIdAndDayOfWeek() {
        // Arrange
        Specialty specialty = specialtyRepository.save(Specialty.builder().name("Oncology").build());
        Doctor doctor = doctorRepository.save(Doctor.builder().name("Dr. Strange").active(true).specialty(specialty).build());

        doctorScheduleRepository.save(DoctorSchedule.builder().doctor(doctor).dayOfWeek("TUESDAY").startTime(LocalTime.of(9,0)).endTime(LocalTime.of(11,0)).build());
        doctorScheduleRepository.save(DoctorSchedule.builder().doctor(doctor).dayOfWeek("WEDNESDAY").startTime(LocalTime.of(9,0)).endTime(LocalTime.of(11,0)).build());

        // Act
        List<DoctorSchedule> schedules = doctorScheduleRepository.findByDoctorIdAndDayOfWeek(doctor.getId(), "TUESDAY");

        // Assert
        assertThat(schedules).hasSize(1);
        assertThat(schedules.get(0).getDayOfWeek()).isEqualTo("TUESDAY");
    }
}