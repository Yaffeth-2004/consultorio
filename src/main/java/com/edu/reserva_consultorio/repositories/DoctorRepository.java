package com.edu.reserva_consultorio.repositories;

import com.edu.reserva_consultorio.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, UUID> {

    // 🔹 Buscar doctores activos por especialidad
    List<Doctor> findBySpecialtyIdAndActiveTrue(UUID specialtyId);

}
