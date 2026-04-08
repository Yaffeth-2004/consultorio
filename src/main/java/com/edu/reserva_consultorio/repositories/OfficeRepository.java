package com.edu.reserva_consultorio.repositories;

import com.edu.reserva_consultorio.entities.Office;
import com.edu.reserva_consultorio.enums.OfficeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OfficeRepository extends JpaRepository<Office, UUID> {

    List<Office> findByStatus(OfficeStatus status);

}
