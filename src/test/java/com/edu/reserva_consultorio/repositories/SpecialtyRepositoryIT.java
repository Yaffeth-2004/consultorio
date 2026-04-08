package com.edu.reserva_consultorio.repositories;

import com.edu.reserva_consultorio.entities.Specialty;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public class SpecialtyRepositoryIT extends AbstractRepositoryIT {

    @Autowired
    private SpecialtyRepository specialtyRepository;

    @Test
    public void shouldSaveAndFindSpecialty() {
        // Arrange
        Specialty specialty = Specialty.builder()
                .name("Cardiology")
                .build();

        // Act
        Specialty savedSpecialty = specialtyRepository.save(specialty);
        Optional<Specialty> foundSpecialty = specialtyRepository.findById(savedSpecialty.getId());

        // Assert
        assertThat(foundSpecialty).isPresent();
        assertThat(foundSpecialty.get().getName()).isEqualTo("Cardiology");
    }

    @Test
    public void shouldDeleteSpecialty() {
        // Arrange
        Specialty specialty = specialtyRepository.save(Specialty.builder().name("Dermatology").build());

        // Act
        specialtyRepository.deleteById(specialty.getId());
        Optional<Specialty> deletedSpecialty = specialtyRepository.findById(specialty.getId());

        // Assert
        assertThat(deletedSpecialty).isEmpty();
    }
}
