package com.edu.reserva_consultorio.repositories;

import com.edu.reserva_consultorio.entities.Patient;
import com.edu.reserva_consultorio.enums.PatientStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public class PatientRepositoryIT extends AbstractRepositoryIT {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void shouldSaveAndFindPatient() {
        // Arrange
        Patient patient = Patient.builder()
                .name("John Doe")
                .contactInfo("123456789")
                .status(PatientStatus.ACTIVE)
                .build();

        // Act
        Patient savedPatient = patientRepository.save(patient);
        Optional<Patient> foundPatient = patientRepository.findById(savedPatient.getId());

        // Assert
        assertThat(foundPatient).isPresent();
        assertThat(foundPatient.get().getName()).isEqualTo("John Doe");
    }

    @Test
    public void shouldFindByStatus() {
        // Arrange
        patientRepository.save(Patient.builder().name("Active Patient").status(PatientStatus.ACTIVE).build());
        patientRepository.save(Patient.builder().name("Inactive Patient").status(PatientStatus.INACTIVE).build());

        // Act
        List<Patient> activePatients = patientRepository.findByStatus(PatientStatus.ACTIVE);

        // Assert
        assertThat(activePatients).hasSize(1);
        assertThat(activePatients.get(0).getName()).isEqualTo("Active Patient");
    }
}
