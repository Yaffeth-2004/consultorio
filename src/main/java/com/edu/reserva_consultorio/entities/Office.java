package com.edu.reserva_consultorio.entities;

import com.edu.reserva_consultorio.enums.OfficeStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "offices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Office {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private String location;

    @Enumerated(EnumType.STRING)
    private OfficeStatus status;


}
