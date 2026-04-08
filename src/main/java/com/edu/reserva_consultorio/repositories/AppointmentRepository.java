package com.edu.reserva_consultorio.repositories;

import com.edu.reserva_consultorio.dtos.DoctorProductivityResponse;
import com.edu.reserva_consultorio.dtos.NoShowPatientResponse;
import com.edu.reserva_consultorio.dtos.OfficeOccupancyResponse;
import com.edu.reserva_consultorio.entities.Appointment;
import com.edu.reserva_consultorio.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {

    // ===============================
    // 🔹 QUERY METHODS (OBLIGATORIOS)
    // ===============================

    // Buscar citas de un paciente por estado
    List<Appointment> findByPatientIdAndStatus(UUID patientId, AppointmentStatus status);

    // Buscar citas por rango de fecha
    List<Appointment> findByStartAtBetween(LocalDateTime start, LocalDateTime end);

    // Para disponibilidad
    List<Appointment> findByDoctorIdAndStartAtBetween(UUID doctorId, LocalDateTime start, LocalDateTime end);


    // ===============================
    // 🔥 VALIDACIONES DE TRASLAPE
    // ===============================

    @Query("""
        SELECT COUNT(a) > 0 FROM Appointment a
        WHERE a.doctor.id = :doctorId
        AND a.status IN ('SCHEDULED', 'CONFIRMED')
        AND a.startAt < :endAt
        AND a.endAt > :startAt
    """)
    boolean existsDoctorOverlap(
            @Param("doctorId") UUID doctorId,
            @Param("startAt") LocalDateTime startAt,
            @Param("endAt") LocalDateTime endAt
    );


    @Query("""
        SELECT COUNT(a) > 0 FROM Appointment a
        WHERE a.office.id = :officeId
        AND a.status IN ('SCHEDULED', 'CONFIRMED')
        AND a.startAt < :endAt
        AND a.endAt > :startAt
    """)
    boolean existsOfficeOverlap(
            @Param("officeId") UUID officeId,
            @Param("startAt") LocalDateTime startAt,
            @Param("endAt") LocalDateTime endAt
    );


    @Query("""
        SELECT COUNT(a) > 0 FROM Appointment a
        WHERE a.patient.id = :patientId
        AND a.status IN ('SCHEDULED', 'CONFIRMED')
        AND a.startAt < :endAt
        AND a.endAt > :startAt
    """)
    boolean existsPatientOverlap(
            @Param("patientId") UUID patientId,
            @Param("startAt") LocalDateTime startAt,
            @Param("endAt") LocalDateTime endAt
    );


    // ===============================
    // 📊 REPORTES (JPQL)
    // ===============================

    // Ocupación de consultorios
    @Query("""
        SELECT new com.edu.reserva_consultorio.dtos.OfficeOccupancyResponse(
            a.office.id,
            COUNT(a)
        )
        FROM Appointment a
        WHERE a.startAt BETWEEN :start AND :end
        GROUP BY a.office.id
    """)
    List<OfficeOccupancyResponse> getOfficeOccupancy(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );


    // Productividad de doctores
    @Query("""
        SELECT new com.edu.reserva_consultorio.dtos.DoctorProductivityResponse(
            a.doctor.id,
            COUNT(a)
        )
        FROM Appointment a
        WHERE a.status = 'COMPLETED'
        GROUP BY a.doctor.id
        ORDER BY COUNT(a) DESC
    """)
    List<DoctorProductivityResponse> getDoctorProductivity();


    // Pacientes con más NO_SHOW
    @Query("""
        SELECT new com.edu.reserva_consultorio.dtos.NoShowPatientResponse(
            a.patient.id,
            COUNT(a)
        )
        FROM Appointment a
        WHERE a.status = 'NO_SHOW'
        AND a.startAt BETWEEN :start AND :end
        GROUP BY a.patient.id
        ORDER BY COUNT(a) DESC
    """)
    List<NoShowPatientResponse> getNoShowPatients(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

}
