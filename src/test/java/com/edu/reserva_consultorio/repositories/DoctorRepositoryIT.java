package com.edu.reserva_consultorio.repositories;

import com.edu.reserva_consultorio.entities.Doctor;
import com.edu.reserva_consultorio.entities.Specialty;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public class DoctorRepositoryIT extends AbstractRepositoryIT {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private SpecialtyRepository specialtyRepository;

    @Test
    public void shouldSaveAndFindDoctor() {
        // Arrange
        Specialty specialty = specialtyRepository.save(Specialty.builder().name("Pediatrics").build());
        Doctor doctor = Doctor.builder()
                .name("Dr. Smith")
                .active(true)
                .specialty(specialty)
                .build();

        // Act
        Doctor savedDoctor = doctorRepository.save(doctor);
        Optional<Doctor> foundDoctor = doctorRepository.findById(savedDoctor.getId());

        // Assert
        assertThat(foundDoctor).isPresent();
        assertThat(foundDoctor.get().getName()).isEqualTo("Dr. Smith");
        assertThat(foundDoctor.get().getSpecialty().getId()).isEqualTo(specialty.getId());
    }

    @Test
    public void shouldFindBySpecialtyIdAndActiveTrue() {
        // Arrange
        Specialty specialty1 = specialtyRepository.save(Specialty.builder().name("Neurology").build());
        Specialty specialty2 = specialtyRepository.save(Specialty.builder().name("General").build());

        doctorRepository.save(Doctor.builder().name("Dr. Active").active(true).specialty(specialty1).build());
        doctorRepository.save(Doctor.builder().name("Dr. Inactive").active(false).specialty(specialty1).build());
        doctorRepository.save(Doctor.builder().name("Dr. Other").active(true).specialty(specialty2).build());

        // Act
        List<Doctor> doctors = doctorRepository.findBySpecialtyIdAndActiveTrue(specialty1.getId());

        // Assert
        assertThat(doctors).hasSize(1);
        assertThat(doctors.get(0).getName()).isEqualTo("Dr. Active");
    }
}