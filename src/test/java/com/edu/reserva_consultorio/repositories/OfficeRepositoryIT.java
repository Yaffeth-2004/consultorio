package com.edu.reserva_consultorio.repositories;

import com.edu.reserva_consultorio.entities.Office;
import com.edu.reserva_consultorio.enums.OfficeStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public class OfficeRepositoryIT extends AbstractRepositoryIT {

    @Autowired
    private OfficeRepository officeRepository;

    @Test
    public void shouldSaveAndFindOffice() {
        // Arrange
        Office office = Office.builder()
                .name("Room 101")
                .location("First Floor")
                .status(OfficeStatus.ACTIVE)
                .build();

        // Act
        Office savedOffice = officeRepository.save(office);
        Optional<Office> foundOffice = officeRepository.findById(savedOffice.getId());

        // Assert
        assertThat(foundOffice).isPresent();
        assertThat(foundOffice.get().getName()).isEqualTo("Room 101");
    }

    @Test
    public void shouldFindByStatus() {
        // Arrange
        officeRepository.save(Office.builder().name("Active Room").status(OfficeStatus.ACTIVE).build());
        officeRepository.save(Office.builder().name("Inactive Room").status(OfficeStatus.INACTIVE).build());

        // Act
        List<Office> activeOffices = officeRepository.findByStatus(OfficeStatus.ACTIVE);

        // Assert
        assertThat(activeOffices).hasSize(1);
        assertThat(activeOffices.get(0).getName()).isEqualTo("Active Room");
    }
}
