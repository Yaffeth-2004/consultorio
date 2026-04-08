package com.edu.reserva_consultorio.repositories;

import com.edu.reserva_consultorio.dtos.DoctorProductivityResponse;
import com.edu.reserva_consultorio.dtos.NoShowPatientResponse;
import com.edu.reserva_consultorio.dtos.OfficeOccupancyResponse;
import com.edu.reserva_consultorio.entities.*;
import com.edu.reserva_consultorio.enums.AppointmentStatus;
import com.edu.reserva_consultorio.enums.OfficeStatus;
import com.edu.reserva_consultorio.enums.PatientStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

public class AppointmentRepositoryIT extends AbstractRepositoryIT {

        @Autowired
        private AppointmentRepository appointmentRepository;

        @Autowired
        private PatientRepository patientRepository;

        @Autowired
        private DoctorRepository doctorRepository;

        @Autowired
        private OfficeRepository officeRepository;

        @Autowired
        private AppointmentTypeRepository appointmentTypeRepository;

        @Autowired
        private SpecialtyRepository specialtyRepository;

        private Patient standardPatient;
        private Doctor standardDoctor;
        private Office standardOffice;
        private AppointmentType standardType;

        @BeforeEach
        public void setup() {
                standardPatient = patientRepository.save(
                                Patient.builder().name("Tom").status(PatientStatus.ACTIVE).contactInfo("312").build());

                Specialty specialty = specialtyRepository.save(Specialty.builder().name("General Medicine").build());
                standardDoctor = doctorRepository
                                .save(Doctor.builder().name("Dr. Who").active(true).specialty(specialty).build());

                standardOffice = officeRepository
                                .save(Office.builder().name("Main Office").status(OfficeStatus.ACTIVE).build());

                standardType = appointmentTypeRepository
                                .save(AppointmentType.builder().name("Consultation").duration(60).build());
        }

        private Appointment createAppointment(LocalDateTime startAt, LocalDateTime endAt, AppointmentStatus status,
                        Patient patient) {
                return appointmentRepository.save(Appointment.builder()
                                .startAt(startAt)
                                .endAt(endAt)
                                .status(status)
                                .patient(patient != null ? patient : standardPatient)
                                .doctor(standardDoctor)
                                .office(standardOffice)
                                .appointmentType(standardType)
                                .build());
        }

        private Appointment createAppointmentForDoctor(LocalDateTime startAt, LocalDateTime endAt,
                        AppointmentStatus status,
                        Doctor doctor) {
                return appointmentRepository.save(Appointment.builder()
                                .startAt(startAt)
                                .endAt(endAt)
                                .status(status)
                                .patient(standardPatient)
                                .doctor(doctor)
                                .office(standardOffice)
                                .appointmentType(standardType)
                                .build());
        }

        @Test
        public void shouldFindByPatientIdAndStatus() {
                createAppointment(LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(1),
                                AppointmentStatus.SCHEDULED, standardPatient);

                List<Appointment> results = appointmentRepository.findByPatientIdAndStatus(standardPatient.getId(),
                                AppointmentStatus.SCHEDULED);
                assertThat(results).hasSize(1);
        }

        @Test
        public void shouldFindByStartAtBetween() {
                LocalDateTime now = LocalDateTime.now();
                createAppointment(now.plusDays(1), now.plusDays(1).plusHours(1), AppointmentStatus.SCHEDULED, null);

                List<Appointment> results = appointmentRepository.findByStartAtBetween(now, now.plusDays(2));
                assertThat(results).hasSize(1);
        }

        @Test
        public void shouldFindByDoctorIdAndStartAtBetween() {
                LocalDateTime now = LocalDateTime.now();
                createAppointment(now.plusDays(1), now.plusDays(1).plusHours(1), AppointmentStatus.SCHEDULED, null);

                List<Appointment> results = appointmentRepository.findByDoctorIdAndStartAtBetween(
                                standardDoctor.getId(), now,
                                now.plusDays(2));
                assertThat(results).hasSize(1);
        }

        @Test
        public void shouldCheckExistsDoctorOverlap() {
                LocalDateTime start = LocalDateTime.now().plusDays(1);
                LocalDateTime end = start.plusHours(1);
                createAppointment(start, end, AppointmentStatus.CONFIRMED, null);

                boolean overlap1 = appointmentRepository.existsDoctorOverlap(standardDoctor.getId(),
                                start.plusMinutes(30),
                                end.plusMinutes(30));
                boolean overlap2 = appointmentRepository.existsDoctorOverlap(standardDoctor.getId(), start.plusHours(2),
                                start.plusHours(3));

                assertThat(overlap1).isTrue();
                assertThat(overlap2).isFalse();
        }

        @Test
        public void shouldCheckExistsOfficeOverlap() {
                LocalDateTime start = LocalDateTime.now().plusDays(1);
                LocalDateTime end = start.plusHours(1);
                createAppointment(start, end, AppointmentStatus.SCHEDULED, null);

                boolean overlap1 = appointmentRepository.existsOfficeOverlap(standardOffice.getId(),
                                start.minusMinutes(30),
                                start.plusMinutes(30));
                boolean overlap2 = appointmentRepository.existsOfficeOverlap(standardOffice.getId(), start.plusHours(2),
                                start.plusHours(3));

                assertThat(overlap1).isTrue();
                assertThat(overlap2).isFalse();
        }

        @Test
        public void shouldCheckExistsPatientOverlap() {
                LocalDateTime start = LocalDateTime.now().plusDays(1);
                LocalDateTime end = start.plusHours(1);
                createAppointment(start, end, AppointmentStatus.SCHEDULED, standardPatient);

                boolean overlap = appointmentRepository.existsPatientOverlap(standardPatient.getId(),
                                start.plusMinutes(15),
                                end.minusMinutes(15));
                assertThat(overlap).isTrue();
        }

        @Test
        public void shouldGetOfficeOccupancy() {
                LocalDateTime now = LocalDateTime.now();
                createAppointment(now.plusDays(1), now.plusDays(1).plusHours(1), AppointmentStatus.COMPLETED, null);

                List<OfficeOccupancyResponse> occupancy = appointmentRepository.getOfficeOccupancy(now,
                                now.plusDays(2));
                assertThat(occupancy).isNotEmpty();
                assertThat(occupancy.get(0).getTotalAppointments()).isEqualTo(1L);
        }

        @Test
        public void shouldGetDoctorProductivity() {
                LocalDateTime now = LocalDateTime.now();
                createAppointment(now.minusDays(1), now.minusDays(1).plusHours(1), AppointmentStatus.COMPLETED, null);

                List<DoctorProductivityResponse> productivity = appointmentRepository.getDoctorProductivity();
                assertThat(productivity).isNotEmpty();
                assertThat(productivity.get(0).getCompletedAppointments()).isEqualTo(1L);
        }

        @Test
        public void shouldGetNoShowPatients() {
                LocalDateTime now = LocalDateTime.now();
                createAppointment(now.minusDays(1), now.minusDays(1).plusHours(1), AppointmentStatus.NO_SHOW, null);

                List<NoShowPatientResponse> noShows = appointmentRepository.getNoShowPatients(now.minusDays(2), now);
                assertThat(noShows).isNotEmpty();
                assertThat(noShows.get(0).getTotalNoShows()).isEqualTo(1L);
        }
}