package com.edu.reserva_consultorio.repositories;

import com.edu.reserva_consultorio.entities.AppointmentType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public class AppointmentTypeRepositoryIT extends AbstractRepositoryIT {

    @Autowired
    private AppointmentTypeRepository appointmentTypeRepository;

    @Test
    public void shouldSaveAndFindAppointmentType() {
        // Arrange
        AppointmentType appointmentType = AppointmentType.builder()
                .name("Checkup")
                .duration(30)
                .build();

        // Act
        AppointmentType savedAppointmentType = appointmentTypeRepository.save(appointmentType);
        Optional<AppointmentType> foundAppointmentType = appointmentTypeRepository.findById(savedAppointmentType.getId());

        // Assert
        assertThat(foundAppointmentType).isPresent();
        assertThat(foundAppointmentType.get().getName()).isEqualTo("Checkup");
        assertThat(foundAppointmentType.get().getDuration()).isEqualTo(30);
    }
    
    @Test
    public void shouldDeleteAppointmentType() {
        // Arrange
        AppointmentType appointmentType = appointmentTypeRepository.save(
            AppointmentType.builder().name("Urgent").duration(15).build()
        );

        // Act
        appointmentTypeRepository.deleteById(appointmentType.getId());
        Optional<AppointmentType> deletedAppointmentType = appointmentTypeRepository.findById(appointmentType.getId());

        // Assert
        assertThat(deletedAppointmentType).isEmpty();
    }
}
