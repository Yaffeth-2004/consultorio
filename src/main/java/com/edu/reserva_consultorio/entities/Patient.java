package com.edu.reserva_consultorio.entities;

import com.edu.reserva_consultorio.enums.PatientStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "patients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private String contactInfo;

    @Enumerated(EnumType.STRING)
    private PatientStatus status;


}
